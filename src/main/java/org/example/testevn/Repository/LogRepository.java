package org.example.testevn.Repository;

import org.example.testevn.model.Log;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogRepository extends JpaRepository<Log, Long> {
    List<Log> findByEventIdOrderByTimestampAsc(Long eventId);
}
