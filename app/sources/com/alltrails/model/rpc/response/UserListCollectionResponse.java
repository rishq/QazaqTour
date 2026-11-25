package com.alltrails.model.rpc.response;

import com.alltrails.model.rpc.Meta;
import defpackage.fy10;
import defpackage.wq10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class UserListCollectionResponse extends BaseResponse {
    public static final UserListCollectionResponse NONE = new UserListCollectionResponse(null, null);
    private final List<NetworkUserList> lists;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class NetworkUserList extends fy10 {
        public wq10 user;
    }

    public UserListCollectionResponse(Meta meta, List<NetworkUserList> list) {
        super(meta);
        this.lists = list;
    }

    public List<NetworkUserList> getUserLists() {
        return this.lists;
    }
}
