package com.project.hamroGunaso.responseDTO;

import com.project.hamroGunaso.ENUM.IdentityStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserKycListDto {
    private Long kycId;
    private String fullName;
    private String email;
    private IdentityStatus status;
}
