package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class EditItemResponse extends BaseResponse {
    public Set<Object> editItems;

    public EditItemResponse(Meta meta, Set<Object> set) {
        super(meta);
        this.editItems = set;
    }
}
