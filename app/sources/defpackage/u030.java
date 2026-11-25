package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u030 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ v030 i;
    public final /* synthetic */ nnx j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u030(v030 v030Var, nnx nnxVar, Continuation continuation) {
        super(2, continuation);
        this.i = v030Var;
        this.j = nnxVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new u030(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u030) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object p030Var;
        Object objB;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        nnx nnxVar = this.j;
        v030 v030Var = this.i;
        if (!z) {
            hzg.W(obj);
            s9 s9Var = v030Var.f;
            tfj tfjVar = v030Var.i;
            onx onxVar = s9Var.a.k.i().a;
            lxm lxmVarA = v030Var.d.a();
            if (!v030Var.c.isConnected()) {
                tfj.b(tfjVar, "WebPurchasingDelegateImpl", "Show offline message", null, 12);
                p030Var = q030.a;
            } else if (lxmVarA.a()) {
                tfj.b(tfjVar, "WebPurchasingDelegateImpl", "Show offline message (satellite)", null, 12);
                p030Var = new r030(lxmVarA instanceof kxm);
            } else if (nnxVar.Z(onxVar) <= 0) {
                tfj.b(tfjVar, "WebPurchasingDelegateImpl", "Invalid tier for purchase " + nnxVar, null, 12);
                p030Var = new p030(kqr.b);
            } else {
                p030Var = null;
            }
            if (p030Var != null) {
                return p030Var;
            }
            yza yzaVar = v030Var.b;
            t030 t030Var = new t030(v030Var, null);
            this.h = true;
            objB = yzaVar.b(t030Var, this);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        gqr gqrVar = gqr.b;
        if (thB != null) {
            tfj.k(v030Var.i, "WebPurchasingDelegateImpl", "Failed to get me response", thB, null, null, 24);
            return new p030(gqrVar);
        }
        List users = ((kfa.a) objB).getUsers();
        kfa.a.b bVar = users != null ? (kfa.a.b) CollectionsKt.firstOrNull(users) : null;
        if (bVar == null) {
            tfj.k(v030Var.i, "WebPurchasingDelegateImpl", "Failed to parse me response", null, null, null, 28);
            return new p030(gqrVar);
        }
        tfj.b(v030Var.i, "WebPurchasingDelegateImpl", "Successful response: " + bVar, null, 12);
        if (inx.b(onx.Companion, bVar.getSubscriptionTier()).Z(nnxVar) < 0) {
            return o030.a;
        }
        tfj.b(v030Var.i, "WebPurchasingDelegateImpl", "User already owns " + nnxVar, null, 12);
        ((ba20) v030Var.e.c).getClass();
        return new p030(new iqr(nnxVar));
    }
}
