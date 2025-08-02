package com.workflow.service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CandidateRequestDto {

    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private List<PhoneNumberRequestDto> phoneNumbers;
    private List<CandidateIdentityDto> candidateIdentities;
}
