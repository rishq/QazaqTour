package com.alltrails.model.rpc.response;

import com.alltrails.model.rpc.Meta;
import defpackage.wq10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class UserCollectionResponse extends BaseResponse {
    private final List<wq10> users;

    public UserCollectionResponse(Meta meta, List<wq10> list) {
        super(meta);
        this.users = list;
    }

    public List<wq10> getUsers() {
        return this.users;
    }
}
