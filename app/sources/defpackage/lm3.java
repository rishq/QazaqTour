package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lm3 implements hq20 {
    public Object b = um3.p;
    public d74 c;
    public final /* synthetic */ sm3 d;

    public lm3(sm3 sm3Var) {
        this.d = sm3Var;
    }

    public final Object a(Continuation continuation) throws Throwable {
        th4 th4VarH;
        Boolean bool;
        Object obj = this.b;
        boolean z = true;
        if (obj == um3.p || obj == um3.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sm3.j;
            sm3 sm3Var = this.d;
            th4 th4Var = (th4) atomicReferenceFieldUpdater.get(sm3Var);
            while (!sm3Var.w()) {
                long andIncrement = sm3.f.getAndIncrement(sm3Var);
                int i = um3.b;
                long j = andIncrement / ((long) i);
                int i2 = (int) (andIncrement % ((long) i));
                if (th4Var.e != j) {
                    th4VarH = sm3Var.h(j, th4Var);
                    if (th4VarH == null) {
                        continue;
                    }
                } else {
                    th4VarH = th4Var;
                }
                Object objI = sm3Var.I(th4VarH, i2, andIncrement, null);
                th4 th4Var2 = th4VarH;
                pq8 pq8Var = um3.m;
                vr vrVar = null;
                if (objI == pq8Var) {
                    k530.f("unreachable");
                    return null;
                }
                pq8 pq8Var2 = um3.o;
                if (objI == pq8Var2) {
                    if (andIncrement < sm3Var.r()) {
                        th4Var2.b();
                    }
                    th4Var = th4Var2;
                } else {
                    if (objI == um3.n) {
                        sm3 sm3Var2 = this.d;
                        d74 d74VarI = uq50.I(ozg.b(continuation));
                        try {
                            this.c = d74VarI;
                            Object objI2 = sm3Var2.I(th4Var2, i2, andIncrement, this);
                            Function1 function1 = sm3Var2.c;
                            if (objI2 != pq8Var) {
                                if (objI2 == pq8Var2) {
                                    if (andIncrement < sm3Var2.r()) {
                                        th4Var2.b();
                                    }
                                    th4 th4Var3 = (th4) sm3.j.get(sm3Var2);
                                    while (true) {
                                        if (sm3Var2.w()) {
                                            d74 d74Var = this.c;
                                            d74Var.getClass();
                                            this.c = null;
                                            this.b = um3.l;
                                            Throwable thM = sm3Var.m();
                                            if (thM != null) {
                                                ect ectVar = gct.c;
                                                d74Var.resumeWith(new fct(thM));
                                                break;
                                            }
                                            ect ectVar2 = gct.c;
                                            d74Var.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = sm3.f.getAndIncrement(sm3Var2);
                                        long j2 = um3.b;
                                        long j3 = andIncrement2 / j2;
                                        int i3 = (int) (andIncrement2 % j2);
                                        if (th4Var3.e != j3) {
                                            th4 th4VarH2 = sm3Var2.h(j3, th4Var3);
                                            if (th4VarH2 != null) {
                                                th4Var3 = th4VarH2;
                                            }
                                        }
                                        Object objI3 = sm3Var2.I(th4Var3, i3, andIncrement2, this);
                                        if (objI3 == um3.m) {
                                            b(th4Var3, i3);
                                            break;
                                        }
                                        if (objI3 == um3.o) {
                                            if (andIncrement2 < sm3Var2.r()) {
                                                th4Var3.b();
                                            }
                                        } else {
                                            if (objI3 == um3.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            th4Var3.b();
                                            this.b = objI3;
                                            this.c = null;
                                            bool = Boolean.TRUE;
                                            if (function1 != null) {
                                                vrVar = new vr(function1, objI3, (byte) 5);
                                            }
                                        }
                                    }
                                } else {
                                    th4Var2.b();
                                    this.b = objI2;
                                    this.c = null;
                                    bool = Boolean.TRUE;
                                    if (function1 != null) {
                                        vrVar = new vr(function1, objI2, (byte) 5);
                                    }
                                }
                                d74VarI.v(bool, vrVar);
                                break;
                            }
                            b(th4Var2, i2);
                            Object objO = d74VarI.o();
                            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                            return objO;
                        } catch (Throwable th) {
                            d74VarI.A();
                            throw th;
                        }
                    }
                    th4Var2.b();
                    this.b = objI;
                }
            }
            this.b = um3.l;
            Throwable thM2 = sm3Var.m();
            if (thM2 != null) {
                int i4 = c0x.a;
                throw thM2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.hq20
    public final void b(nbv nbvVar, int i) {
        d74 d74Var = this.c;
        if (d74Var != null) {
            d74Var.b(nbvVar, i);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.b;
        pq8 pq8Var = um3.p;
        if (obj == pq8Var) {
            k530.f("`hasNext()` has not been invoked");
            return null;
        }
        this.b = pq8Var;
        if (obj != um3.l) {
            return obj;
        }
        Throwable thO = this.d.o();
        int i = c0x.a;
        throw thO;
    }
}
