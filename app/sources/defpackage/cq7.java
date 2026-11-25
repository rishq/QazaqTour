package defpackage;

import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.snackbar.SnackbarView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cq7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cq7(Object obj, int i, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        int i = this.j;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new cq7((yq7) obj2, i, continuation, (byte) 0);
            case 1:
                return new cq7((dg8) obj2, i, continuation, (byte) 1);
            case 2:
                return new cq7((ym9) obj2, i, continuation, (byte) 2);
            case 3:
                return new cq7((q3c) obj2, i, continuation, (byte) 3);
            case 4:
                return new cq7((j0i) obj2, i, continuation, (byte) 4);
            case 5:
                return new cq7((RecordingDetailActivity) obj2, i, continuation, (byte) 5);
            case 6:
                return new cq7((SingleCommunityFeedPostFragment) obj2, i, continuation, (byte) 6);
            case 7:
                return new cq7((qbx) obj2, i, continuation, (byte) 7);
            default:
                return new cq7((ywh) obj2, i, continuation, (byte) 8);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return ((cq7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 4;
        int i = this.j;
        Object obj2 = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                yq7 yq7Var = (yq7) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    br7 br7Var = (br7) yq7Var.W.b.getValue();
                    at7 at7Var = yq7Var.N;
                    pau pauVarI = yq7Var.d.i();
                    this.i = true;
                    if (at7Var.n(pauVarI, i, br7Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                yq7.l7(yq7Var, yq7Var.Y6(), eg0.RemovePoint, null, false, 12);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    uqh uqhVar = ((dg8) obj2).d;
                    Integer num = new Integer(i);
                    this.i = true;
                    if (ln1.f0(uqhVar.e, null, null, new zz0(uqhVar, num, continuation, b2), 3) == vo6Var2) {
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
                    uqh uqhVar2 = ((ym9) obj2).d;
                    Integer num2 = new Integer(i);
                    this.i = true;
                    if (ln1.f0(uqhVar2.e, null, null, new zz0(uqhVar2, num2, continuation, b2), 3) == vo6Var3) {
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
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    e6x e6xVar = ((q3c) obj2).u2;
                    Integer num3 = new Integer(i);
                    this.i = true;
                    e6xVar.getClass();
                    e6xVar.m(null, num3);
                    if (Unit.a == vo6Var4) {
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    d0i d0iVar = ((j0i) obj2).q;
                    this.i = true;
                    if (d0iVar.f(i, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    Integer num4 = new Integer(i);
                    this.i = true;
                    int i2 = RecordingDetailActivity.B1;
                    if (((RecordingDetailActivity) obj2).S(num4, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) obj2;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    usu usuVar = SingleCommunityFeedPostFragment.D;
                    singleCommunityFeedPostFragment.c0().s.setText(i);
                    SnackbarView snackbarView = singleCommunityFeedPostFragment.c0().s;
                    snackbarView.getClass();
                    long j = SingleCommunityFeedPostFragment.F;
                    this.i = true;
                    if (cpw.a(snackbarView, j, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    h0p h0pVar = ((qbx) obj2).a;
                    this.i = true;
                    if (h0p.t(h0pVar, i, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    if (ywh.i((ywh) obj2, i, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
