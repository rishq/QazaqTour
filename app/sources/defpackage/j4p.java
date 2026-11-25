package defpackage;

import com.alltrails.alltrails.ui.parks.ParkActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j4p extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ParkActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j4p(ParkActivity parkActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = parkActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ParkActivity parkActivity = this.j;
        switch (b) {
            case 0:
                return new j4p(parkActivity, continuation, (byte) 0);
            case 1:
                return new j4p(parkActivity, continuation, (byte) 1);
            case 2:
                return new j4p(parkActivity, continuation, (byte) 2);
            case 3:
                return new j4p(parkActivity, continuation, (byte) 3);
            case 4:
                return new j4p(parkActivity, continuation, (byte) 4);
            default:
                return new j4p(parkActivity, continuation, (byte) 5);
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
        }
        return ((j4p) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        ParkActivity parkActivity = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = ParkActivity.L;
                    eh4 eh4Var = parkActivity.H().y;
                    i4p i4pVar = new i4p(parkActivity, b2);
                    this.i = true;
                    if (eh4Var.collect(i4pVar, this) == vo6Var) {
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
                    k7i k7iVar = k7i.RESUMED;
                    j4p j4pVar = new j4p(parkActivity, continuation, b2);
                    this.i = true;
                    if (e78.Q(parkActivity, k7iVar, j4pVar, this) == vo6Var2) {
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
                    lce lceVar = parkActivity.x;
                    if (lceVar == null) {
                        Intrinsics.l("galleryEventBridge");
                        throw null;
                    }
                    m4w m4wVar = lceVar.b;
                    i4p i4pVar2 = new i4p(parkActivity, b3);
                    this.i = true;
                    if (m4w.m(m4wVar, i4pVar2, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.RESUMED;
                    j4p j4pVar2 = new j4p(parkActivity, continuation, (byte) 2);
                    this.i = true;
                    if (e78.Q(parkActivity, k7iVar2, j4pVar2, this) == vo6Var4) {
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
                    oap oapVar = parkActivity.y;
                    if (oapVar == null) {
                        Intrinsics.l("parkDownloadEventBridge");
                        throw null;
                    }
                    eh4 eh4Var2 = oapVar.b;
                    k4p k4pVar = new k4p(parkActivity);
                    this.i = true;
                    if (eh4Var2.collect(k4pVar, this) == vo6Var5) {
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
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    k7i k7iVar3 = k7i.RESUMED;
                    j4p j4pVar3 = new j4p(parkActivity, continuation, (byte) 4);
                    this.i = true;
                    if (e78.Q(parkActivity, k7iVar3, j4pVar3, this) == vo6Var6) {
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
        }
    }
}
