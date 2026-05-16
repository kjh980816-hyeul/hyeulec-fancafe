package com.fancafe.domain.vshingyo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Vshingyo {

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Trainee {
        private Long id;
        private Integer platoon;
        private Integer squad;
        private String rank;
        private String chzzk;
        private String pubg;
        private BigDecimal scale;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Instructor {
        private Long id;
        private Integer platoon;
        private Integer squad;
        private String rank;
        private String chzzk;
        private String pubg;
        private BigDecimal scale;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Officer {
        private Long id;
        private String rank;
        private String chzzk;
        private String pubg;
        private String duty;
        private Integer platoon;   // 소대장만 1|2, 나머지 null
        private BigDecimal scale;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data @AllArgsConstructor @NoArgsConstructor
    public static class All {
        private List<Trainee> trainees;
        private List<Instructor> instructors;
        private List<Officer> officers;
    }
}
