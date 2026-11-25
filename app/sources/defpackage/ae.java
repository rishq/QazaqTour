package defpackage;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ae extends dwv {
    public final long c;

    public ae(long j) {
        this.c = j;
    }

    @Override // defpackage.dwv
    public final Shader b(long j) {
        double radians = Math.toRadians(125.5d);
        float fSin = (float) Math.sin(radians);
        float f = -((float) Math.cos(radians));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fSin)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        float fAbs = Math.abs(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L))) + Math.abs(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) * Float.intBitsToFloat((int) (j >> 32)));
        long jH = z1o.h(o41.y(j), z1o.j(jFloatToRawIntBits, fAbs / 2.0f));
        return yg8.a(jH, z1o.i(jH, z1o.j(jFloatToRawIntBits, fAbs * 1.237f)), iz4.j(new vz4(this.c), new vz4(zd.a)), iz4.j(Float.valueOf(0.15117219f), Float.valueOf(1.0f)), 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ae)) {
            return false;
        }
        long j = ((ae) obj).c;
        int i = vz4.k;
        return l610.a(j, this.c);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.c);
    }
}
