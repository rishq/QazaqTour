package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import defpackage.b40;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class MapCollectionResponse extends BaseResponse {
    public static final MapCollectionResponse NONE = new MapCollectionResponse(null, null, null);
    private final List<b40> maps;
    private final PageInfo pageInfo;

    public MapCollectionResponse(Meta meta, List<b40> list, PageInfo pageInfo) {
        super(meta);
        this.maps = list;
        this.pageInfo = pageInfo;
    }

    public List<b40> getMaps() {
        return this.maps;
    }

    public PageInfo getPageInfo() {
        return this.pageInfo;
    }
}
