package com.querynest.feedworker.jsons;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EntityCommentedEventJSON extends EventJSON {
    String entityType;
    Long entityId;
}
