package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aey implements be1 {
    public final wd20 a;
    public final o210 b;
    public Object c;
    public Object d;
    public af1 e;
    public af1 f;
    public final af1 g;
    public long h;
    public af1 i;

    public aey(te1 te1Var, o210 o210Var, Object obj, Object obj2, af1 af1Var) {
        this.a = te1Var.a(o210Var);
        this.b = o210Var;
        this.c = obj2;
        this.d = obj;
        this.e = (af1) o210Var.a.invoke(obj);
        Function1 function1 = o210Var.a;
        this.f = (af1) function1.invoke(obj2);
        this.g = af1Var != null ? o41.n(af1Var) : ((af1) function1.invoke(obj)).c();
        this.h = -1L;
    }

    public final void a(Object obj) {
        if (Intrinsics.f(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (af1) this.b.a.invoke(obj);
        this.i = null;
        this.h = -1L;
    }

    @Override // defpackage.be1
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.be1
    public final af1 c(long j) {
        if (!d(j)) {
            return this.a.o(j, this.e, this.f, this.g);
        }
        af1 af1Var = this.i;
        if (af1Var != null) {
            return af1Var;
        }
        af1 af1VarM = this.a.m(this.e, this.f, this.g);
        this.i = af1VarM;
        return af1VarM;
    }

    @Override // defpackage.be1
    public final long e() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jC = this.a.c(this.e, this.f, this.g);
        this.h = jC;
        return jC;
    }

    @Override // defpackage.be1
    public final o210 f() {
        return this.b;
    }

    @Override // defpackage.be1
    public final Object g(long j) {
        if (d(j)) {
            return this.c;
        }
        af1 af1VarU = this.a.u(j, this.e, this.f, this.g);
        int iB = af1VarU.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(af1VarU.a(i))) {
                hyq.b("AnimationVector cannot contain a NaN. " + af1VarU + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.invoke(af1VarU);
    }

    @Override // defpackage.be1
    public final Object h() {
        return this.c;
    }

    public final void i(Object obj) {
        if (Intrinsics.f(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (af1) this.b.a.invoke(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (e() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
