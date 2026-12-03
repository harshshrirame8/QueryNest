package com.querynest.feedworker.entities.outbox;

import com.querynest.feedworker.entities.BaseEntity;
import com.querynest.feedworker.jsons.EventJSON;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Entity
@Table(name = "outbox_events")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OutBoxEvent extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType eventType;

    @Column(nullable = false)
    private Long entityId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private String payload;

    public EventJSON getTypedPayload(ObjectMapper mapper) throws JacksonException {
        return this.eventType.parse(this.payload, mapper);
    }

}
