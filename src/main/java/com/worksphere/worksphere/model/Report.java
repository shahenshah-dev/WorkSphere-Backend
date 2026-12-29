package com.worksphere.worksphere.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String type;
    private Long projectId;
    private Long generatedBy;
    private String generatedDate;
}
