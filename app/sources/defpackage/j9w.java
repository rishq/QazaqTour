package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9w implements f9w {
    public final f3h a;
    public final dte b;
    public final h64 c;
    public final f2h d;
    public final io6 e;
    public final aaw f;

    public j9w(f3h f3hVar, dte dteVar, h64 h64Var, f2h f2hVar, io6 io6Var, aaw aawVar) {
        f3hVar.getClass();
        dteVar.getClass();
        h64Var.getClass();
        f2hVar.getClass();
        io6Var.getClass();
        aawVar.getClass();
        this.a = f3hVar;
        this.b = dteVar;
        this.c = h64Var;
        this.d = f2hVar;
        this.e = io6Var;
        this.f = aawVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        g9w g9wVar;
        if (yk6Var instanceof g9w) {
            g9wVar = (g9w) yk6Var;
            int i = g9wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g9wVar.j = i - Level.ALL_INT;
            } else {
                g9wVar = new g9w(this, yk6Var);
            }
        } else {
            g9wVar = new g9w(this, yk6Var);
        }
        Object objA = g9wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g9wVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            UpsellTrigger.Behavioral behavioral = UpsellTrigger.Behavioral.SecondPageView;
            g9wVar.j = 1;
            objA = ((i3h) this.a).a(behavioral, g9wVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return Boolean.valueOf(!((Boolean) objA).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(k6o k6oVar, yk6 yk6Var) {
        h9w h9wVar;
        if (yk6Var instanceof h9w) {
            h9wVar = (h9w) yk6Var;
            int i = h9wVar.k;
            if ((i & Level.ALL_INT) != 0) {
                h9wVar.k = i - Level.ALL_INT;
            } else {
                h9wVar = new h9w(this, yk6Var);
            }
        } else {
            h9wVar = new h9w(this, yk6Var);
        }
        Object objK0 = h9wVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h9wVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            i9w i9wVar = new i9w(this, k6oVar, null);
            h9wVar.h = k6oVar;
            h9wVar.k = 1;
            objK0 = ln1.K0(this.e, i9wVar, h9wVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k6oVar = h9wVar.h;
            hzg.W(objK0);
        }
        ((Boolean) objK0).getClass();
        String str = "Processing 2PV for " + k6oVar.name();
        aaw aawVar = this.f;
        aawVar.getClass();
        nn3.Companion.getClass();
        boolean z = mn3.a() == nn3.Prod;
        boolean zBooleanValue = ((Boolean) aawVar.d.a(pj10.ShowUpsellDebugToast, Boolean.FALSE, kzq.Apply)).booleanValue();
        if (!z && zBooleanValue) {
            ln1.f0(aawVar.c, aawVar.b, null, new jit(aawVar, str, continuation, (byte) 22), 2);
        }
        return objK0;
    }
}
