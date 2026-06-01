package com.jeevanrakshak.service;

import com.jeevanrakshak.dto.ComplaintDtos;
import com.jeevanrakshak.entity.Complaint;
import com.jeevanrakshak.entity.User;
import com.jeevanrakshak.repository.ComplaintRepository;
import com.jeevanrakshak.security.UserPrincipal;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    public ComplaintDtos.ComplaintResponse create(ComplaintDtos.ComplaintRequest request, UserPrincipal principal) {
        User user = principal.getUser();
        Complaint complaint = new Complaint();
        complaint.setComplaintId("C" + System.currentTimeMillis());
        complaint.setUserId(user.getId());
        complaint.setUserEmail(user.getEmail());
        complaint.setName(request.name());
        complaint.setPhone(request.phone());
        complaint.setZone(request.zone());
        complaint.setAddress(request.address());
        complaint.setType(request.type());
        complaint.setDescription(request.description());
        complaint.setUserUrgency(request.userUrgency());
        complaint.setPriority(request.priority() != null ? request.priority() : "Medium");
        complaint.setImageUrl(request.imageUrl());
        complaint.setStatus("Pending");
        complaint.setDate(java.time.Instant.now().toString());
        complaint.setCreatedAt(System.currentTimeMillis());
        return toResponse(complaintRepository.save(complaint));
    }

    public List<ComplaintDtos.ComplaintResponse> findAll(UserPrincipal principal) {
        User user = principal.getUser();
        if ("admin".equals(user.getRole())) {
            return complaintRepository.findAllByOrderByCreatedAtDesc().stream().map(this::toResponse).toList();
        }
        return complaintRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream().map(this::toResponse).toList();
    }

    public ComplaintDtos.ComplaintResponse update(Long id, ComplaintDtos.ComplaintUpdateRequest request, UserPrincipal principal) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));

        if (!"admin".equals(principal.getUser().getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only admins can update complaints");
        }

        if (request.status() != null) complaint.setStatus(request.status());
        if (request.adminNotes() != null) complaint.setAdminNotes(request.adminNotes());
        complaint.setLastUpdated(java.time.Instant.now().toString());
        complaint.setUpdatedBy(principal.getUser().getEmail());
        return toResponse(complaintRepository.save(complaint));
    }

    public void delete(Long id, UserPrincipal principal) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));

        boolean isAdmin = "admin".equals(principal.getUser().getRole());
        boolean isOwner = complaint.getUserId().equals(principal.getUserId());
        if (!isAdmin && !isOwner) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to delete this complaint");
        }
        complaintRepository.delete(complaint);
    }

    public ComplaintDtos.ComplaintResponse updateByUser(Long id, ComplaintDtos.ComplaintUpdateRequest request, UserPrincipal principal) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));

        if (!complaint.getUserId().equals(principal.getUserId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your complaint");
        }

        if (request.status() != null) complaint.setStatus(request.status());
        return toResponse(complaintRepository.save(complaint));
    }

    private ComplaintDtos.ComplaintResponse toResponse(Complaint c) {
        return new ComplaintDtos.ComplaintResponse(
                c.getId(),
                String.valueOf(c.getId()),
                c.getComplaintId(),
                c.getUserId(),
                c.getUserEmail(),
                c.getName(),
                c.getPhone(),
                c.getZone(),
                c.getAddress(),
                c.getType(),
                c.getDescription(),
                c.getUserUrgency(),
                c.getPriority(),
                c.getImageUrl(),
                c.getStatus(),
                c.getAdminNotes(),
                c.getDate(),
                c.getCreatedAt(),
                c.getLastUpdated(),
                c.getUpdatedBy()
        );
    }
}
