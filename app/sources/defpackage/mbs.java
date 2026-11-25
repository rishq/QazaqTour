package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mbs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ RecordingDetailFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mbs(RecordingDetailFragment recordingDetailFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = recordingDetailFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        RecordingDetailFragment recordingDetailFragment = this.j;
        switch (b) {
            case 0:
                return new mbs(recordingDetailFragment, continuation, (byte) 0);
            case 1:
                return new mbs(recordingDetailFragment, continuation, (byte) 1);
            case 2:
                return new mbs(recordingDetailFragment, continuation, (byte) 2);
            case 3:
                return new mbs(recordingDetailFragment, continuation, (byte) 3);
            case 4:
                return new mbs(recordingDetailFragment, continuation, (byte) 4);
            case 5:
                return new mbs(recordingDetailFragment, continuation, (byte) 5);
            case 6:
                return new mbs(recordingDetailFragment, continuation, (byte) 6);
            case 7:
                return new mbs(recordingDetailFragment, continuation, (byte) 7);
            case 8:
                return new mbs(recordingDetailFragment, continuation, (byte) 8);
            default:
                return new mbs(recordingDetailFragment, continuation, (byte) 9);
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
            case 8:
                break;
        }
        return ((mbs) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        RecordingDetailFragment recordingDetailFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cv5 cv5Var = RecordingDetailFragment.P;
                    e1s e1sVar = recordingDetailFragment.d0().c.e;
                    lbs lbsVar = new lbs(recordingDetailFragment, (byte) 0);
                    this.i = true;
                    if (e1sVar.b.collect(lbsVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cv5 cv5Var2 = RecordingDetailFragment.P;
                    g1s g1sVar = recordingDetailFragment.d0().t;
                    lbs lbsVar2 = new lbs(recordingDetailFragment, (byte) 1);
                    this.i = true;
                    if (g1sVar.b.collect(lbsVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 2:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    cv5 cv5Var3 = RecordingDetailFragment.P;
                    g1s g1sVar2 = recordingDetailFragment.d0().v;
                    p2d p2dVar = recordingDetailFragment.d0().z;
                    nbs nbsVar = nbs.b;
                    lbs lbsVar3 = new lbs(recordingDetailFragment, (byte) 2);
                    this.i = true;
                    Object objH = ln1.H(lbsVar3, new ted(nbsVar, (Continuation) null, (byte) 4), this, va6.e, new ycd[]{g1sVar2, p2dVar});
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH == obj2) {
                        return obj2;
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    cv5 cv5Var4 = RecordingDetailFragment.P;
                    e1s e1sVar2 = recordingDetailFragment.e0().A;
                    lbs lbsVar4 = new lbs(recordingDetailFragment, (byte) 3);
                    this.i = true;
                    if (e1sVar2.b.collect(lbsVar4, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 4:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    cv5 cv5Var5 = RecordingDetailFragment.P;
                    e1s e1sVar3 = recordingDetailFragment.f0().d.e;
                    lbs lbsVar5 = new lbs(recordingDetailFragment, (byte) 4);
                    this.i = true;
                    if (e1sVar3.b.collect(lbsVar5, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ozq ozqVar = recordingDetailFragment.f;
                    if (ozqVar == null) {
                        Intrinsics.l("preferenceDelegate");
                        throw null;
                    }
                    ged gedVarQ = eo1.q(ozqVar.b(i4z.d, Boolean.TRUE), 1);
                    lbs lbsVar6 = new lbs(recordingDetailFragment, (byte) 5);
                    this.i = true;
                    if (gedVarQ.collect(lbsVar6, this) == vo6Var5) {
                        return vo6Var5;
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
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    cv5 cv5Var6 = RecordingDetailFragment.P;
                    oed oedVar = new oed(recordingDetailFragment.e0().B, new gs(2, null, (byte) 7), (byte) 0);
                    rbs rbsVar = new rbs(recordingDetailFragment);
                    this.i = true;
                    if (oedVar.collect(rbsVar, this) == vo6Var6) {
                        return vo6Var6;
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
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.STARTED;
                    mbs mbsVar = new mbs(recordingDetailFragment, continuation, (byte) 6);
                    this.i = true;
                    if (e78.Q(recordingDetailFragment, k7iVar, mbsVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    cv5 cv5Var7 = RecordingDetailFragment.P;
                    dfs dfsVarE0 = recordingDetailFragment.e0();
                    this.i = true;
                    o84 o84Var = dfsVarE0.u;
                    Object objR = uq50.r(j740.v(new nfd(o84Var.q(), new olm((e6x) o84Var.n, (byte) 4), zds.b)), new riq((Object) o84Var, continuation, (byte) 15), this);
                    if (objR != vo6.COROUTINE_SUSPENDED) {
                        objR = Unit.a;
                    }
                    if (objR == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.STARTED;
                    mbs mbsVar2 = new mbs(recordingDetailFragment, continuation, (byte) 8);
                    this.i = true;
                    if (e78.Q(recordingDetailFragment, k7iVar2, mbsVar2, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
