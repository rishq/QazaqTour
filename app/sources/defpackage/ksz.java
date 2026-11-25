package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ksz extends qri {
    public final y50 b;
    public final boolean c;
    public final Long d;

    public ksz(y50 y50Var, boolean z, Long l) {
        y50Var.getClass();
        this.b = y50Var;
        this.c = z;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksz)) {
            return false;
        }
        ksz kszVar = (ksz) obj;
        return this.b == kszVar.b && this.c == kszVar.c && Intrinsics.f(this.d, kszVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(this.b.hashCode() * 31, 31, this.c);
        Long l = this.d;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StaticMap(layerType=");
        sb.append(this.b);
        sb.append(", isNullStateVisible=");
        sb.append(this.c);
        sb.append(", numPoiPins=");
        return h18.m(sb, this.d, ")");
    }
}
