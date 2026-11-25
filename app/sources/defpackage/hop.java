package defpackage;

import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hop extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ tmp i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hop(tmp tmpVar, Continuation continuation) {
        super(2, continuation);
        this.i = tmpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        hop hopVar = new hop(this.i, continuation);
        hopVar.h = obj;
        return hopVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hop) create((z1e) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        pfa.a aVar;
        z1e z1eVar = (z1e) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        int i = gop.a[this.i.ordinal()];
        if (i == 1) {
            aVar = z1eVar.d;
        } else if (i == 2) {
            aVar = z1eVar.e;
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            aVar = z1eVar.f;
        }
        if (aVar == null) {
            return null;
        }
        Object objA = wnp.a(aVar);
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new ymp((smp) objA);
        }
        return thB instanceof NetworkDisconnectedException ? wmp.a : vmp.a;
    }
}
