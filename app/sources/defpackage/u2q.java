package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class u2q extends s2q {
    public final t2q e;
    public Object f;
    public boolean g;
    public int h;

    public u2q(t2q t2qVar, as00[] as00VarArr) {
        super(t2qVar.d, as00VarArr);
        this.e = t2qVar;
        this.h = t2qVar.f;
    }

    public final void c(int i, zr00 zr00Var, Object obj, int i2) {
        int i3 = i2 * 5;
        as00[] as00VarArr = this.b;
        if (i3 <= 30) {
            int iF = 1 << ha20.f(i, i3);
            if (zr00Var.h(iF)) {
                as00VarArr[i2].a(Integer.bitCount(zr00Var.a) * 2, zr00Var.f(iF), zr00Var.d);
                this.c = i2;
                return;
            }
            int iT = zr00Var.t(iF);
            zr00 zr00VarS = zr00Var.s(iT);
            as00VarArr[i2].a(Integer.bitCount(zr00Var.a) * 2, iT, zr00Var.d);
            c(i, zr00VarS, obj, i2 + 1);
            return;
        }
        as00 as00Var = as00VarArr[i2];
        Object[] objArr = zr00Var.d;
        as00Var.a(objArr.length, 0, objArr);
        while (true) {
            as00 as00Var2 = as00VarArr[i2];
            if (Intrinsics.f(as00Var2.b[as00Var2.d], obj)) {
                this.c = i2;
                return;
            } else {
                as00VarArr[i2].d += 2;
            }
        }
    }

    @Override // defpackage.s2q, java.util.Iterator
    public final Object next() {
        if (this.e.f != this.h) {
            b31.c();
            return null;
        }
        if (!this.d) {
            ea20.f();
            return null;
        }
        as00 as00Var = this.b[this.c];
        this.f = as00Var.b[as00Var.d];
        this.g = true;
        return super.next();
    }

    @Override // defpackage.s2q, java.util.Iterator
    public final void remove() {
        if (!this.g) {
            ea20.q();
            return;
        }
        boolean z = this.d;
        t2q t2qVar = this.e;
        if (!z) {
            p310.c(t2qVar).remove(this.f);
        } else {
            if (!z) {
                ea20.f();
                return;
            }
            as00 as00Var = this.b[this.c];
            Object obj = as00Var.b[as00Var.d];
            p310.c(t2qVar).remove(this.f);
            c(obj != null ? obj.hashCode() : 0, t2qVar.d, obj, 0);
        }
        this.f = null;
        this.g = false;
        this.h = t2qVar.f;
    }
}
