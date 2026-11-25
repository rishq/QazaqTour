package com.alltrails.model.rpc.response;

import com.alltrails.model.rpc.Meta;
import defpackage.a8k;
import defpackage.u;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class MapPhotoCollectionResponse extends BaseResponse {
    private final List<a8k> photos;

    public MapPhotoCollectionResponse(Meta meta, List<a8k> list) {
        super(meta);
        this.photos = list;
    }

    public List<a8k> getPhotos() {
        return this.photos;
    }

    public String toString() {
        return u.l("]", new StringBuilder("MapPhotoCollectionResponse [MapPhotos="), this.photos);
    }
}
