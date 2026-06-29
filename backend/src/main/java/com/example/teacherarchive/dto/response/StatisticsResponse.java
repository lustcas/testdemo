package com.example.teacherarchive.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class StatisticsResponse {
    private Integer teacherCount;
    private Integer departmentCount;
    private Integer titleCount;
    private Integer educationCount;
    private List<TitleDistribution> titleDistribution;
    private List<EducationDistribution> educationDistribution;
    private List<DepartmentCount> departmentCountList;

    @Data
    public static class TitleDistribution {
        private String titleName;
        private Integer count;
    }

    @Data
    public static class EducationDistribution {
        private String educationName;
        private Integer count;
    }

    @Data
    public static class DepartmentCount {
        private String departmentName;
        private Integer count;
    }
}