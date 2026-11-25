package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jai {
    public final ufx a;
    public final ufx b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public jai(ufx ufxVar, float f, int i) {
        ufx ufxVar2 = e19.d;
        if ((i & 2) != 0) {
            mx8 mx8Var = zfx.a;
            ufxVar2 = d19.d;
        }
        float f2 = (i & 8) != 0 ? f : 12.0f;
        float f3 = (i & 16) != 0 ? 0.0f : 3.0f;
        float f4 = (i & 32) != 0 ? 2.0f : 1.0f;
        ufxVar.getClass();
        this.a = ufxVar;
        this.b = ufxVar2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jai)) {
            return false;
        }
        jai jaiVar = (jai) obj;
        return Intrinsics.f(this.a, jaiVar.a) && this.b.equals(jaiVar.b) && fp9.b(this.c, jaiVar.c) && fp9.b(this.d, jaiVar.d) && fp9.b(this.e, jaiVar.e) && fp9.b(this.f, jaiVar.f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + h18.b(h18.b(h18.b(h18.c(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.c);
        String strC2 = fp9.c(this.d);
        String strC3 = fp9.c(this.e);
        String strC4 = fp9.c(this.f);
        StringBuilder sb = new StringBuilder("ScrubIndicator(color=");
        sb.append(this.a);
        sb.append(", borderColor=");
        sb.append(this.b);
        sb.append(", markerRadius=");
        rr4.B(sb, strC, ", markerTouchRadius=", strC2, ", markerBorder=");
        return rr4.r(sb, strC3, ", indicatorWidth=", strC4, ")");
    }
}
