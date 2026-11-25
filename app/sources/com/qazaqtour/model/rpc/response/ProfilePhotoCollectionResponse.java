package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.odr;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class ProfilePhotoCollectionResponse extends BaseResponse {

    @SerializedName("profile_photos")
    private List<odr> photos;

    public ProfilePhotoCollectionResponse(Meta meta, List<odr> list) {
        super(meta);
        this.photos = list;
    }

    public List<odr> getPhotos() {
        return this.photos;
    }
}
