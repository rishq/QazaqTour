package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ap9 {
    public static final ap9 b = new ap9(2);
    public static final ap9 c = new ap9(0);
    public static final ap9 d;
    public static final ap9 e;
    public static final ap9 f;
    public static final xao g;
    public static final boolean h;
    public final /* synthetic */ byte a;

    static {
        ap9 ap9Var = new ap9((byte) 1);
        d = ap9Var;
        e = new ap9((byte) 3);
        f = ap9Var;
        g = xao.a(ap9Var, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        h = true;
    }

    public /* synthetic */ ap9(byte b2) {
        this.a = b2;
    }

    public final bp9 a(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                return b(i, i2, i3, i4) == 1.0f ? bp9.QUALITY : b.a(i, i2, i3, i4);
            case 1:
                return bp9.QUALITY;
            case 2:
                return h ? bp9.QUALITY : bp9.MEMORY;
            default:
                return bp9.QUALITY;
        }
    }

    public final float b(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                return Math.min(1.0f, b.b(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case 2:
                if (h) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
