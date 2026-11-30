package com.stacklab.repository;
import com.stacklab.entity.Notification; import org.springframework.data.domain.Page; import org.springframework.data.domain.Pageable; import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<Notification,Long>{Page<Notification> findByUserIdOrderByCreatedAtDesc(Long id,Pageable pageable);}
