package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sd8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ td8 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd8(td8 td8Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = td8Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        td8 td8Var = this.j;
        switch (b) {
            case 0:
                return new sd8(td8Var, continuation, (byte) 0);
            default:
                return new sd8(td8Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((sd8) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        xgg xggVarValueOf;
        byte b = this.h;
        td8 td8Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ofy ofyVar = td8Var.d;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        k98 k98Var = td8Var.a;
                        tr1 tr1Var = new tr1(2, continuation, (byte) 29);
                        this.i = true;
                        if (jq6.x(k98Var, tr1Var, this) == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    tfj.i(ofyVar.a(), "DatastoreInAppMessageRegistry", "Cleared active in-app message", null, 12);
                    break;
                } catch (Exception e) {
                    tfj.k(ofyVar.a(), "DatastoreInAppMessageRegistry", "Error clearing active in-app message from Datastore", e, null, null, 24);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        ycd data = td8Var.a.getData();
                        this.i = true;
                        obj = cn3.M(data, this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    String str = (String) ((ghl) obj).c(td8.g);
                    tfj.i(td8Var.d.a(), "DatastoreInAppMessageRegistry", "Currently active in-app message: " + str, null, 12);
                    return (str == null || (xggVarValueOf = xgg.valueOf(str)) == null) ? xgg.None : xggVarValueOf;
                } catch (Exception e2) {
                    tfj.k(td8Var.d.a(), "DatastoreInAppMessageRegistry", "Error reading active in-app message from Datastore", e2, null, null, 24);
                    return xgg.None;
                }
        }
    }
}
