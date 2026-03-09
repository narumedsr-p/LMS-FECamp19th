package com.fecamp19.backend.dtos.classroom;

import com.fecamp19.backend.dtos.classroom.response.*;
import com.fecamp19.backend.models.classroom.*;
import com.fecamp19.backend.models.iam.Staff;

import java.util.ArrayList;
import java.util.List;

public class ClassroomDtoMapper {

    public static BaanResponse toBaanResponse(Baan baan) {
        return new BaanResponse(
                baan.getId(),
                baan.getTitle(),
                baan.getDescription(),
                baan.getScheduleUrl()
        );
    }

    public static List<BaanResponse> toBaanResponseList(List<Baan> baans){
        return baans.stream().map(ClassroomDtoMapper::toBaanResponse).toList();
    }

    public static ClassroomResponse toClassroomResponse(Classroom classroom) {

        List<ClassroomStaff> classroomStaffs = classroom.getStaffs();
        if(classroomStaffs == null){
            classroomStaffs = new ArrayList<>();
        }

        return new ClassroomResponse(
                classroom.getId(),
                classroom.getBaan().getId(),
                classroom.getSubject(),
                classroomStaffs.stream().map(classroomStaff -> toTeacherResponse(classroomStaff.getStaff())).toList()
        );
    }

    public static List<ClassroomResponse> toClassroomResponseList(List<Classroom> classrooms){
        return classrooms.stream().map(ClassroomDtoMapper::toClassroomResponse).toList();
    }

    public static TeacherResponse toTeacherResponse(Staff staff) {
        if (staff == null) return null;
        return new TeacherResponse(staff.getName(), staff.getEngineerDepartment());
    }

    public static MaterialResponse toMaterialResponse(Material m) {
        return new MaterialResponse(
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

    public static List<MaterialResponse> toMaterialResponseList(List<Material> materials){
        return materials.stream().map(ClassroomDtoMapper::toMaterialResponse).toList();
    }

    public static AnnouncementResponse toAnnouncementResponse(Announcement announcement){
        return new AnnouncementResponse(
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

    public static List<AnnouncementResponse> toAnnouncementResponseList(List<Announcement> announcements){
        return announcements.stream().map(ClassroomDtoMapper::toAnnouncementResponse).toList();
    }
}
