package com.fecamp19.backend.dtos.classroom;

import com.fecamp19.backend.dtos.classroom.response.*;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.*;
import com.fecamp19.backend.models.iam.Staff;

import java.util.ArrayList;
import java.util.List;

public class ClassroomDTOMapper {

    public static BaanResponseDTO toBaanResponse(Baan baan) {
        return new BaanResponseDTO(
                baan.getId(),
                baan.getTitle(),
                baan.getDescription(),
                baan.getScheduleUrl()
        );
    }

    public static List<BaanResponseDTO> toBaanResponseList(List<Baan> baans){
        return baans.stream().map(ClassroomDTOMapper::toBaanResponse).toList();
    }

    public static ClassroomResponseDTO toClassroomResponse(Classroom classroom) {

        List<ClassroomStaff> classroomStaffs = classroom.getStaffs();
        if(classroomStaffs == null){
            classroomStaffs = new ArrayList<>();
        }

        return new ClassroomResponseDTO(
                classroom.getId(),
                classroom.getBaan().getId(),
                classroom.getSubject(),
                classroomStaffs.stream().map(classroomStaff -> toTeacherResponse(classroomStaff.getStaff())).toList()
        );
    }

    public static List<ClassroomResponseDTO> toClassroomResponseList(List<Classroom> classrooms){
        return classrooms.stream().map(ClassroomDTOMapper::toClassroomResponse).toList();
    }

    public static TeacherResponseDTO toTeacherResponse(Staff staff) {
        if (staff == null){
            return null;
        }
        return new TeacherResponseDTO(staff.getName(), staff.getEngineerDepartment());
    }

    public static MaterialResponseDTO toMaterialResponse(Material m) {
        return new MaterialResponseDTO(
                m.getId(),
                m.getClassroom().getId(),
                m.getTitle(),
                m.getDescription(),
                m.getFileName(),
                m.getFileType(),
                m.getFileSize(),
                m.getFileUrl(),
                m.getCreatedAt(),
                m.getUpdatedAt()
        );
    }

    public static List<MaterialResponseDTO> toMaterialResponseList(List<Material> materials){
        return materials.stream().map(ClassroomDTOMapper::toMaterialResponse).toList();
    }

    public static AnnouncementResponseDTO toAnnouncementResponse(Announcement announcement){
        return new AnnouncementResponseDTO(
                announcement.getId(),
                announcement.getClassroom().getBaan().getId(),
                announcement.getClassroom().getBaan().getTitle(),
                announcement.getClassroom().getId(),
                announcement.getClassroom().getSubject(),
                announcement.getTopic(),
                announcement.getMessage(),
                announcement.getCreatedAt(),
                announcement.getUpdatedAt()
        );
    }

    public static List<AnnouncementResponseDTO> toAnnouncementResponseList(List<Announcement> announcements){
        return announcements.stream().map(ClassroomDTOMapper::toAnnouncementResponse).toList();
    }

    public static SubjectClassroomResponseDTO subjectClassroomResponseDTO(SUBJECT subject, List<SubjectClassroomDetail> details) {
        List<SubjectClassroomResponseDTO.Classroom> classrooms = details.stream()
                .map(d -> new SubjectClassroomResponseDTO.Classroom(
                        d.getClassId(),
                        d.getBaanId(),
                        d.getBaanTitle()))
                .toList();
        return new SubjectClassroomResponseDTO(subject, classrooms);
    }
}
