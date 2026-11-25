package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j05 {
    public static final float[] a;
    public static final float[] b;
    public static final zn00 c;
    public static final zn00 d;
    public static final aut e;
    public static final aut f;
    public static final aut g;
    public static final aut h;
    public static final aut i;
    public static final aut j;
    public static final aut k;
    public static final aut l;
    public static final aut m;
    public static final aut n;
    public static final aut o;
    public static final aut p;
    public static final aut q;
    public static final aut r;
    public static final nnh s;
    public static final nnh t;
    public static final aut u;
    public static final aut v;
    public static final aut w;
    public static final u3o x;
    public static final h05[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        zn00 zn00Var = new zn00(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        zn00 zn00Var2 = new zn00(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        zn00 zn00Var3 = new zn00(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = zn00Var3;
        zn00 zn00Var4 = new zn00(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = zn00Var4;
        o230 o230Var = oo3.f;
        aut autVar = new aut("sRGB IEC61966-2.1", fArr, o230Var, zn00Var, 0);
        e = autVar;
        aut autVar2 = new aut("sRGB IEC61966-2.1 (Linear)", fArr, o230Var, 1.0d, 0.0f, 1.0f, 1);
        f = autVar2;
        aut autVar3 = new aut("scRGB-nl IEC 61966-2-2:2003", fArr, o230Var, null, new wg3((byte) 10), new wg3((byte) 11), -0.799f, 2.399f, zn00Var, 2);
        g = autVar3;
        aut autVar4 = new aut("scRGB IEC 61966-2-2:2003", fArr, o230Var, 1.0d, -0.5f, 7.499f, 3);
        h = autVar4;
        aut autVar5 = new aut("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, o230Var, new zn00(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = autVar5;
        aut autVar6 = new aut("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, o230Var, new zn00(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = autVar6;
        aut autVar7 = new aut("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new o230(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = autVar7;
        aut autVar8 = new aut("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, o230Var, zn00Var, 7);
        l = autVar8;
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        aut autVar9 = new aut("NTSC (1953)", fArr2, oo3.c, new zn00(d4, d5, d6, d2, d3), 8);
        m = autVar9;
        aut autVar10 = new aut("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, o230Var, new zn00(d4, d5, d6, d2, d3), 9);
        n = autVar10;
        aut autVar11 = new aut("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, o230Var, 2.2d, 0.0f, 1.0f, 10);
        o = autVar11;
        aut autVar12 = new aut("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, oo3.d, new zn00(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = autVar12;
        o230 o230Var2 = oo3.e;
        aut autVar13 = new aut("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, o230Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = autVar13;
        aut autVar14 = new aut("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, o230Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = autVar14;
        nnh nnhVar = new nnh("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = nnhVar;
        nnh nnhVar2 = new nnh("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = nnhVar2;
        aut autVar15 = new aut("None", fArr, o230Var, zn00Var2, 16);
        u = autVar15;
        aut autVar16 = new aut("Hybrid Log Gamma encoding", fArr3, o230Var, null, new wg3((byte) 12), new wg3(HttpConstants.CR), 0.0f, 1.0f, zn00Var3, 17);
        v = autVar16;
        aut autVar17 = new aut("Perceptual Quantizer encoding", fArr3, o230Var, null, new wg3((byte) 14), new wg3((byte) 15), 0.0f, 1.0f, zn00Var4, 18);
        w = autVar17;
        u3o u3oVar = new u3o(19, 12884901890L, "Oklab");
        x = u3oVar;
        y = new h05[]{autVar, autVar2, autVar3, autVar4, autVar5, autVar6, autVar7, autVar8, autVar9, autVar10, autVar11, autVar12, autVar13, autVar14, nnhVar, nnhVar2, autVar15, autVar16, autVar17, u3oVar};
    }

    public static double a(zn00 zn00Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = zn00Var.b;
        double d6 = zn00Var.c;
        double d7 = zn00Var.d;
        double d8 = zn00Var.e;
        double d9 = zn00Var.f;
        double d10 = d5 * d4;
        return (zn00Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(zn00 zn00Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / zn00Var.b;
        double d5 = 1.0d / zn00Var.c;
        double d6 = 1.0d / zn00Var.d;
        double d7 = zn00Var.e;
        double d8 = zn00Var.f;
        double d9 = (d2 * d3) / (zn00Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(zn00 zn00Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = zn00Var.b;
        double d6 = zn00Var.d;
        double dPow = (Math.pow(d4, d6) * zn00Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * zn00Var.f) + zn00Var.e), zn00Var.g) * d3;
    }

    public static double d(zn00 zn00Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -zn00Var.b;
        double d6 = zn00Var.e;
        double d7 = 1.0d / zn00Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-zn00Var.f)) + zn00Var.c), 1.0d / zn00Var.d) * d3;
    }
}
