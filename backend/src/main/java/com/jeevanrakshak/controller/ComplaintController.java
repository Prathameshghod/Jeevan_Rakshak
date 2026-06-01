package com.jeevanrakshak.controller;

import com.jeevanrakshak.dto.ComplaintDtos;
import com.jeevanrakshak.security.UserPrincipal;
import com.jeevanrakshak.service.ComplaintService;
import com.jeevanrakshak.service.FileStorageService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final FileStorageService fileStorageService;

    public ComplaintController(ComplaintService complaintService, FileStorageService fileStorageService) {
        this.complaintService = complaintService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public List<ComplaintDtos.ComplaintResponse> list(@AuthenticationPrincipal UserPrincipal principal) {
        return complaintService.findAll(principal);
    }

    @PostMapping
    public ComplaintDtos.ComplaintResponse create(
            @Valid @RequestBody ComplaintDtos.ComplaintRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return complaintService.create(request, principal);
    }

    @PostMapping("/upload")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) {
        String url = fileStorageService.store(file, "complaints");
        return Map.of("imageUrl", url);
    }

    @PutMapping("/{id}")
    public ComplaintDtos.ComplaintResponse update(
            @PathVariable Long id,
            @Valid @RequestBody ComplaintDtos.ComplaintUpdateRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return complaintService.update(id, request, principal);
    }

    @PatchMapping("/{id}/status")
    public ComplaintDtos.ComplaintResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ComplaintDtos.ComplaintUpdateRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        if ("admin".equals(principal.getUser().getRole())) {
            return complaintService.update(id, request, principal);
        }
        return complaintService.updateByUser(id, request, principal);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal principal) {
        complaintService.delete(id, principal);
    }
}
