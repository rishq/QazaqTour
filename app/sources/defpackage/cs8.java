package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cs8 extends bs8 {
    public final String A;
    public final boolean f;
    public final yr8 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final boolean r;
    public final int s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final int y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:42:0x006a  */
    public cs8(int i, gbz gbzVar, int i2, yr8 yr8Var, int i3, String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iG;
        int i6;
        boolean z4;
        String strC;
        int i7;
        a aVar;
        int i8;
        int i9;
        int i10;
        a aVar2;
        int i11;
        int i12;
        int i13;
        super(i, gbzVar, i2);
        this.g = yr8Var;
        boolean z5 = yr8Var.y;
        sfg sfgVar = yr8Var.i;
        sfg sfgVar2 = yr8Var.k;
        int i14 = z5 ? 24 : 16;
        int i15 = 0;
        this.t = false;
        if (!z || (((i11 = (aVar2 = this.e).w) != -1 && i11 > yr8Var.a) || ((i12 = aVar2.x) != -1 && i12 > yr8Var.b))) {
            z2 = false;
        } else {
            float f = aVar2.B;
            if ((f == -1.0f || f <= yr8Var.c) && ((i13 = aVar2.k) == -1 || i13 <= yr8Var.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.f = z2;
        if (!z || (((i8 = (aVar = this.e).w) != -1 && i8 < 0) || ((i9 = aVar.x) != -1 && i9 < 0))) {
            z3 = false;
        } else {
            float f2 = aVar.B;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i10 = aVar.k) == -1 || i10 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.h = z3;
        this.i = f63.n(i3, false);
        a aVar3 = this.e;
        float f3 = aVar3.B;
        this.j = f3 != -1.0f && f3 >= 10.0f;
        this.k = aVar3.k;
        int i16 = aVar3.w;
        this.l = (i16 == -1 || (i7 = aVar3.x) == -1) ? -1 : i16 * i7;
        int i17 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i17 >= sfgVar2.size()) {
                iG = 0;
                i17 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ds8.g(this.e, (String) sfgVar2.get(i17), false);
                if (iG > 0) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        this.n = i17;
        this.o = iG;
        int i18 = this.e.f;
        hbo hboVar = ds8.k;
        this.p = (i18 == 0 || i18 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i19 = this.e.f;
        this.r = i19 == 0 || (i19 & 1) != 0;
        this.s = ds8.g(this.e, str, ds8.h(str) == null);
        a aVar4 = this.e;
        String str2 = aVar4.p;
        int i20 = i3 & 384;
        if (i20 == 256 && (strC = rpk.c(aVar4)) != null) {
            str2 = strC;
        }
        for (int i21 = 0; i21 < sfgVar.size(); i21++) {
            if (str2 != null && str2.equals(sfgVar.get(i21))) {
                i5 = i21;
                break;
            }
        }
        this.m = i5;
        this.q = ds8.f(this.e, yr8Var.j);
        this.v = i20 == 128 || i20 == 256;
        boolean z6 = i20 == 128;
        this.w = z6;
        this.x = (i3 & 64) == 64;
        this.A = str2;
        if (str2 != null) {
            i6 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    i6 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i6 = 3;
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
                default:
                    i6 = 0;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.y = i6;
        if (z6) {
            xz4 xz4Var = this.e.H;
            if (xz4Var != null) {
                int i22 = xz4Var.c;
                z4 = (i22 == 7 || i22 == 6) ? true : z4;
            } else {
                xz4 xz4Var2 = xz4.h;
            }
            z4 = false;
        } else {
            z4 = false;
        }
        this.z = z4;
        boolean z7 = this.f;
        yr8 yr8Var2 = this.g;
        a aVar5 = this.e;
        if ((aVar5.f & 16384) == 0 && f63.n(i3, yr8Var2.C) && (z7 || yr8Var2.x)) {
            i15 = (f63.n(i3, false) && this.h && z7 && aVar5.k != -1 && (i14 & i3) != 0) ? 2 : 1;
        }
        this.u = i15;
    }

    public static int c(cs8 cs8Var, cs8 cs8Var2) {
        cd5 cd5VarC = cd5.a.c(cs8Var.i, cs8Var2.i);
        Integer numValueOf = Integer.valueOf(cs8Var.n);
        Integer numValueOf2 = Integer.valueOf(cs8Var2.n);
        zdt zdtVar = zdt.b;
        return cd5VarC.b(numValueOf, numValueOf2, zdtVar).a(cs8Var.o, cs8Var2.o).a(cs8Var.p, cs8Var2.p).b(Integer.valueOf(cs8Var.q), Integer.valueOf(cs8Var2.q), zdtVar).c(cs8Var.r, cs8Var2.r).a(cs8Var.s, cs8Var2.s).c(cs8Var.j, cs8Var2.j).c(cs8Var.f, cs8Var2.f).c(cs8Var.h, cs8Var2.h).b(Integer.valueOf(cs8Var.m), Integer.valueOf(cs8Var2.m), zdtVar).c(cs8Var.v, cs8Var2.v).c(cs8Var.x, cs8Var2.x).e();
    }

    @Override // defpackage.bs8
    public final int a() {
        return this.u;
    }

    @Override // defpackage.bs8
    public final boolean b(bs8 bs8Var) {
        cs8 cs8Var = (cs8) bs8Var;
        if (!this.t && !Objects.equals(this.A, cs8Var.A)) {
            return false;
        }
        this.g.getClass();
        return this.v == cs8Var.v && this.x == cs8Var.x;
    }
}
