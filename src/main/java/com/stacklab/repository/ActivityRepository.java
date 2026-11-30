package com.stacklab.repository;
import com.stacklab.entity.ActivityLog; import org.springframework.data.domain.Page; import org.springframework.data.domain.Pageable; import org.springframework.data.jpa.repository.JpaRepository;
public interface ActivityRepository extends JpaRepository<ActivityLog,Long>{Page<ActivityLog> findByTaskIdOrderByOccurredAtDesc(Long id,Pageable pageable); Page<ActivityLog> findByProjectIdOrderByOccurredAtDesc(Long id,Pageable pageable);}
