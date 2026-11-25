package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tzc {
    public final vie a;
    public final List b;
    public final double c;
    public final boolean d;

    public tzc(vie vieVar, List list, double d, boolean z) {
        list.getClass();
        this.a = vieVar;
        this.b = list;
        this.c = d;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzc)) {
            return false;
        }
        tzc tzcVar = (tzc) obj;
        return Intrinsics.f(this.a, tzcVar.a) && Intrinsics.f(this.b, tzcVar.b) && Double.compare(this.c, tzcVar.c) == 0 && this.d == tzcVar.d;
    }

    public final int hashCode() {
        vie vieVar = this.a;
        return Boolean.hashCode(this.d) + jg3.a(this.c, fbu.b((vieVar == null ? 0 : vieVar.hashCode()) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "TrailheadInfo(location=" + this.a + ", trails=" + this.b + ", maxPopularity=" + this.c + ", hasSelectedTrail=" + this.d + ")";
    }
}
