package defpackage;

import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ycd j;
    public final /* synthetic */ AllTrailsSettingsFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v00(ycd ycdVar, Continuation continuation, AllTrailsSettingsFragment allTrailsSettingsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = allTrailsSettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.k;
        ycd ycdVar = this.j;
        switch (b) {
            case 0:
                return new v00(ycdVar, continuation, allTrailsSettingsFragment, (byte) 0);
            case 1:
                return new v00(ycdVar, continuation, allTrailsSettingsFragment, (byte) 1);
            case 2:
                return new v00(ycdVar, continuation, allTrailsSettingsFragment, (byte) 2);
            case 3:
                return new v00(ycdVar, continuation, allTrailsSettingsFragment, (byte) 3);
            default:
                return new v00(ycdVar, continuation, allTrailsSettingsFragment, (byte) 4);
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
        }
        return ((v00) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.k;
        ycd ycdVar = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    u00 u00Var = new u00((byte) 0, allTrailsSettingsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, u00Var, this) == vo6Var) {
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
                    u00 u00Var2 = new u00(b2, allTrailsSettingsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, u00Var2, this) == vo6Var2) {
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
                    u00 u00Var3 = new u00((byte) 3, allTrailsSettingsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, u00Var3, this) == vo6Var3) {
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
                    u00 u00Var4 = new u00((byte) 4, allTrailsSettingsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, u00Var4, this) == vo6Var4) {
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
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    u00 u00Var5 = new u00((byte) 5, allTrailsSettingsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, u00Var5, this) == vo6Var5) {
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
        }
    }
}
