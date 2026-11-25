package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ur8 extends bs8 implements Comparable {
    public final int f;
    public final boolean g;
    public final String h;
    public final yr8 i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final int r;
    public final boolean s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:85:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    public ur8(int i, gbz gbzVar, int i2, yr8 yr8Var, int i3, boolean z, sr8 sr8Var, int i4) {
        int i5;
        int iG;
        boolean z2;
        int iG2;
        boolean z3;
        boolean z4;
        boolean z5;
        wez wezVar;
        super(i, gbzVar, i2);
        this.i = yr8Var;
        boolean z6 = yr8Var.A;
        sfg sfgVar = yr8Var.p;
        sfg sfgVar2 = yr8Var.l;
        int i6 = z6 ? 24 : 16;
        int i7 = 0;
        this.o = false;
        this.h = ds8.h(this.e.d);
        this.j = f63.n(i3, false);
        int i8 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i8 >= sfgVar2.size()) {
                iG = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ds8.g(this.e, (String) sfgVar2.get(i8), false);
                if (iG > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.l = i8;
        this.k = iG;
        int i9 = this.e.f;
        this.m = (i9 == 0 || i9 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        this.n = ds8.f(this.e, yr8Var.m);
        a aVar = this.e;
        int i10 = aVar.f;
        this.p = i10 == 0 || (i10 & 1) != 0;
        this.s = (aVar.e & 1) != 0;
        String str = aVar.p;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z2 = true;
                    break;
                default:
                    z2 = false;
                    break;
            }
        } else {
            z2 = false;
        }
        this.z = z2;
        int i11 = aVar.J;
        this.t = i11;
        this.u = aVar.L;
        int i12 = aVar.k;
        this.v = i12;
        this.g = (i12 == -1 || i12 <= yr8Var.o) && (i11 == -1 || i11 <= yr8Var.n) && sr8Var.apply(aVar);
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            strArrSplit[i13] = va20.R(strArrSplit[i13]);
        }
        int i14 = 0;
        while (true) {
            if (i14 < strArrSplit.length) {
                iG2 = ds8.g(this.e, strArrSplit[i14], false);
                if (iG2 <= 0) {
                    i14++;
                }
            } else {
                iG2 = 0;
                i14 = Integer.MAX_VALUE;
            }
        }
        this.q = i14;
        this.r = iG2;
        for (int i15 = 0; i15 < sfgVar.size(); i15++) {
            String str2 = this.e.p;
            if (str2 != null && str2.equals(sfgVar.get(i15))) {
                i5 = i15;
                this.w = i5;
                if ((i3 & 384) == 128) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.x = z3;
                if ((i3 & 64) == 64) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.y = z4;
                boolean z7 = this.g;
                yr8 yr8Var2 = this.i;
                z5 = yr8Var2.C;
                wezVar = yr8Var2.q;
                if (f63.n(i3, z5) && (z7 || yr8Var2.z)) {
                    wezVar.getClass();
                    if (f63.n(i3, false) || !z7 || this.e.k == -1 || ((!yr8Var2.D && z) || (i6 & i3) == 0)) {
                        i7 = 1;
                    } else {
                        i7 = 2;
                    }
                }
                this.f = i7;
            }
        }
        this.w = i5;
        if ((i3 & 384) == 128) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.x = z3;
        if ((i3 & 64) == 64) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.y = z4;
        boolean z8 = this.g;
        yr8 yr8Var3 = this.i;
        z5 = yr8Var3.C;
        wezVar = yr8Var3.q;
        if (f63.n(i3, z5)) {
            wezVar.getClass();
            if (f63.n(i3, false)) {
                i7 = 1;
            } else {
                i7 = 1;
            }
        }
        this.f = i7;
    }

    @Override // defpackage.bs8
    public final int a() {
        return this.f;
    }

    @Override // defpackage.bs8
    public final boolean b(bs8 bs8Var) {
        int i;
        String str;
        ur8 ur8Var = (ur8) bs8Var;
        a aVar = ur8Var.e;
        this.i.getClass();
        a aVar2 = this.e;
        int i2 = aVar2.J;
        if (i2 == -1 || i2 != aVar.J) {
            return false;
        }
        return (this.o || ((str = aVar2.p) != null && TextUtils.equals(str, aVar.p))) && (i = aVar2.L) != -1 && i == aVar.L && this.x == ur8Var.x && this.y == ur8Var.y;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ur8 ur8Var) {
        boolean z = this.j;
        boolean z2 = this.g;
        hbo hboVarA = (z2 && z) ? ds8.k : ds8.k.a();
        boolean z3 = ur8Var.j;
        int i = ur8Var.v;
        cd5 cd5VarC = cd5.a.c(z, z3);
        Integer numValueOf = Integer.valueOf(this.l);
        Integer numValueOf2 = Integer.valueOf(ur8Var.l);
        zdt zdtVar = zdt.b;
        cd5 cd5VarB = cd5VarC.b(numValueOf, numValueOf2, zdtVar).a(this.k, ur8Var.k).a(this.m, ur8Var.m).b(Integer.valueOf(this.n), Integer.valueOf(ur8Var.n), zdtVar).c(this.s, ur8Var.s).c(this.p, ur8Var.p).b(Integer.valueOf(this.q), Integer.valueOf(ur8Var.q), zdtVar).a(this.r, ur8Var.r).c(z2, ur8Var.g).b(Integer.valueOf(this.w), Integer.valueOf(ur8Var.w), zdtVar);
        this.i.getClass();
        cd5 cd5VarB2 = cd5VarB.c(this.x, ur8Var.x).c(this.y, ur8Var.y).c(this.z, ur8Var.z).b(Integer.valueOf(this.t), Integer.valueOf(ur8Var.t), hboVarA).b(Integer.valueOf(this.u), Integer.valueOf(ur8Var.u), hboVarA);
        if (Objects.equals(this.h, ur8Var.h)) {
            cd5VarB2 = cd5VarB2.b(Integer.valueOf(this.v), Integer.valueOf(i), hboVarA);
        }
        return cd5VarB2.e();
    }
}
