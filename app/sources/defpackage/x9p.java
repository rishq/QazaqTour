package defpackage;

import com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x9p extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ParkDownloadContentWorker j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x9p(ParkDownloadContentWorker parkDownloadContentWorker, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = parkDownloadContentWorker;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ParkDownloadContentWorker parkDownloadContentWorker = this.j;
        switch (b) {
            case 0:
                return new x9p(parkDownloadContentWorker, continuation, (byte) 0);
            default:
                return new x9p(parkDownloadContentWorker, continuation, (byte) 1);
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
        return ((x9p) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ParkDownloadContentWorker parkDownloadContentWorker = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA0 = al6.a0(new vc1(parkDownloadContentWorker, continuation, (byte) 8), this);
                    if (objA0 != obj2) {
                        objA0 = Unit.a;
                    }
                    if (objA0 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (parkDownloadContentWorker.c(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
