package defpackage;

import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d8d implements l7d, x9d {
    public final e9d a;
    public final FlexMapPadding$Dp b;

    public d8d(e9d e9dVar, FlexMapPadding$Dp flexMapPadding$Dp) {
        this.a = e9dVar;
        this.b = flexMapPadding$Dp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8d)) {
            return false;
        }
        d8d d8dVar = (d8d) obj;
        return this.a.equals(d8dVar.a) && this.b.equals(d8dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateMapConfigurationPadding(mapScaleBarPadding=" + this.a + ", mapAttributionPadding=" + this.b + ")";
    }
}
