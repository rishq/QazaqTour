package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ldf extends w86 {
    public float u0 = -1.0f;
    public int v0 = -1;
    public int w0 = -1;
    public j76 x0 = this.K;
    public int y0 = 0;
    public boolean z0;

    public ldf() {
        this.S.clear();
        this.S.add(this.x0);
        int length = this.R.length;
        for (int i = 0; i < length; i++) {
            this.R[i] = this.x0;
        }
    }

    @Override // defpackage.w86
    public final boolean C() {
        return this.z0;
    }

    @Override // defpackage.w86
    public final boolean D() {
        return this.z0;
    }

    @Override // defpackage.w86
    public final void V(xci xciVar, boolean z) {
        if (this.V == null) {
            return;
        }
        j76 j76Var = this.x0;
        xciVar.getClass();
        int iN = xci.n(j76Var);
        if (this.y0 == 1) {
            this.a0 = iN;
            this.b0 = 0;
            O(this.V.m());
            T(0);
            return;
        }
        this.a0 = 0;
        this.b0 = iN;
        T(this.V.s());
        O(0);
    }

    public final void W(int i) {
        this.x0.l(i);
        this.z0 = true;
    }

    public final void X(int i) {
        j76 j76Var;
        if (this.y0 == i) {
            return;
        }
        this.y0 = i;
        ArrayList arrayList = this.S;
        arrayList.clear();
        if (this.y0 == 1) {
            j76Var = this.J;
            this.x0 = j76Var;
        } else {
            j76Var = this.K;
            this.x0 = j76Var;
        }
        arrayList.add(j76Var);
        j76[] j76VarArr = this.R;
        int length = j76VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            j76VarArr[i2] = this.x0;
        }
    }

    @Override // defpackage.w86
    public final void c(xci xciVar, boolean z) {
        x86 x86Var = (x86) this.V;
        if (x86Var == null) {
            return;
        }
        Object objK = x86Var.k(i76.LEFT);
        Object objK2 = x86Var.k(i76.RIGHT);
        w86 w86Var = this.V;
        boolean z2 = w86Var != null && w86Var.U[0] == v86.WRAP_CONTENT;
        if (this.y0 == 0) {
            objK = x86Var.k(i76.TOP);
            objK2 = x86Var.k(i76.BOTTOM);
            w86 w86Var2 = this.V;
            z2 = w86Var2 != null && w86Var2.U[1] == v86.WRAP_CONTENT;
        }
        if (this.z0) {
            j76 j76Var = this.x0;
            if (j76Var.c) {
                zrw zrwVarK = xciVar.k(j76Var);
                xciVar.d(zrwVarK, this.x0.d());
                if (this.v0 != -1) {
                    if (z2) {
                        xciVar.f(xciVar.k(objK2), zrwVarK, 0, 5);
                    }
                } else if (this.w0 != -1 && z2) {
                    zrw zrwVarK2 = xciVar.k(objK2);
                    xciVar.f(zrwVarK, xciVar.k(objK), 0, 5);
                    xciVar.f(zrwVarK2, zrwVarK, 0, 5);
                }
                this.z0 = false;
                return;
            }
        }
        if (this.v0 != -1) {
            zrw zrwVarK3 = xciVar.k(this.x0);
            xciVar.e(zrwVarK3, xciVar.k(objK), this.v0, 8);
            if (z2) {
                xciVar.f(xciVar.k(objK2), zrwVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.w0 != -1) {
            zrw zrwVarK4 = xciVar.k(this.x0);
            zrw zrwVarK5 = xciVar.k(objK2);
            xciVar.e(zrwVarK4, zrwVarK5, -this.w0, 8);
            if (z2) {
                xciVar.f(zrwVarK4, xciVar.k(objK), 0, 5);
                xciVar.f(zrwVarK5, zrwVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.u0 != -1.0f) {
            zrw zrwVarK6 = xciVar.k(this.x0);
            zrw zrwVarK7 = xciVar.k(objK2);
            float f = this.u0;
            n52 n52VarL = xciVar.l();
            n52VarL.d.g(zrwVarK6, -1.0f);
            n52VarL.d.g(zrwVarK7, f);
            xciVar.c(n52VarL);
        }
    }

    @Override // defpackage.w86
    public final boolean d() {
        return true;
    }

    @Override // defpackage.w86
    public final void h(w86 w86Var, HashMap map) {
        super.h(w86Var, map);
        ldf ldfVar = (ldf) w86Var;
        this.u0 = ldfVar.u0;
        this.v0 = ldfVar.v0;
        this.w0 = ldfVar.w0;
        X(ldfVar.y0);
    }

    @Override // defpackage.w86
    public final j76 k(i76 i76Var) {
        int i = kdf.a[i76Var.ordinal()];
        if (i == 1 || i == 2) {
            if (this.y0 == 1) {
                return this.x0;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.y0 == 0) {
            return this.x0;
        }
        return null;
    }
}
