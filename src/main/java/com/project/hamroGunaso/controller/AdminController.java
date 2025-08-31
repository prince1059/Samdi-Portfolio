package com.project.hamroGunaso.controller;


import com.project.hamroGunaso.ENUM.IdentityStatus;
import com.project.hamroGunaso.responseDTO.ApiResponse;
import com.project.hamroGunaso.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // ---------------- User KYC ----------------
 // List of pending users (basic info only)
    @GetMapping("/users/pending-kyc")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getPendingUsersKYC() {
        var pending = adminService.getPendingUsersKYC();
        return ResponseEntity.ok(new ApiResponse<>(true, "Pending user KYCs fetched", pending));
    }

    // Detail view (when admin clicks "View")
    @GetMapping("/users/kyc/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getUserKycDetail(@PathVariable Long id) {
        var detail = adminService.getUserKycDetail(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "User KYC detail fetched", detail));
    }


    @PostMapping("/users/approve-kyc/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> approveUserKYC(@PathVariable Long id) {
        adminService.approveUserKYC(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "User KYC approved", null));
    }

    @PostMapping("/users/reject-kyc/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> rejectUserKYC(@PathVariable Long id, @RequestParam String reason) {
        adminService.rejectUserKYC(id, reason);
        return ResponseEntity.ok(new ApiResponse<>(true, "User KYC rejected", null));
    }

    // ---------------- Authority ----------------
 // List of pending authorities
    @GetMapping("/authorities/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getPendingAuthorities() {
        var pending = adminService.getPendingAuthorities();
        return ResponseEntity.ok(new ApiResponse<>(true, "Pending authorities fetched", pending));
    }

    // Detail view of authority (for View button)
    @GetMapping("/authorities/Kyc/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getAuthorityDetail(@PathVariable Long id) {
        var detail = adminService.getAuthorityDetail(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Authority detail fetched", detail));
    }


    @PostMapping("/authorities/approve/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> approveAuthority(@PathVariable Long id) {
        adminService.approveAuthority(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Authority approved", null));
    }

    @PostMapping("/authorities/reject/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> rejectAuthority(@PathVariable Long id, @RequestParam String reason) {
        adminService.rejectAuthority(id, reason);
        return ResponseEntity.ok(new ApiResponse<>(true, "Authority rejected", null));
    }
    
    @GetMapping("/authorities/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getAuthoritiesByStatus(@PathVariable IdentityStatus status) {
        var list = adminService.getAuthoritiesByStatus(status);
        return ResponseEntity.ok(new ApiResponse<>(true, "Authorities fetched by status", list));
    }
}
