package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gdf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ bl20 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdf(uw00 uw00Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.l = uw00Var;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        bl20 bl20Var = this.l;
        switch (b) {
            case 0:
                return new gdf((idf) bl20Var, continuation, this.j, this.k, (byte) 0);
            case 1:
                return new gdf((b) bl20Var, continuation, this.j, this.k, (byte) 1);
            case 2:
                long j = this.k;
                return new gdf(this.j, (dfs) bl20Var, j, continuation);
            default:
                return new gdf((uw00) bl20Var, this.j, this.k, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((gdf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        long j2 = this.j;
        bl20 bl20Var = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sm3 sm3Var = ((idf) bl20Var).k;
                    tcf tcfVar = new tcf(new MapIdentifier(new Long(j2), null, new Long(j), null, 8, null));
                    this.i = true;
                    if (sm3Var.send(tcfVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((b) bl20Var).x;
                    ilp ilpVar = new ilp(new MapIdentifier(new Long(j2), null, new Long(j), null, 8, null));
                    this.i = true;
                    if (sm3Var2.send(ilpVar, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    y.g("RecordingDetailViewModel", "handleFreshRecordingReview: emit event " + j2);
                    m4w m4wVar = ((dfs) bl20Var).z;
                    eds edsVar = new eds(this.k, this.j, mjt.USER_ACTIVITY_REVIEW);
                    this.i = true;
                    if (m4wVar.emit(edsVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    sm3 sm3Var3 = ((uw00) bl20Var).t;
                    hw00 hw00Var = new hw00(j2, j);
                    this.i = true;
                    if (sm3Var3.send(hw00Var, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdf(long j, dfs dfsVar, long j2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = j;
        this.l = dfsVar;
        this.k = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gdf(bl20 bl20Var, Continuation continuation, long j, long j2, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = bl20Var;
        this.j = j;
        this.k = j2;
    }
}
