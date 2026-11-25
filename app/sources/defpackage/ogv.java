package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ogv {
    public static final xe1 a = new xe1(Float.NaN, Float.NaN);
    public static final o210 b = new o210(new ftu((byte) 12), new ftu(HttpConstants.CR));
    public static final long c;
    public static final qzw d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new qzw(3, new z1o(jFloatToRawIntBits));
    }
}
