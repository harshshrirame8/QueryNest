package com.querynest.qnacore.entities.outbox;

import com.querynest.qnacore.entities.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "outbox_events")
@Getter
@Setter
public class OutBoxEvent extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType eventType;

    @Column(nullable = false)
    private Long entityId;

    @Column(nullable = false, columnDefinition = "jsonb")
    private String payload;

}
