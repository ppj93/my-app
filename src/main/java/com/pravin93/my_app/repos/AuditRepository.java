package com.pravin93.my_app.repos;

import com.pravin93.my_app.domain.Audit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AuditRepository extends JpaRepository<Audit, Long> {
}
