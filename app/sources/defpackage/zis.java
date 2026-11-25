package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zis {
    public static final zis e = new zis(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public zis(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static zis b(zis zisVar, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = zisVar.a;
        }
        float f4 = zisVar.b;
        if ((i & 4) != 0) {
            f2 = zisVar.c;
        }
        if ((i & 8) != 0) {
            f3 = zisVar.d;
        }
        return new zis(f, f4, f2, f3);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        float fA = cy3.a(f, f2, 2.0f, f2);
        float f3 = this.b;
        float fA2 = cy3.a(this.d, f3, 2.0f, f3);
        return (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA2)) & 4294967295L);
    }

    public final long d() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final long e() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zis)) {
            return false;
        }
        zis zisVar = (zis) obj;
        return Float.compare(this.a, zisVar.a) == 0 && Float.compare(this.b, zisVar.b) == 0 && Float.compare(this.c, zisVar.c) == 0 && Float.compare(this.d, zisVar.d) == 0;
    }

    public final zis f(zis zisVar) {
        return new zis(Math.max(this.a, zisVar.a), Math.max(this.b, zisVar.b), Math.min(this.c, zisVar.c), Math.min(this.d, zisVar.d));
    }

    public final boolean g() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean h(zis zisVar) {
        return (this.a < zisVar.c) & (zisVar.a < this.c) & (this.b < zisVar.d) & (zisVar.b < this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final zis i(float f, float f2) {
        return new zis(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final zis j(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new zis(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + eg4.W(this.a) + ", " + eg4.W(this.b) + ", " + eg4.W(this.c) + ", " + eg4.W(this.d) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
