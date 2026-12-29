package com.worksphere.worksphere.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String status;
    private String startDate;
    private String endDate;
}
