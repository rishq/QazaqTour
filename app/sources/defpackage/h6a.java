package defpackage;

import android.app.Activity;
import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h6a extends bl20 {
    public final ey7 c;
    public final oil d = uq50.f();
    public final m4w e = cn1.c(0, 1, null, 5);
    public final m4w f = cn1.c(0, 1, null, 5);
    public final sm3 g;
    public final eh4 h;

    public h6a(ey7 ey7Var) {
        this.c = ey7Var;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.g = sm3VarI;
        this.h = j740.S(sm3VarI);
    }

    public final Activity B6() {
        ey7 ey7Var = this.c;
        WeakReference weakReference = ((ki) ((xvh) ey7Var.g).getValue()).d;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null) {
            return activity;
        }
        tfj.k(((ofy) ey7Var.n).a(), "EmbeddedUpsellViewModel", "No resumed Activity for embedded upsell", null, null, null, 28);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C6(w5a w5aVar, yk6 yk6Var) {
        e6a e6aVar;
        if (yk6Var instanceof e6a) {
            e6aVar = (e6a) yk6Var;
            int i = e6aVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e6aVar.j = i - Level.ALL_INT;
            } else {
                e6aVar = new e6a(this, yk6Var);
            }
        } else {
            e6aVar = new e6a(this, yk6Var);
        }
        Object obj = e6aVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = e6aVar.j;
        oil oilVar = this.d;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                if (!oilVar.tryLock()) {
                    tfj.h(((ofy) this.c.n).a(), "EmbeddedUpsellViewModel", "Inline purchase already in progress; ignoring " + w5aVar, null, null, null, 28);
                    return Unit.a;
                }
                e6aVar.j = 1;
                if (D6(w5aVar, e6aVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            oilVar.c(null);
            return Unit.a;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0126, code lost:
    
        if (r0.a(r3, (defpackage.psr) r1, r5, r7, r8) == r2) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(defpackage.w5a r18, defpackage.yk6 r19) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6a.D6(w5a, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E6(UpsellTrigger.Generic generic, yk6 yk6Var) {
        g6a g6aVar;
        ymx ymxVar;
        els elsVar;
        if (yk6Var instanceof g6a) {
            g6aVar = (g6a) yk6Var;
            int i = g6aVar.m;
            if ((i & Level.ALL_INT) != 0) {
                g6aVar.m = i - Level.ALL_INT;
            } else {
                g6aVar = new g6a(this, yk6Var);
            }
        } else {
            g6aVar = new g6a(this, yk6Var);
        }
        Object objB = g6aVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g6aVar.m;
        if (i2 == 0) {
            hzg.W(objB);
            ymx ymxVar2 = (ymx) ((xvh) this.c.i).getValue();
            g6aVar.h = generic;
            g6aVar.i = ymxVar2;
            g6aVar.m = 1;
            hnx hnxVar = (hnx) ymxVar2;
            objB = hnxVar.b(generic, g6aVar);
            ymxVar = hnxVar;
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            ymx ymxVar3 = g6aVar.i;
            generic = g6aVar.h;
            hzg.W(objB);
            ymxVar = ymxVar3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = g6aVar.j;
            hzg.W(objB);
        }
        return elsVar.b;
        els elsVar2 = new els();
        a01 a01Var = new a01(elsVar2, ymxVar, generic, (Continuation) null);
        g6aVar.h = null;
        g6aVar.i = null;
        g6aVar.j = elsVar2;
        g6aVar.m = 2;
        if (((hnx) ymxVar).g((List) objB, a01Var, g6aVar) != vo6Var) {
            elsVar = elsVar2;
            return elsVar.b;
        }
        return vo6Var;
    }

    public final void F6(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        m4w m4wVar = this.e;
        if (((Number) m4wVar.j().getValue()).intValue() > 0) {
            m4wVar.a(upsellTrigger);
            return;
        }
        Activity activityB6 = B6();
        if (activityB6 != null) {
            ((car) ((baw) ((xvh) this.c.h).getValue())).c(activityB6, upsellTrigger, null);
        }
    }
}
