package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import defpackage.jsy;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class TileCacheAreaCollectionResponse extends BaseResponse {
    private final List<jsy> tileCacheAreas;

    public TileCacheAreaCollectionResponse(Meta meta, List<jsy> list) {
        super(meta);
        this.tileCacheAreas = list;
    }

    public List<jsy> getTileCacheAreas() {
        return this.tileCacheAreas;
    }
}
