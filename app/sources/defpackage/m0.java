package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 implements c0 {
    public static final long h;
    public static final long i;
    public static final /* synthetic */ int j = 0;
    public final wvh a;
    public final WeakReference b;
    public final to6 c;
    public final io6 d;
    public final ofy e;
    public final mze f;
    public final zt9 g;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.SECONDS;
        h = bb20.G0(60, cv9Var);
        i = bb20.G0(10, cv9Var);
    }

    public m0(wvh wvhVar, WeakReference weakReference, to6 to6Var, io6 io6Var, ofy ofyVar, mze mzeVar, zt9 zt9Var) {
        wvhVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.a = wvhVar;
        this.b = weakReference;
        this.c = to6Var;
        this.d = io6Var;
        this.e = ofyVar;
        this.f = mzeVar;
        this.g = zt9Var;
    }

    public final void a() {
        ((puv) ((y830) this.a.get()).a("ATWatchdog").d).k(new d0(new hvp("ATWatchdogScheduler", "dequeue"), (byte) 0), tvu.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        g0 g0Var;
        Object fctVar;
        if (yk6Var instanceof g0) {
            g0Var = (g0) yk6Var;
            int i2 = g0Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                g0Var.j = i2 - Level.ALL_INT;
            } else {
                g0Var = new g0(this, yk6Var);
            }
        } else {
            g0Var = new g0(this, yk6Var);
        }
        Object objY = g0Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = g0Var.j;
        Continuation continuation = null;
        try {
            if (i3 == 0) {
                hzg.W(objY);
                ect ectVar = gct.c;
                long j2 = i;
                l0 l0Var = new l0(this, continuation, (byte) 0);
                g0Var.j = 1;
                objY = isi.Y(cn1.n0(j2), l0Var, g0Var);
                if (objY == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objY);
            }
            fctVar = (Boolean) objY;
            fctVar.getClass();
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) == null) {
            return (Boolean) fctVar;
        }
        tfj.c(this.e.a(), "ATWatchdogScheduler", "Track recorder status did not emit as active within timeout, cancelling", null, 12);
        return Boolean.FALSE;
    }
}
