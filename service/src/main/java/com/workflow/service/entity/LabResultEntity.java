package com.workflow.service.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "lab_result")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabResultEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1985798783874634268L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;
    private String subRequestId;
}
