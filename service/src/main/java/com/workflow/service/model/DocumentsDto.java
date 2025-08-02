package com.workflow.service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentsDto {

    private String documentType;
    private String documentRef;
    private String documentName;
}
