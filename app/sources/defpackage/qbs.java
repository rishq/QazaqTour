package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qbs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ RecordingDetailFragment j;
    public final /* synthetic */ jt k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qbs(RecordingDetailFragment recordingDetailFragment, jt jtVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = recordingDetailFragment;
        this.k = jtVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        jt jtVar = this.k;
        RecordingDetailFragment recordingDetailFragment = this.j;
        switch (b) {
            case 0:
                return new qbs(recordingDetailFragment, jtVar, continuation, (byte) 0);
            default:
                return new qbs(recordingDetailFragment, jtVar, continuation, (byte) 1);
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
        return ((qbs) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        jt jtVar = this.k;
        RecordingDetailFragment recordingDetailFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cv5 cv5Var = RecordingDetailFragment.P;
                    g1s g1sVar = recordingDetailFragment.e0().y;
                    zjp zjpVar = new zjp(recordingDetailFragment, jtVar, (byte) 7);
                    this.i = true;
                    if (g1sVar.b.collect(zjpVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.STARTED;
                    qbs qbsVar = new qbs(recordingDetailFragment, jtVar, continuation, (byte) 0);
                    this.i = true;
                    if (e78.Q(recordingDetailFragment, k7iVar, qbsVar, this) == vo6Var2) {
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
