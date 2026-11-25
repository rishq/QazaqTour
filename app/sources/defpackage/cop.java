package defpackage;

import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cop extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ iop i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cop(iop iopVar, Continuation continuation) {
        super(2, continuation);
        this.i = iopVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        cop copVar = new cop(this.i, continuation);
        copVar.h = obj;
        return copVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((cop) create((z1e) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        z1e z1eVar = (z1e) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Object objC = wnp.c(z1eVar.b, new w5l(this.i, (byte) 25));
        Throwable thB = gct.b(objC);
        if (thB == null) {
            return new ihp((xfp) objC);
        }
        return thB instanceof NetworkDisconnectedException ? ghp.a : fhp.a;
    }
}
