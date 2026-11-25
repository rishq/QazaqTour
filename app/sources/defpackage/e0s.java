package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0s implements xhx {
    public final long b;
    public bix c;
    public final sm3 d;

    public e0s(int i, im3 im3Var, long j) {
        this.b = j;
        this.d = ut3.I(i == 0 ? 1 : i, im3Var, null, 4);
    }

    @Override // defpackage.xhx
    public final void a() {
        this.d.close(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) throws Throwable {
        d0s d0sVar;
        Object objC;
        if (yk6Var instanceof d0s) {
            d0sVar = (d0s) yk6Var;
            int i = d0sVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d0sVar.j = i - Level.ALL_INT;
            } else {
                d0sVar = new d0s(this, yk6Var);
            }
        } else {
            d0sVar = new d0s(this, yk6Var);
        }
        Object obj = d0sVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d0sVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            d0sVar.j = 1;
            objC = sm3.C(this.d, d0sVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((sh4) obj).a;
        }
        Throwable thA = sh4.a(objC);
        if (thA != null) {
            throw thA;
        }
        if (objC instanceof rh4) {
            return null;
        }
        return objC;
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        this.c = bixVar;
        if (bixVar != null) {
            bixVar.request(this.b);
        } else {
            Intrinsics.l("subscription");
            throw null;
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        sm3 sm3Var = this.d;
        if (sm3Var.mo44trySendJP2dKIU(obj) instanceof rh4) {
            bwm.p("Element ", obj, " was not added to channel because it was full, ", sm3Var);
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.d.c(th, false);
    }
}
