package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o13 extends knf {
    public int w0 = 0;
    public boolean x0 = true;
    public int y0 = 0;
    public boolean z0 = false;

    @Override // defpackage.w86
    public final boolean C() {
        return this.z0;
    }

    @Override // defpackage.w86
    public final boolean D() {
        return this.z0;
    }

    public final boolean Y() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.v0;
            if (i4 >= i) {
                break;
            }
            w86 w86Var = this.u0[i4];
            if ((this.x0 || w86Var.d()) && ((((i2 = this.w0) == 0 || i2 == 1) && !w86Var.C()) || (((i3 = this.w0) == 2 || i3 == 3) && !w86Var.D()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.v0; i5++) {
            w86 w86Var2 = this.u0[i5];
            if (this.x0 || w86Var2.d()) {
                if (!z2) {
                    int i6 = this.w0;
                    if (i6 == 0) {
                        iMax = w86Var2.k(i76.LEFT).d();
                    } else if (i6 == 1) {
                        iMax = w86Var2.k(i76.RIGHT).d();
                    } else if (i6 == 2) {
                        iMax = w86Var2.k(i76.TOP).d();
                    } else if (i6 == 3) {
                        iMax = w86Var2.k(i76.BOTTOM).d();
                    }
                    z2 = true;
                }
                int i7 = this.w0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, w86Var2.k(i76.LEFT).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, w86Var2.k(i76.RIGHT).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, w86Var2.k(i76.TOP).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, w86Var2.k(i76.BOTTOM).d());
                }
            }
        }
        int i8 = iMax + this.y0;
        int i9 = this.w0;
        if (i9 == 0 || i9 == 1) {
            M(i8, i8);
        } else {
            N(i8, i8);
        }
        this.z0 = true;
        return true;
    }

    public final int Z() {
        int i = this.w0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.w86
    public final void c(xci xciVar, boolean z) {
        boolean z2;
        int i;
        int i2;
        j76[] j76VarArr = this.R;
        j76 j76Var = this.J;
        j76VarArr[0] = j76Var;
        int i3 = 2;
        j76 j76Var2 = this.K;
        j76VarArr[2] = j76Var2;
        j76 j76Var3 = this.L;
        j76VarArr[1] = j76Var3;
        j76 j76Var4 = this.M;
        j76VarArr[3] = j76Var4;
        for (j76 j76Var5 : j76VarArr) {
            j76Var5.i = xciVar.k(j76Var5);
        }
        int i4 = this.w0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        j76 j76Var6 = j76VarArr[i4];
        if (!this.z0) {
            Y();
        }
        if (this.z0) {
            this.z0 = false;
            int i5 = this.w0;
            if (i5 == 0 || i5 == 1) {
                xciVar.d(j76Var.i, this.a0);
                xciVar.d(j76Var3.i, this.a0);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    xciVar.d(j76Var2.i, this.b0);
                    xciVar.d(j76Var4.i, this.b0);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.v0) {
                z2 = false;
                break;
            }
            w86 w86Var = this.u0[i6];
            if ((this.x0 || w86Var.d()) && ((((i2 = this.w0) == 0 || i2 == 1) && w86Var.U[0] == v86.MATCH_CONSTRAINT && w86Var.J.f != null && w86Var.L.f != null) || ((i2 == 2 || i2 == 3) && w86Var.U[1] == v86.MATCH_CONSTRAINT && w86Var.K.f != null && w86Var.M.f != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = j76Var.g() || j76Var3.g();
        boolean z4 = j76Var2.g() || j76Var4.g();
        int i7 = !(!z2 && (((i = this.w0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.v0) {
            w86 w86Var2 = this.u0[i8];
            if (this.x0 || w86Var2.d()) {
                zrw zrwVarK = xciVar.k(w86Var2.R[this.w0]);
                j76[] j76VarArr2 = w86Var2.R;
                int i9 = this.w0;
                j76 j76Var7 = j76VarArr2[i9];
                j76Var7.i = zrwVarK;
                j76 j76Var8 = j76Var7.f;
                int i10 = (j76Var8 == null || j76Var8.d != this) ? 0 : j76Var7.g;
                if (i9 == 0 || i9 == i3) {
                    zrw zrwVar = j76Var6.i;
                    int i11 = this.y0 - i10;
                    n52 n52VarL = xciVar.l();
                    zrw zrwVarM = xciVar.m();
                    zrwVarM.e = 0;
                    n52VarL.c(zrwVar, zrwVarK, zrwVarM, i11);
                    xciVar.c(n52VarL);
                } else {
                    zrw zrwVar2 = j76Var6.i;
                    int i12 = this.y0 + i10;
                    n52 n52VarL2 = xciVar.l();
                    zrw zrwVarM2 = xciVar.m();
                    zrwVarM2.e = 0;
                    n52VarL2.b(zrwVar2, zrwVarK, zrwVarM2, i12);
                    xciVar.c(n52VarL2);
                }
                xciVar.e(j76Var6.i, zrwVarK, this.y0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.w0;
        if (i13 == 0) {
            xciVar.e(j76Var3.i, j76Var.i, 0, 8);
            xciVar.e(j76Var.i, this.V.L.i, 0, 4);
            xciVar.e(j76Var.i, this.V.J.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            xciVar.e(j76Var.i, j76Var3.i, 0, 8);
            xciVar.e(j76Var.i, this.V.J.i, 0, 4);
            xciVar.e(j76Var.i, this.V.L.i, 0, 0);
        } else if (i13 == 2) {
            xciVar.e(j76Var4.i, j76Var2.i, 0, 8);
            xciVar.e(j76Var2.i, this.V.M.i, 0, 4);
            xciVar.e(j76Var2.i, this.V.K.i, 0, 0);
        } else if (i13 == 3) {
            xciVar.e(j76Var2.i, j76Var4.i, 0, 8);
            xciVar.e(j76Var2.i, this.V.K.i, 0, 4);
            xciVar.e(j76Var2.i, this.V.M.i, 0, 0);
        }
    }

    @Override // defpackage.w86
    public final boolean d() {
        return true;
    }

    @Override // defpackage.knf, defpackage.w86
    public final void h(w86 w86Var, HashMap map) {
        super.h(w86Var, map);
        o13 o13Var = (o13) w86Var;
        this.w0 = o13Var.w0;
        this.x0 = o13Var.x0;
        this.y0 = o13Var.y0;
    }

    @Override // defpackage.w86
    public final String toString() {
        String strP = u.p(new StringBuilder("[Barrier] "), this.k0, " {");
        for (int i = 0; i < this.v0; i++) {
            w86 w86Var = this.u0[i];
            if (i > 0) {
                strP = strP.concat(", ");
            }
            strP = strP + w86Var.k0;
        }
        return strP.concat("}");
    }
}
