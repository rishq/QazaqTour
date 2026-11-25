package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b05 extends b2p {
    public final long f;
    public float g = 1.0f;
    public wz4 h;

    public b05(long j) {
        this.f = j;
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.g = f;
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        this.h = wz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b05)) {
            return false;
        }
        long j = ((b05) obj).f;
        int i = vz4.k;
        return l610.a(this.f, j);
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        yr9.o0(yr9Var, this.f, 0L, 0L, this.g, null, this.h, 86);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.f);
    }

    public final String toString() {
        return "ColorPainter(color=" + ((Object) vz4.i(this.f)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
