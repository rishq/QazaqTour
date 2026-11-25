package defpackage;

import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ido extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ OutdoorLensActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ido(OutdoorLensActivity outdoorLensActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = outdoorLensActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        OutdoorLensActivity outdoorLensActivity = this.j;
        switch (b) {
            case 0:
                return new ido(outdoorLensActivity, continuation, (byte) 0);
            case 1:
                return new ido(outdoorLensActivity, continuation, (byte) 1);
            case 2:
                return new ido(outdoorLensActivity, continuation, (byte) 2);
            case 3:
                return new ido(outdoorLensActivity, continuation, (byte) 3);
            case 4:
                return new ido(outdoorLensActivity, continuation, (byte) 4);
            default:
                return new ido(outdoorLensActivity, continuation, (byte) 5);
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
        return ((ido) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        byte b3 = 2;
        OutdoorLensActivity outdoorLensActivity = this.j;
        byte b4 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = OutdoorLensActivity.t;
                    e1s e1sVar = ((ky1) outdoorLensActivity.m.getValue()).N;
                    hdo hdoVar = new hdo(outdoorLensActivity, b2);
                    this.i = true;
                    if (e1sVar.b.collect(hdoVar, this) == vo6Var) {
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
                    m7i lifecycle = outdoorLensActivity.getLifecycle();
                    lifecycle.getClass();
                    k7i k7iVar = k7i.STARTED;
                    ido idoVar = new ido(outdoorLensActivity, continuation, b2);
                    this.i = true;
                    if (e78.P(lifecycle, k7iVar, idoVar, this) == vo6Var2) {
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
                    int i2 = OutdoorLensActivity.t;
                    g1s g1sVar = ((emn) outdoorLensActivity.o.getValue()).D;
                    hdo hdoVar2 = new hdo(outdoorLensActivity, b4);
                    this.i = true;
                    if (g1sVar.b.collect(hdoVar2, this) == vo6Var3) {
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
                    m7i lifecycle2 = outdoorLensActivity.getLifecycle();
                    lifecycle2.getClass();
                    k7i k7iVar2 = k7i.STARTED;
                    ido idoVar2 = new ido(outdoorLensActivity, continuation, b3);
                    this.i = true;
                    if (e78.P(lifecycle2, k7iVar2, idoVar2, this) == vo6Var4) {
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
                    int i3 = OutdoorLensActivity.t;
                    e1s e1sVar2 = outdoorLensActivity.s().g;
                    hdo hdoVar3 = new hdo(outdoorLensActivity, b3);
                    this.i = true;
                    if (e1sVar2.b.collect(hdoVar3, this) == vo6Var5) {
                        return vo6Var5;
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
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    m7i lifecycle3 = outdoorLensActivity.getLifecycle();
                    lifecycle3.getClass();
                    k7i k7iVar3 = k7i.STARTED;
                    ido idoVar3 = new ido(outdoorLensActivity, continuation, (byte) 4);
                    this.i = true;
                    if (e78.P(lifecycle3, k7iVar3, idoVar3, this) == vo6Var6) {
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
