package com.worksphere.worksphere.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="comments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String message;
    private Long taskId;
    private Long employeeId;
    private String createdDate;
}
