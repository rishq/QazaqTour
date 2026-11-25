package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9s extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ RecordingDetailActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i9s(RecordingDetailActivity recordingDetailActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = recordingDetailActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        RecordingDetailActivity recordingDetailActivity = this.j;
        switch (b) {
            case 0:
                return new i9s(recordingDetailActivity, continuation, (byte) 0);
            case 1:
                return new i9s(recordingDetailActivity, continuation, (byte) 1);
            case 2:
                return new i9s(recordingDetailActivity, continuation, (byte) 2);
            default:
                return new i9s(recordingDetailActivity, continuation, (byte) 3);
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
        return ((i9s) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        RecordingDetailActivity recordingDetailActivity = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = RecordingDetailActivity.B1;
                    dfs dfsVarO = recordingDetailActivity.O();
                    nhn nhnVarK = recordingDetailActivity.K();
                    this.i = true;
                    if (dfsVarO.O6(nhnVarK, this) == vo6Var) {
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
                    int i2 = RecordingDetailActivity.B1;
                    e1s e1sVar = recordingDetailActivity.O().A;
                    m7i lifecycle = recordingDetailActivity.getLifecycle();
                    k7i k7iVar = k7i.STARTED;
                    e1sVar.getClass();
                    lifecycle.getClass();
                    k7iVar.getClass();
                    nw3 nw3VarP = a930.p(new s36(lifecycle, k7iVar, e1sVar, null));
                    vkm vkmVar = new vkm(recordingDetailActivity, (byte) 14);
                    this.i = true;
                    if (nw3VarP.collect(vkmVar, this) == vo6Var2) {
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
                    this.i = true;
                    int i3 = RecordingDetailActivity.B1;
                    if (recordingDetailActivity.S(null, this) == vo6Var3) {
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
                    int i4 = RecordingDetailActivity.B1;
                    nhn nhnVarN = recordingDetailActivity.N();
                    this.i = true;
                    obj = p45.o(nhnVarN, k6l.FIRST, this);
                    if (obj == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                b40 b40Var = (b40) obj;
                int i5 = RecordingDetailActivity.B1;
                dfs dfsVar = (dfs) recordingDetailActivity.H.getValue();
                b40Var.getClass();
                String strM = recordingDetailActivity.M();
                if (strM == null) {
                    dgn dgnVar = new dgn((Context) recordingDetailActivity.X);
                    ggz activity = b40Var.getActivity();
                    strM = dgn.k(dgnVar, activity != null ? activity.getUid() : null);
                }
                ln1.f0(a930.G(dfsVar), null, null, new b85(b40Var, dfsVar, recordingDetailActivity.I(), strM, null, (byte) 4), 3);
                return Unit.a;
        }
    }
}
