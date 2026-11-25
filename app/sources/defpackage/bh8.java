package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bh8 implements be1 {
    public final ae20 a;
    public final o210 b;
    public final Object c;
    public final af1 d;
    public final af1 e;
    public final af1 f;
    public final Object g;
    public final long h;

    public bh8(ch8 ch8Var, o210 o210Var, Object obj, af1 af1Var) {
        ae20 ae20Var = new ae20(ch8Var.a);
        this.a = ae20Var;
        this.b = o210Var;
        this.c = obj;
        af1 af1Var2 = (af1) o210Var.a.invoke(obj);
        this.d = af1Var2;
        this.e = o41.n(af1Var);
        this.g = o210Var.b.invoke(ae20Var.a(af1Var2, af1Var));
        af1 af1VarC = ae20Var.c;
        if (af1VarC == null) {
            af1VarC = af1Var2.c();
            ae20Var.c = af1VarC;
        }
        int iB = af1VarC.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            af1Var2.getClass();
            jMax = Math.max(jMax, ae20Var.a.p(af1Var.a(i)));
        }
        this.h = jMax;
        af1 af1VarN = o41.n(this.a.b(jMax, this.d, af1Var));
        this.f = af1VarN;
        int iB2 = af1VarN.b();
        for (int i2 = 0; i2 < iB2; i2++) {
            af1 af1Var3 = this.f;
            float fA = af1Var3.a(i2);
            float f = this.a.e;
            af1Var3.e(i2, ixr.c(fA, -f, f));
        }
    }

    @Override // defpackage.be1
    public final boolean b() {
        return false;
    }

    @Override // defpackage.be1
    public final af1 c(long j) {
        if (d(j)) {
            return this.f;
        }
        return this.a.b(j, this.d, this.e);
    }

    @Override // defpackage.be1
    public final long e() {
        return this.h;
    }

    @Override // defpackage.be1
    public final o210 f() {
        return this.b;
    }

    @Override // defpackage.be1
    public final Object g(long j) {
        if (d(j)) {
            return this.g;
        }
        Function1 function1 = this.b.b;
        ae20 ae20Var = this.a;
        af1 af1VarC = ae20Var.b;
        af1 af1Var = this.d;
        if (af1VarC == null) {
            af1VarC = af1Var.c();
            ae20Var.b = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var2 = ae20Var.b;
            if (i >= iB) {
                if (af1Var2 != null) {
                    return function1.invoke(af1Var2);
                }
                Intrinsics.l("valueVector");
                throw null;
            }
            if (af1Var2 == null) {
                Intrinsics.l("valueVector");
                throw null;
            }
            af1Var2.e(i, ae20Var.a.f(af1Var.a(i), this.e.a(i), j));
            i++;
        }
    }

    @Override // defpackage.be1
    public final Object h() {
        return this.g;
    }
}
