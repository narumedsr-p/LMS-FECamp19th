package com.fecamp19.backend.services.examination;

import com.fecamp19.backend.dtos.examination.response.ExamVenueResponseDTO;
import com.fecamp19.backend.dtos.examination.response.ExamVenueUploadResponseDTO;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamVenue;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.repositories.examination.ExamVenueRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ExamVenueService {
    private static final Pattern CSV_ROOM_PATTERN = Pattern.compile("^(.+?)\\s*ห้อง\\s*(.+)$");

    @Autowired
    private ExamVenueRepository examVenueRepository;
    @Autowired
    private CamperRepository camperRepository;

    public List<ExamVenueResponseDTO> getExamVenueByCamperId(Long camperId) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }
        List<ExamVenue> examVenues = examVenueRepository.findByCamper_Id(camperId);
        if (examVenues.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper " + camperId + ": Examination venue not found");
        }
        return examVenues.stream()
                .map(ev -> new ExamVenueResponseDTO(
                        ev.getExamId(),
                        ev.getTestType().name(),
                        ev.getBuilding(),
                        ev.getRoom(),
                        ev.getSeat()
                ))
                .toList();
    }

    @Transactional
    public ExamVenueUploadResponseDTO importCsv(MultipartFile file) {
        examVenueRepository.deleteAll();

        List<ExamVenue> examVenues = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CSV file is empty");
            }

            String[] headers = headerLine.split(",", -1);
            int fullNameIndex = indexOfHeader(headers, "ชื่อจริง");
            int examIdIndex = indexOfHeader(headers, "exam_id");
            int testTypeIndex = indexOfHeader(headers, "test_type");
            int seatIndex = indexOfHeader(headers, "เลขที่นั่งสอบ");
            int examRoomIndex = indexOfHeader(headers, "ห้องสอบ");

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] columns = line.split(",", -1);

                String fullName = getColumnValue(columns, fullNameIndex);
                String examId = getColumnValue(columns, examIdIndex);
                String testTypeText = getColumnValue(columns, testTypeIndex);
                String seatText = getColumnValue(columns, seatIndex);
                String examRoom = getColumnValue(columns, examRoomIndex);

                if (fullName.isBlank() || examId.isBlank() || testTypeText.isBlank() || seatText.isBlank() || examRoom.isBlank()) {
                    continue;
                }

                String[] nameParts = fullName.split("\\s+", 2);
                if (nameParts.length != 2) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Invalid full name format at line " + lineNumber + ": " + fullName
                    );
                }

                Camper camper = camperRepository.findByNameAndSurname(nameParts[0], nameParts[1])
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Camper not found for full name: " + fullName
                        ));

                TESTTYPE testType;
                try {
                    testType = TESTTYPE.valueOf(testTypeText.toUpperCase());
                } catch (IllegalArgumentException exception) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Invalid test_type at line " + lineNumber + ": " + testTypeText + " (expected PRETEST or POSTTEST)"
                    );
                }

                int seat;
                try {
                    seat = Integer.parseInt(seatText);
                } catch (NumberFormatException exception) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Couldn't parse seat number to integer at line " + lineNumber + ": " + seatText
                    );
                }

                Matcher roomMatcher = CSV_ROOM_PATTERN.matcher(examRoom);
                if (!roomMatcher.matches()) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Invalid room format at line " + lineNumber + ": " + examRoom + " (expected format: \"<building> ห้อง <room>\")"
                    );
                }

                examVenues.add(ExamVenue.builder()
                        .camper(camper)
                        .examId(examId)
                        .testType(testType)
                        .seat(seat)
                        .building(roomMatcher.group(1).trim())
                        .room(roomMatcher.group(2).trim())
                        .build());
            }
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Failed to read CSV file");
        }

        examVenueRepository.saveAll(examVenues);
        return new ExamVenueUploadResponseDTO(examVenues.size());
    }

    private int indexOfHeader(String[] headers, String targetHeader) {
        for (int index = 0; index < headers.length; index++) {
            String normalizedHeader = headers[index].trim();
            if (index == 0) {
                normalizedHeader = normalizedHeader.replace("\uFEFF", "");
            }
            if (targetHeader.equals(normalizedHeader)) {
                return index;
            }
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Required column not found: " + targetHeader);
    }

    private String getColumnValue(String[] columns, int columnIndex) {
        if (columnIndex >= columns.length) {
            return "";
        }
        return columns[columnIndex].trim();
    }
}

