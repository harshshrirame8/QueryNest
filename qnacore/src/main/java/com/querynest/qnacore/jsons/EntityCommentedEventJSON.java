package com.querynest.qnacore.jsons;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EntityCommentedEventJSON {
    String entityType;
    Long entityId;
}
