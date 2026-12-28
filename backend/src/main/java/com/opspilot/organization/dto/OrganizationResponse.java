package com.opspilot.organization.dto;


import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class OrganizationResponse {

    private Long id;
    private String name;
    private String email;
    private String slug;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;



}
