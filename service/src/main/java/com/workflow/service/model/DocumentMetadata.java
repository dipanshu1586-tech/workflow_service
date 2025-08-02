package com.workflow.service.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentMetadata {

    private OrderDetailsRequest orderDetails;
    private CandidateRequestDto candidate;
    private List<DocumentsDto> documents;
}