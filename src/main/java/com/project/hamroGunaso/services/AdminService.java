package com.project.hamroGunaso.services;

import com.project.hamroGunaso.ENUM.IdentityStatus;
import com.project.hamroGunaso.entities.AuthorityProfile;
import com.project.hamroGunaso.entities.User;
import com.project.hamroGunaso.entities.UserKYC;
import com.project.hamroGunaso.exception.BadRequestException;
import com.project.hamroGunaso.repository.AuthorityProfileRepository;
import com.project.hamroGunaso.repository.UserKYCRepository;
import com.project.hamroGunaso.repository.UserRepository;
import com.project.hamroGunaso.responseDTO.AuthorityDetailDto;
import com.project.hamroGunaso.responseDTO.AuthorityListDto;
import com.project.hamroGunaso.responseDTO.UserKycDetailDto;
import com.project.hamroGunaso.responseDTO.UserKycListDto;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final UserKYCRepository userKYCRepository;
    private final AuthorityProfileRepository authorityRepository;
    private final NotificationService notificationService;
    private final MailService mailService;

    // ---------------- User KYC ----------------
 // Pending list
    public List<UserKycListDto> getPendingUsersKYC() {
        return userKYCRepository.findByStatus(IdentityStatus.PENDING)
                .stream()
                .map(kyc -> new UserKycListDto(
                        kyc.getId(),
                        kyc.getUser().getFullName(),
                        kyc.getUser().getEmail(),
                        kyc.getStatus()
                ))
                .toList();
    }

    // Detail view
    public UserKycDetailDto getUserKycDetail(Long kycId) {
        UserKYC kyc = userKYCRepository.findById(kycId)
                .orElseThrow(() -> new BadRequestException("User KYC not found"));

        return new UserKycDetailDto(
                kyc.getId(),
                kyc.getUser().getFullName(),
                kyc.getUser().getEmail(),
                kyc.getDocumentFrontImage(),
                kyc.getDocumentBackImage(),
                kyc.getUserPhoto(),
                kyc.getStatus(),
                kyc.getSubmittedAt()
        );
    }


    public void approveUserKYC(Long kycId) {
        UserKYC userKYC = userKYCRepository.findById(kycId)
                .orElseThrow(() -> new BadRequestException("User KYC not found"));

        User user = userKYC.getUser();
        user.setIdentityStatus(IdentityStatus.VERIFIED);
        userKYCRepository.save(userKYC);

        // Notify and Email
        String message = "Your KYC has been approved. You can now access full features.";
        notificationService.sendNotification(user, "KYC Approved", message);
        mailService.sendApprovalEmail(user);
    }

    public void rejectUserKYC(Long kycId, String reason) {
        UserKYC userKYC = userKYCRepository.findById(kycId)
                .orElseThrow(() -> new BadRequestException("User KYC not found"));

        User user = userKYC.getUser();
        user.setIdentityStatus(IdentityStatus.REJECTED);
        userKYCRepository.save(userKYC);

        // Notify and Email
        String message = "Your KYC has been rejected. Reason: " + reason;
        notificationService.sendNotification(user, "KYC Rejected", message);
        mailService.sendRejectionEmail(user, reason);
    }

    // ---------------- Authority ----------------
 // List view (only pending authorities, basic info)
    public List<AuthorityListDto> getPendingAuthorities() {
        return authorityRepository.findByUser_IdentityStatus(IdentityStatus.PENDING)
                .stream()
                .map(auth -> new AuthorityListDto(
                        auth.getId(),
                        auth.getUser().getFullName(),
                        auth.getUser().getEmail(),
                        auth.getAuthorityType(),
                        auth.getUser().getIdentityStatus()
                ))
                .toList();
    }

    // Detail view (when admin clicks "View")
    public AuthorityDetailDto getAuthorityDetail(Long id) {
        AuthorityProfile auth = authorityRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Authority not found"));

        return new AuthorityDetailDto(
                auth.getId(),
                auth.getUser().getFullName(),
                auth.getUser().getEmail(),
                auth.getAuthorityType(),
                auth.getPhoto(),
                auth.getCitizenshipFrontImage(),
                auth.getCitizenshipBackImage(),
                auth.getAuthorityIdentityCardImage(),
                auth.getPhoneNumber(),
                auth.getFullAddress(),
                auth.getLatitude(),
                auth.getLongitude(),
                auth.getUser().getIdentityStatus()
        );
    }


    public void approveAuthority(Long id) {
        AuthorityProfile authority = authorityRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Authority not found"));

        User user = authority.getUser();
        user.setIdentityStatus(IdentityStatus.VERIFIED);
        authorityRepository.save(authority);

        String message = "Your Authority profile has been approved.";
        notificationService.sendNotification(user, "Authority Approved", message);
        mailService.sendApprovalEmail(user);
    }

    public void rejectAuthority(Long id, String reason) {
        AuthorityProfile authority = authorityRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Authority not found"));

        User user = authority.getUser();
        user.setIdentityStatus(IdentityStatus.REJECTED);
        authorityRepository.save(authority);

        String message = "Your Authority profile has been rejected. Reason: " + reason;
        notificationService.sendNotification(user, "Authority Rejected", message);
        mailService.sendRejectionEmail(user, reason);
    }
    
    public List<AuthorityListDto> getAuthoritiesByStatus(IdentityStatus status) {
        return authorityRepository.findByUser_IdentityStatus(status)
            .stream()
            .map(auth -> new AuthorityListDto(
                auth.getId(),
                auth.getUser().getFullName(),
                auth.getUser().getEmail(),
                auth.getAuthorityType(),
                auth.getUser().getIdentityStatus()
            ))
            .toList();
    }

}
