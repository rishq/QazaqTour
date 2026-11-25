package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.pd00;
import defpackage.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class TrailPhotoCollectionResponse extends BaseResponse {

    @SerializedName("photos")
    private final List<pd00> trailPhotos;

    public TrailPhotoCollectionResponse() {
        this.trailPhotos = new ArrayList();
    }

    public List<pd00> getPhotos() {
        return this.trailPhotos;
    }

    public String toString() {
        return u.l("]", new StringBuilder("TrailPhotoCollectionResponse [trailPhotos="), this.trailPhotos);
    }

    public TrailPhotoCollectionResponse(Meta meta, List<pd00> list) {
        super(meta);
        this.trailPhotos = list;
    }
}
