package defpackage;

import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k4x extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ n4x i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4x(n4x n4xVar, long j, Continuation continuation) {
        super(2, continuation);
        this.i = n4xVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4x(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k4x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objB;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        long j = this.j;
        n4x n4xVar = this.i;
        if (!z) {
            hzg.W(obj);
            yza yzaVar = n4xVar.a;
            j4x j4xVar = new j4x(n4xVar, j, null);
            this.h = true;
            objB = yzaVar.b(j4xVar, this);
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
        if (thB == null) {
            return (mea.a) objB;
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.k(n4xVar.e.a(), "StartParkMapboxTilesDownloadUseCase", "Failed to get geometry for park ".concat(q6p.d(j)), thB, null, null, 24);
        }
        return null;
    }
}
