package defpackage;

import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ynp extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ iop i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ynp(iop iopVar, long j, Continuation continuation) {
        super(2, continuation);
        this.i = iopVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ynp ynpVar = new ynp(this.i, this.j, continuation);
        ynpVar.h = obj;
        return ynpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ynp) create((z1e) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        z1e z1eVar = (z1e) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        mfa.a aVar = z1eVar.c;
        if (aVar == null) {
            return null;
        }
        Object objB = wnp.b(aVar, new h5p(aij.D(this.i.b.I(this.j).longValue())));
        Throwable thB = gct.b(objB);
        if (thB == null) {
            return new n5p((i5p) objB);
        }
        return thB instanceof NetworkDisconnectedException ? l5p.a : k5p.a;
    }
}
