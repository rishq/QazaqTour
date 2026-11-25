package com.alltrails.model.rpc.response;

import com.alltrails.model.rpc.Meta;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class EditGroupResponse extends BaseResponse {
    private final Set<Object> editGroups;

    public EditGroupResponse(Meta meta, Set<Object> set) {
        super(meta);
        this.editGroups = set;
    }

    public Set<Object> getEditGroups() {
        return this.editGroups;
    }
}
