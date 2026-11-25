package defpackage;

import androidx.media3.common.a;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zr8 extends bs8 implements Comparable {
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final boolean o;

    public zr8(int i, gbz gbzVar, int i2, yr8 yr8Var, int i3, String str, String str2) {
        int iG;
        super(i, gbzVar, i2);
        int i4 = 0;
        this.g = f63.n(i3, false);
        int i5 = this.e.e;
        int i6 = yr8Var.u;
        sfg sfgVar = yr8Var.r;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.i = (i7 & 2) != 0;
        sfg sfgVarZ = str2 != null ? sfg.z(str2) : sfgVar.isEmpty() ? sfg.z("") : sfgVar;
        int i8 = 0;
        while (true) {
            if (i8 >= sfgVarZ.size()) {
                iG = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ds8.g(this.e, (String) sfgVarZ.get(i8), false);
                if (iG > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.j = i8;
        this.k = iG;
        int i9 = str2 != null ? 1088 : 0;
        int i10 = this.e.f;
        hbo hboVar = ds8.k;
        int iBitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.l = iBitCount;
        a aVar = this.e;
        this.o = (1088 & aVar.f) != 0;
        int iF = ds8.f(aVar, yr8Var.s);
        this.m = iF;
        int iG2 = ds8.g(this.e, str, ds8.h(str) == null);
        this.n = iG2;
        boolean z = iG > 0 || (sfgVar.isEmpty() && iBitCount > 0) || ((sfgVar.isEmpty() && iF != Integer.MAX_VALUE) || this.h || (this.i && iG2 > 0));
        if (f63.n(i3, yr8Var.C) && z) {
            i4 = 1;
        }
        this.f = i4;
    }

    @Override // defpackage.bs8
    public final int a() {
        return this.f;
    }

    @Override // defpackage.bs8
    public final boolean b(bs8 bs8Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zr8 zr8Var) {
        cd5 cd5VarC = cd5.a.c(this.g, zr8Var.g);
        Integer numValueOf = Integer.valueOf(this.j);
        Integer numValueOf2 = Integer.valueOf(zr8Var.j);
        Comparator comparator = zdt.b;
        cd5 cd5VarB = cd5VarC.b(numValueOf, numValueOf2, comparator);
        int i = zr8Var.k;
        int i2 = this.k;
        cd5 cd5VarA = cd5VarB.a(i2, i);
        int i3 = zr8Var.l;
        int i4 = this.l;
        cd5 cd5VarC2 = cd5VarA.a(i4, i3).b(Integer.valueOf(this.m), Integer.valueOf(zr8Var.m), comparator).c(this.h, zr8Var.h);
        Boolean boolValueOf = Boolean.valueOf(this.i);
        Boolean boolValueOf2 = Boolean.valueOf(zr8Var.i);
        if (i2 == 0) {
            comparator = jml.b;
        }
        cd5 cd5VarA2 = cd5VarC2.b(boolValueOf, boolValueOf2, comparator).a(this.n, zr8Var.n);
        if (i4 == 0) {
            cd5VarA2 = cd5VarA2.d(this.o, zr8Var.o);
        }
        return cd5VarA2.e();
    }
}
