package defpackage;

import androidx.compose.ui.input.pointer.CancelTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class swx implements j39, Continuation {
    public final /* synthetic */ uwx b;
    public final d74 c;
    public d74 d;
    public nsq e = nsq.Main;
    public final h f = h.b;
    public final /* synthetic */ uwx g;

    public swx(uwx uwxVar, d74 d74Var) {
        this.g = uwxVar;
        this.b = uwxVar;
        this.c = d74Var;
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.b.N(f);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.b.R(j);
    }

    public final Object a(nsq nsqVar, x23 x23Var) {
        d74 d74Var = new d74(1, ozg.b(x23Var));
        d74Var.q();
        this.e = nsqVar;
        this.d = d74Var;
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b();
    }

    public final long d() {
        uwx uwxVar = this.g;
        long jL0 = uwxVar.L0(ln1.y0(uwxVar).B.e());
        long j = uwxVar.A;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jL0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jL0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final zj20 f() {
        return ln1.y0(this.g).B;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, Function2 function2, x23 x23Var) throws Throwable {
        pwx pwxVar;
        Throwable th;
        y1x y1xVar;
        d74 d74Var;
        if (x23Var instanceof pwx) {
            pwxVar = (pwx) x23Var;
            int i = pwxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                pwxVar.k = i - Level.ALL_INT;
            } else {
                pwxVar = new pwx(this, x23Var);
            }
        } else {
            pwxVar = new pwx(this, x23Var);
        }
        Object objInvoke = pwxVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = pwxVar.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y1xVar = pwxVar.h;
            try {
                hzg.W(objInvoke);
                y1xVar.a(CancelTimeoutCancellationException.b);
                return objInvoke;
            } catch (Throwable th2) {
                th = th2;
                y1xVar.a(CancelTimeoutCancellationException.b);
                throw th;
            }
        }
        hzg.W(objInvoke);
        if (j <= 0 && (d74Var = this.d) != null) {
            ect ectVar = gct.c;
            d74Var.resumeWith(new fct(new PointerEventTimeoutCancellationException(j)));
        }
        y1x y1xVarF0 = ln1.f0(this.g.Q0(), null, null, new qwx(j, this, null), 3);
        try {
            pwxVar.h = y1xVarF0;
            pwxVar.k = 1;
            objInvoke = function2.invoke(this, pwxVar);
            if (objInvoke == obj) {
                return obj;
            }
            y1xVar = y1xVarF0;
            y1xVar.a(CancelTimeoutCancellationException.b);
            return objInvoke;
        } catch (Throwable th3) {
            th = th3;
            y1xVar = y1xVarF0;
            y1xVar.a(CancelTimeoutCancellationException.b);
            throw th;
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(long j, Function2 function2, x23 x23Var) {
        rwx rwxVar;
        if (x23Var instanceof rwx) {
            rwxVar = (rwx) x23Var;
            int i = rwxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rwxVar.j = i - Level.ALL_INT;
            } else {
                rwxVar = new rwx(this, x23Var);
            }
        } else {
            rwxVar = new rwx(this, x23Var);
        }
        Object obj = rwxVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = rwxVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                rwxVar.j = 1;
                Object objG = g(j, function2, rwxVar);
                return objG == obj2 ? obj2 : objG;
            }
            if (i2 == 1) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (PointerEventTimeoutCancellationException unused) {
            return null;
        }
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.b.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.b.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.b.p0(i);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return f / this.b.b();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        uwx uwxVar = this.g;
        synchronized (uwxVar.x) {
            uwxVar.w.l(this);
            Unit unit = Unit.a;
        }
        this.c.resumeWith(obj);
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.b.t(j);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.u0();
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.b.b() * f;
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.b.z(f);
    }
}
