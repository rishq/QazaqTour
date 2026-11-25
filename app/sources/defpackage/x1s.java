package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x1s {
    public final rcg a;
    public final List b;
    public final int c;
    public final rcg d;
    public final dhw e;
    public final lxa f;
    public final boolean g;

    public x1s(rcg rcgVar, List list, int i, rcg rcgVar2, dhw dhwVar, lxa lxaVar, boolean z) {
        this.a = rcgVar;
        this.b = list;
        this.c = i;
        this.d = rcgVar2;
        this.e = dhwVar;
        this.f = lxaVar;
        this.g = z;
    }

    public final void a(rcg rcgVar, ovg ovgVar) {
        Context context = rcgVar.a;
        rcg rcgVar2 = this.a;
        if (context != rcgVar2.a) {
            wg3.n("Interceptor '", ovgVar, "' cannot modify the request's context.");
            return;
        }
        if (rcgVar.b == ofj.u) {
            wg3.n("Interceptor '", ovgVar, "' cannot set the request's data to null.");
            return;
        }
        if (rcgVar.c != rcgVar2.c) {
            wg3.n("Interceptor '", ovgVar, "' cannot modify the request's target.");
        } else if (rcgVar.v != rcgVar2.v) {
            wg3.n("Interceptor '", ovgVar, "' cannot modify the request's lifecycle.");
        } else {
            if (rcgVar.w == rcgVar2.w) {
                return;
            }
            wg3.n("Interceptor '", ovgVar, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(rcg rcgVar, yk6 yk6Var) {
        v1s v1sVar;
        ovg ovgVar;
        Object objA;
        if (yk6Var instanceof v1s) {
            v1sVar = (v1s) yk6Var;
            int i = v1sVar.l;
            if ((i & Level.ALL_INT) != 0) {
                v1sVar.l = i - Level.ALL_INT;
            } else {
                v1sVar = new v1s(this, yk6Var);
            }
        } else {
            v1sVar = new v1s(this, yk6Var);
        }
        Object obj = v1sVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v1sVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            List list = this.b;
            int i3 = this.c;
            if (i3 > 0) {
                a(rcgVar, (ovg) list.get(i3 - 1));
            }
            ovgVar = (ovg) list.get(i3);
            x1s x1sVar = new x1s(this.a, this.b, i3 + 1, rcgVar, this.e, this.f, this.g);
            v1sVar.h = this;
            v1sVar.i = ovgVar;
            v1sVar.l = 1;
            objA = ovgVar.a(x1sVar, v1sVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ovg ovgVar2 = v1sVar.i;
            x1s x1sVar2 = v1sVar.h;
            hzg.W(obj);
            ovgVar = ovgVar2;
            this = x1sVar2;
            objA = obj;
        }
        wcg wcgVar = (wcg) objA;
        this.a(wcgVar.b(), ovgVar);
        return wcgVar;
    }
}
