package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hpw implements nbd {
    public final npw b;
    public final ch8 c;
    public final te1 d;
    public final ezu e = hzu.c;

    public hpw(npw npwVar, ch8 ch8Var, te1 te1Var) {
        this.b = npwVar;
        this.c = ch8Var;
        this.d = te1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(xyu xyuVar, float f, Function1 function1, yk6 yk6Var) {
        dpw dpwVar;
        Function1 function2;
        if (yk6Var instanceof dpw) {
            dpwVar = (dpw) yk6Var;
            int i = dpwVar.k;
            if ((i & Level.ALL_INT) != 0) {
                dpwVar.k = i - Level.ALL_INT;
            } else {
                dpwVar = new dpw(this, yk6Var);
            }
        } else {
            dpwVar = new dpw(this, yk6Var);
        }
        Object objK0 = dpwVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dpwVar.k;
        if (i2 == 0) {
            hzg.W(objK0);
            h5v h5vVar = new h5v(this, f, function1, xyuVar, null);
            dpwVar.h = function1;
            dpwVar.k = 1;
            objK0 = ln1.K0(this.e, h5vVar, dpwVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            function2 = function1;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = dpwVar.h;
            hzg.W(objK0);
        }
        oe1 oe1Var = (oe1) objK0;
        function2.invoke(new Float(0.0f));
        return oe1Var;
    }

    @Override // defpackage.nbd
    public Object b(xyu xyuVar, float f, Continuation continuation) {
        return c(xyuVar, f, u8o.t, (yk6) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(xyu xyuVar, float f, Function1 function1, yk6 yk6Var) {
        fpw fpwVar;
        if (yk6Var instanceof fpw) {
            fpwVar = (fpw) yk6Var;
            int i = fpwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fpwVar.j = i - Level.ALL_INT;
            } else {
                fpwVar = new fpw(this, yk6Var);
            }
        } else {
            fpwVar = new fpw(this, yk6Var);
        }
        Object objA = fpwVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = fpwVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            fpwVar.j = 1;
            objA = a(xyuVar, f, function1, fpwVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        oe1 oe1Var = (oe1) objA;
        return new Float(((Number) oe1Var.a()).floatValue() != 0.0f ? ((Number) oe1Var.b().c()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(xyu xyuVar, float f, float f2, epw epwVar, yk6 yk6Var) {
        gpw gpwVar;
        float f3;
        mr1 kvfVar;
        if (yk6Var instanceof gpw) {
            gpwVar = (gpw) yk6Var;
            int i = gpwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gpwVar.j = i - Level.ALL_INT;
            } else {
                gpwVar = new gpw(this, yk6Var);
            }
        } else {
            gpwVar = new gpw(this, yk6Var);
        }
        gpw gpwVar2 = gpwVar;
        Object objD = gpwVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gpwVar2.j;
        if (i2 == 0) {
            hzg.W(objD);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return p45.a(28, f, f2);
            }
            gpwVar2.j = 1;
            ch8 ch8Var = this.c;
            if (Math.abs(uq50.o(ch8Var, 0.0f, f2)) >= Math.abs(f)) {
                kvfVar = new ox50((Object) ch8Var, (byte) 16);
                f3 = f2;
            } else {
                f3 = f2;
                kvfVar = new kvf(this.d);
            }
            objD = x2j.D(xyuVar, f, f3, kvfVar, epwVar, gpwVar2);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        return ((oe1) objD).c();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hpw) {
            hpw hpwVar = (hpw) obj;
            if (Intrinsics.f(hpwVar.d, this.d) && Intrinsics.f(hpwVar.c, this.c) && Intrinsics.f(hpwVar.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.c.hashCode() + (this.d.hashCode() * 31)) * 31);
    }
}
