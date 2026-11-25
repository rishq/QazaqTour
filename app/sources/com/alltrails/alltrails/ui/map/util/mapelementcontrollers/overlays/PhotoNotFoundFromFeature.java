package com.alltrails.alltrails.ui.map.util.mapelementcontrollers.overlays;

import defpackage.d6e;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/ui/map/util/mapelementcontrollers/overlays/PhotoNotFoundFromFeature;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class PhotoNotFoundFromFeature extends Exception {
    public final long b;

    public PhotoNotFoundFromFeature(long j) {
        super(d6e.i(j, "Unable to locate photo "));
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PhotoNotFoundFromFeature) && this.b == ((PhotoNotFoundFromFeature) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return d6e.j(this.b, "PhotoNotFoundFromFeature(featureRemoteId=", ")");
    }
}
