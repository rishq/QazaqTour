package defpackage;

import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class npg extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ opg j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ npg(opg opgVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = opgVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new npg(this.j, this.k, continuation, (byte) 0);
            default:
                return new npg(this.j, this.k, continuation, (byte) 1);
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
        return ((npg) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                long j = this.k;
                opg opgVar = this.j;
                if (!z) {
                    hzg.W(obj);
                    yza yzaVar = opgVar.b;
                    mpg mpgVar = new mpg(opgVar, j, null, (byte) 0);
                    nm9 nm9Var = new nm9(2, null, HttpConstants.CR);
                    this.i = true;
                    objA = yzaVar.a(mpgVar, nm9Var, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                Throwable thB = gct.b(objA);
                if (thB == null) {
                    return new x7h((ld4) objA);
                }
                if (thB instanceof NetworkDisconnectedException) {
                    return w7h.a;
                }
                opgVar.a("joining", j, thB);
                return v7h.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                long j2 = this.k;
                opg opgVar2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    yza yzaVar2 = opgVar2.b;
                    mpg mpgVar2 = new mpg(opgVar2, j2, null, (byte) 1);
                    nm9 nm9Var2 = new nm9(2, null, (byte) 14);
                    this.i = true;
                    objA2 = yzaVar2.a(mpgVar2, nm9Var2, this);
                    if (objA2 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA2 = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(objA2);
                if (thB2 == null) {
                    return new p2i((ld4) objA2);
                }
                if (thB2 instanceof NetworkDisconnectedException) {
                    return o2i.a;
                }
                opgVar2.a("leaving", j2, thB2);
                return n2i.a;
        }
    }
}
