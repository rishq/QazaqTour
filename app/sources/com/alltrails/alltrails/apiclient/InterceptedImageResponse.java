package com.alltrails.alltrails.apiclient;

import defpackage.kbt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/alltrails/alltrails/apiclient/InterceptedImageResponse;", "", "", "imageUrl", "Lkbt;", "response", "<init>", "(Ljava/lang/String;Lkbt;)V", "component1", "()Ljava/lang/String;", "component2", "()Lkbt;", "copy", "(Ljava/lang/String;Lkbt;)Lcom/alltrails/alltrails/apiclient/InterceptedImageResponse;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageUrl", "Lkbt;", "getResponse", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class InterceptedImageResponse {
    private final String imageUrl;
    private final kbt response;

    public InterceptedImageResponse(String str, kbt kbtVar) {
        str.getClass();
        kbtVar.getClass();
        this.imageUrl = str;
        this.response = kbtVar;
    }

    public static /* synthetic */ InterceptedImageResponse copy$default(InterceptedImageResponse interceptedImageResponse, String str, kbt kbtVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interceptedImageResponse.imageUrl;
        }
        if ((i & 2) != 0) {
            kbtVar = interceptedImageResponse.response;
        }
        return interceptedImageResponse.copy(str, kbtVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final kbt getResponse() {
        return this.response;
    }

    public final InterceptedImageResponse copy(String imageUrl, kbt response) {
        imageUrl.getClass();
        response.getClass();
        return new InterceptedImageResponse(imageUrl, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptedImageResponse)) {
            return false;
        }
        InterceptedImageResponse interceptedImageResponse = (InterceptedImageResponse) other;
        return Intrinsics.f(this.imageUrl, interceptedImageResponse.imageUrl) && Intrinsics.f(this.response, interceptedImageResponse.response);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final kbt getResponse() {
        return this.response;
    }

    public int hashCode() {
        return this.response.hashCode() + (this.imageUrl.hashCode() * 31);
    }

    public String toString() {
        return "InterceptedImageResponse(imageUrl=" + this.imageUrl + ", response=" + this.response + ")";
    }
}
