package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nac {
    public static final nac e = new nac(iz4.j(new tac("fall-foliage-h3-res4", "h3_res4", 0, 4L, false), new tac("fall-foliage-h3-res5", "h3_res5", 4, 6L, false), new tac("fall-foliage-h3-res6", "h3_res6", 6, 8L, false), new tac("fall-foliage-h3-res7", "h3_res7", 8, 11L, false), new tac("fall-foliage-h3-res8", "h3_res8", 11, null, false), new tac("fall-foliage-h3-res7-outline", "h3_res7", 8, 11L, true), new tac("fall-foliage-h3-res8-outline", "h3_res8", 11, null, true)), 12, null, null);
    public final List a;
    public final int b;
    public final t9c c;
    public final Long d;

    public nac(List list, int i, t9c t9cVar, Long l) {
        list.getClass();
        this.a = list;
        this.b = i;
        this.c = t9cVar;
        this.d = l;
        if (i >= 1) {
            return;
        }
        wg3.l(fbu.f(i, "Fall foliage needs at least one week, got "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nac)) {
            return false;
        }
        nac nacVar = (nac) obj;
        return Intrinsics.f(this.a, nacVar.a) && this.b == nacVar.b && Intrinsics.f(this.c, nacVar.c) && Intrinsics.f(this.d, nacVar.d);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        t9c t9cVar = this.c;
        int iHashCode = (iA + (t9cVar == null ? 0 : t9cVar.hashCode())) * 31;
        Long l = this.d;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "FallFoliageStyle(tiers=" + this.a + ", weekCount=" + this.b + ", colors=" + this.c + ", sourceMaxZoom=" + this.d + ")";
    }
}
