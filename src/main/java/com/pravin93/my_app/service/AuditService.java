package com.pravin93.my_app.service;

import com.pravin93.my_app.domain.Audit;
import com.pravin93.my_app.model.AuditDTO;
import com.pravin93.my_app.repos.AuditRepository;
import com.pravin93.my_app.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class AuditService {

    private final AuditRepository auditRepository;

    public AuditService(final AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public List<AuditDTO> findAll() {
        final List<Audit> audits = auditRepository.findAll(Sort.by("id"));
        return audits.stream()
                .map(audit -> mapToDTO(audit, new AuditDTO()))
                .toList();
    }

    public AuditDTO get(final Long id) {
        return auditRepository.findById(id)
                .map(audit -> mapToDTO(audit, new AuditDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final AuditDTO auditDTO) {
        final Audit audit = new Audit();
        mapToEntity(auditDTO, audit);
        return auditRepository.save(audit).getId();
    }

    public void update(final Long id, final AuditDTO auditDTO) {
        final Audit audit = auditRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(auditDTO, audit);
        auditRepository.save(audit);
    }

    public void delete(final Long id) {
        final Audit audit = auditRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        auditRepository.delete(audit);
    }

    private AuditDTO mapToDTO(final Audit audit, final AuditDTO auditDTO) {
        auditDTO.setId(audit.getId());
        auditDTO.setName(audit.getName());
        return auditDTO;
    }

    private Audit mapToEntity(final AuditDTO auditDTO, final Audit audit) {
        audit.setName(auditDTO.getName());
        return audit;
    }

}
