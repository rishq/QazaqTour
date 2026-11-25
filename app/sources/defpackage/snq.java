package defpackage;

import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class snq extends wnq {
    public final MapIdentifier a;

    public snq(MapIdentifier mapIdentifier) {
        this.a = mapIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof snq) && this.a.equals(((snq) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DownloadTrail(mapIdentifier=" + this.a + ")";
    }
}
