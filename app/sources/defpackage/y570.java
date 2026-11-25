package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y570 extends x570 {
    public final boolean f;
    public final t570 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final boolean q;
    public final int r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final int v;

    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    public y570(int i, ri40 ri40Var, int i2, t570 t570Var, int i3, String str, boolean z) {
        boolean z2;
        boolean z3;
        int i4;
        int iA;
        int i5;
        boolean z4;
        int i6;
        r670 r670Var;
        int i7;
        int i8;
        int i9;
        super(i, ri40Var, i2);
        this.g = t570Var;
        boolean z5 = t570Var.l;
        o160 o160Var = t570Var.c;
        o160 o160Var2 = t570Var.d;
        int i10 = 1;
        int i11 = true != z5 ? 16 : 24;
        if (z) {
            r670 r670Var2 = this.e;
            int i12 = r670Var2.t;
            float f = r670Var2.v;
            if (f == -1.0f || f <= 2.1474836E9f) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f = z2;
        if (!z || (((i7 = (r670Var = this.e).t) != -1 && i7 < 0) || ((i8 = r670Var.u) != -1 && i8 < 0))) {
            z3 = false;
        } else {
            float f2 = r670Var.v;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i9 = r670Var.i) == -1 || i9 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.h = z3;
        this.i = v060.b(i3, false);
        r670 r670Var3 = this.e;
        float f3 = r670Var3.v;
        this.j = f3 != -1.0f && f3 >= 10.0f;
        this.k = r670Var3.i;
        int i13 = r670Var3.t;
        this.l = (i13 == -1 || (i6 = r670Var3.u) == -1) ? -1 : i13 * i6;
        int i14 = 0;
        while (true) {
            i4 = Integer.MAX_VALUE;
            if (i14 >= o160Var2.size()) {
                iA = 0;
                i14 = Integer.MAX_VALUE;
                break;
            } else {
                iA = z570.a(this.e, (String) o160Var2.get(i14), false);
                if (iA > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.n = i14;
        this.o = iA;
        int i15 = this.e.f;
        this.p = (i15 == 0 || i15 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i16 = this.e.f;
        this.q = i16 == 0 || (i16 & 1) != 0;
        this.r = z570.a(this.e, str, z570.b(str) == null);
        for (int i17 = 0; i17 < o160Var.size(); i17++) {
            String str2 = this.e.m;
            if (str2 != null && str2.equals(o160Var.get(i17))) {
                i4 = i17;
                break;
            }
        }
        this.m = i4;
        this.t = (i3 & 384) == 128;
        this.u = (i3 & 64) == 64;
        r670 r670Var4 = this.e;
        String str3 = r670Var4.m;
        if (str3 != null) {
            switch (str3) {
                case "video/dolby-vision":
                    i5 = 5;
                    break;
                case "video/av01":
                    i5 = 4;
                    break;
                case "video/hevc":
                    i5 = 3;
                    break;
                case "video/avc":
                    i5 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i5 = 2;
                    break;
                default:
                    i5 = 0;
                    break;
            }
        } else {
            i5 = 0;
        }
        this.v = i5;
        if ((r670Var4.f & 16384) != 0) {
            i10 = 0;
        } else {
            t570 t570Var2 = this.g;
            if (!v060.b(i3, t570Var2.p) || (!(z4 = this.f) && !t570Var2.k)) {
                i10 = 0;
            } else if (v060.b(i3, false) && this.h && z4 && r670Var4.i != -1 && (i11 & i3) != 0) {
                i10 = 2;
            }
        }
        this.s = i10;
    }

    @Override // defpackage.x570
    public final int a() {
        return this.s;
    }

    @Override // defpackage.x570
    public final /* bridge */ /* synthetic */ boolean b(x570 x570Var) {
        y570 y570Var = (y570) x570Var;
        String str = this.e.m;
        String str2 = y570Var.e.m;
        int i = vi50.a;
        if (!Objects.equals(str, str2)) {
            return false;
        }
        this.g.getClass();
        return this.t == y570Var.t && this.u == y570Var.u;
    }
}
