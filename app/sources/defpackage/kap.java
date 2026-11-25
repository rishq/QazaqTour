package defpackage;

import com.qazaqtour.qazaqtour.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kap extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ParkDownloadEducationActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kap(ParkDownloadEducationActivity parkDownloadEducationActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = parkDownloadEducationActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ParkDownloadEducationActivity parkDownloadEducationActivity = this.j;
        switch (b) {
            case 0:
                return new kap(parkDownloadEducationActivity, continuation, (byte) 0);
            default:
                return new kap(parkDownloadEducationActivity, continuation, (byte) 1);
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
        return ((kap) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ParkDownloadEducationActivity parkDownloadEducationActivity = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    oap oapVar = parkDownloadEducationActivity.q;
                    if (oapVar == null) {
                        Intrinsics.l("parkDownloadEventBridge");
                        throw null;
                    }
                    eh4 eh4Var = oapVar.b;
                    jap japVar = new jap(parkDownloadEducationActivity);
                    this.i = true;
                    if (eh4Var.collect(japVar, this) == vo6Var) {
                        return vo6Var;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    kap kapVar = new kap(parkDownloadEducationActivity, continuation, (byte) 0);
                    this.i = true;
                    if (e78.Q(parkDownloadEducationActivity, k7iVar, kapVar, this) == vo6Var2) {
                        return vo6Var2;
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
