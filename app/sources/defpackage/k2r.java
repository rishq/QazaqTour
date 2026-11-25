package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k2r implements n2r {
    public final azz a;
    public final boolean b;
    public final jrq c;
    public final sux d;

    public k2r(azz azzVar, boolean z, jrq jrqVar, sux suxVar) {
        jrqVar.getClass();
        suxVar.getClass();
        this.a = azzVar;
        this.b = z;
        this.c = jrqVar;
        this.d = suxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2r)) {
            return false;
        }
        k2r k2rVar = (k2r) obj;
        return Intrinsics.f(this.a, k2rVar.a) && this.b == k2rVar.b && Intrinsics.f(this.c, k2rVar.c) && Intrinsics.f(this.d, k2rVar.d);
    }

    public final int hashCode() {
        azz azzVar = this.a;
        return this.d.hashCode() + ((this.c.hashCode() + jg3.b((azzVar == null ? 0 : azzVar.hashCode()) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "AboutTheRoute(previewAndPhotoTourCards=" + this.a + ", galleryHasTour=" + this.b + ", pois=" + this.c + ", surfaceType=" + this.d + ")";
    }
}
