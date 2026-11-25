package defpackage;

import com.qazaqtour.infra.network.service.download.area.EndpointPostAreaDownloadBoundary;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fme extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ gme i;
    public final /* synthetic */ zle j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fme(gme gmeVar, zle zleVar, Continuation continuation) {
        super(1, continuation);
        this.i = gmeVar;
        this.j = zleVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new fme(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((fme) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        uov uovVar = this.i.a;
        zle zleVar = this.j;
        rie rieVar = zleVar.a;
        vie vieVar = rieVar.c;
        EndpointPostAreaDownloadBoundary.a.C0033a.C0034a c0034a = new EndpointPostAreaDownloadBoundary.a.C0033a.C0034a(vieVar.b, vieVar.c);
        vie vieVar2 = rieVar.b;
        EndpointPostAreaDownloadBoundary.a.C0033a.C0034a c0034a2 = new EndpointPostAreaDownloadBoundary.a.C0033a.C0034a(vieVar2.b, vieVar2.c);
        vie vieVar3 = rieVar.a;
        EndpointPostAreaDownloadBoundary.a.C0033a.C0034a c0034a3 = new EndpointPostAreaDownloadBoundary.a.C0033a.C0034a(vieVar3.b, vieVar3.c);
        vie vieVar4 = rieVar.d;
        EndpointPostAreaDownloadBoundary.a aVar = new EndpointPostAreaDownloadBoundary.a(new EndpointPostAreaDownloadBoundary.a.C0033a(c0034a, c0034a2, c0034a3, new EndpointPostAreaDownloadBoundary.a.C0033a.C0034a(vieVar4.b, vieVar4.c)), zleVar.b);
        this.h = true;
        Object objA = uovVar.a(aVar, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
