package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.outbox.OutBoxEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OutBoxRepository extends JpaRepository<OutBoxEvent,Long> {

}
