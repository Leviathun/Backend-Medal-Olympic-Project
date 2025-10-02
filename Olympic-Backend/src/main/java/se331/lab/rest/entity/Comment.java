//package se331.lab.rest.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Data
//@Builder
//@Entity
//@NoArgsConstructor
//@AllArgsConstructor
//public class Comment {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long comment_id;
//
//    private String text;
//    private LocalDateTime timestamp;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//
//    @ManyToOne
//    @JoinColumn(name = "country_id", nullable = false)
//    private Country country;
//}