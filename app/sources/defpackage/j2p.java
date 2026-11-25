package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j2p {
    public final q71 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public j2p(q71 q71Var, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = q71Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final zis a(zis zisVar) {
        return zisVar.j((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L));
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = tny.b;
            if (tny.b(j, j2)) {
                return j2;
            }
        }
        int i = tny.c;
        int i2 = this.b;
        return uny.a(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final zis c(zis zisVar) {
        float f = -this.f;
        return zisVar.j((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return ixr.d(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j2p) {
            j2p j2pVar = (j2p) obj;
            if (this.a == j2pVar.a && this.b == j2pVar.b && this.c == j2pVar.c && this.d == j2pVar.d && this.e == j2pVar.e && Float.compare(this.f, j2pVar.f) == 0 && Float.compare(this.g, j2pVar.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + h18.b(d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.c);
        sb.append(", startLineIndex=");
        sb.append(this.d);
        sb.append(", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return cy3.m(sb, this.g, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
