package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wc3 extends b2p {
    public final l61 f;
    public final long g;
    public int h = 1;
    public final long i;
    public float j;
    public wz4 k;

    public wc3(l61 l61Var, long j) {
        int i;
        this.f = l61Var;
        this.g = j;
        int i2 = (int) (j >> 32);
        if (i2 < 0 || (i = (int) (4294967295L & j)) < 0 || i2 > l61Var.a.getWidth() || i > l61Var.a.getHeight()) {
            k530.l("Failed requirement.");
            throw null;
        }
        this.i = j;
        this.j = 1.0f;
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.j = f;
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        this.k = wz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc3)) {
            return false;
        }
        wc3 wc3Var = (wc3) obj;
        return Intrinsics.f(this.f, wc3Var.f) && mug.b(0L, 0L) && uug.a(this.g, wc3Var.g) && this.h == wc3Var.h;
    }

    @Override // defpackage.b2p
    public final long g() {
        return bb20.K0(this.i);
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        int iRound = Math.round(Float.intBitsToFloat((int) (yr9Var.e() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)));
        float f = this.j;
        wz4 wz4Var = this.k;
        int i = this.h;
        yr9.k0(yr9Var, this.f, this.g, (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), f, wz4Var, i, 328);
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + u.b(u.b(this.f.hashCode() * 31, 31, 0L), 31, this.g);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f);
        sb.append(", srcOffset=");
        sb.append((Object) mug.e(0L));
        sb.append(", srcSize=");
        sb.append((Object) uug.b(this.g));
        sb.append(", filterQuality=");
        int i = this.h;
        if (i == 0) {
            str = "None";
        } else if (i == 1) {
            str = "Low";
        } else if (i == 2) {
            str = "Medium";
        } else {
            str = i == 3 ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
