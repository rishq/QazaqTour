package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class szs {
    public final to6 a;
    public final swf b;
    public final pl40 c;
    public final j3h d;

    public szs(to6 to6Var, swf swfVar) {
        to6Var.getClass();
        swfVar.getClass();
        this.a = to6Var;
        this.b = swfVar;
        this.c = new pl40((byte) 3);
        this.d = new j3h(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        rzs rzsVar;
        if (yk6Var instanceof rzs) {
            rzsVar = (rzs) yk6Var;
            int i = rzsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rzsVar.j = i - Level.ALL_INT;
            } else {
                rzsVar = new rzs(this, yk6Var);
            }
        } else {
            rzsVar = new rzs(this, yk6Var);
        }
        Object objC = rzsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rzsVar.j;
        if (i2 == 0) {
            hzg.W(objC);
            swf swfVar = this.b;
            rzsVar.j = 1;
            objC = swfVar.C(rzsVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objC);
        }
        if (((mzs) objC) != mzs.LAUNCH_INITIAL_REFRESH) {
            return objC;
        }
        pl40 pl40Var = this.c;
        synchronized (((iyu) pl40Var.c)) {
            h9 h9Var = (h9) pl40Var.e;
            h1j h1jVar = h1j.APPEND;
            e9 e9Var = e9.REQUIRES_REFRESH;
            h9Var.e(h1jVar, e9Var);
            h9Var.e(h1j.PREPEND, e9Var);
            Unit unit = Unit.a;
            ((e6x) pl40Var.d).m(null, ((h9) pl40Var.e).b());
        }
        return objC;
    }

    public final void b(h1j h1jVar, x1p x1pVar) {
        h1jVar.getClass();
        c(this.c, h1jVar, x1pVar);
    }

    public final void c(pl40 pl40Var, h1j h1jVar, x1p x1pVar) {
        byte b = 27;
        if (((Boolean) pl40Var.B(new yyq(h1jVar, x1pVar, b))).booleanValue()) {
            int i = qzs.a[h1jVar.ordinal()];
            Continuation continuation = null;
            to6 to6Var = this.a;
            if (i == 1) {
                ln1.f0(to6Var, null, null, new riq(this, continuation, b), 3);
            } else {
                ln1.f0(to6Var, null, null, new bio((Object) this, continuation, (byte) 28), 3);
            }
        }
    }
}
