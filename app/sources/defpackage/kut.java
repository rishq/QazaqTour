package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kut {
    public static final bx9 a = new bx9(new lws((byte) 19), (byte) 0);
    public static final lut b;
    public static final lut c;
    public static final fut d;
    public static final fut e;
    public static final fut f;

    static {
        long j = vz4.j;
        b = new lut(Float.NaN, j, true);
        c = new lut(Float.NaN, j, false);
        d = new fut(0.16f, 0.24f, 0.08f, 0.24f);
        e = new fut(0.08f, 0.12f, 0.04f, 0.12f);
        f = new fut(0.08f, 0.12f, 0.04f, 0.1f);
    }

    public static lut a(int i, long j, boolean z) {
        if ((i & 1) != 0) {
            z = true;
        }
        float f2 = (i & 2) != 0 ? Float.NaN : 24.0f;
        if ((i & 4) != 0) {
            j = vz4.j;
        }
        if (fp9.b(f2, Float.NaN) && l610.a(j, vz4.j)) {
            return z ? b : c;
        }
        return new lut(f2, j, z);
    }
}
