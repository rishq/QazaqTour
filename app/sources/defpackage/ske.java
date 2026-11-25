package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ske {
    public final long a;
    public final long b;
    public final long c;
    public final zis d;
    public final zy e;
    public final huh f;

    public ske(long j, long j2, long j3, zis zisVar, zy zyVar, huh huhVar) {
        zyVar.getClass();
        huhVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = zisVar;
        this.e = zyVar;
        this.f = huhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ske) {
            ske skeVar = (ske) obj;
            if (bhw.b(this.a, skeVar.a)) {
                long j = skeVar.b;
                int i = fuu.a;
                if (this.b == j && z1o.d(this.c, skeVar.c) && this.d.equals(skeVar.d) && Intrinsics.f(this.e, skeVar.e) && this.f == skeVar.f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        int i = fuu.a;
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + u.b(u.b(iHashCode, 31, this.b), 31, this.c)) * 31)) * 31);
    }

    public final String toString() {
        String strG = bhw.g(this.a);
        String strB = d6e.B("BaseZoomFactor(value=", fuu.d(this.b), ")");
        String strK = z1o.k(this.c);
        StringBuilder sbW = rr4.w("GestureStateInputs(viewportSize=", strG, ", baseZoom=", strB, ", baseOffset=");
        sbW.append(strK);
        sbW.append(", unscaledContentBounds=");
        sbW.append(this.d);
        sbW.append(", contentAlignment=");
        sbW.append(this.e);
        sbW.append(", layoutDirection=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
