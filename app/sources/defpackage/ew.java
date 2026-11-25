package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.advanced.AdvancedSettingsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ew extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ AdvancedSettingsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ew(AdvancedSettingsFragment advancedSettingsFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = advancedSettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        AdvancedSettingsFragment advancedSettingsFragment = this.j;
        switch (b) {
            case 0:
                return new ew(advancedSettingsFragment, continuation, (byte) 0);
            default:
                return new ew(advancedSettingsFragment, continuation, (byte) 1);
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
        return ((ew) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.h;
        AdvancedSettingsFragment advancedSettingsFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                x92 x92Var = advancedSettingsFragment.n;
                if (x92Var == null) {
                    Intrinsics.l("attemptAuthTokenRefreshUseCase");
                    throw null;
                }
                this.i = true;
                Object objC = x92Var.c(this);
                return objC == vo6Var ? vo6Var : objC;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    gw gwVar = new gw(advancedSettingsFragment, continuation, (byte) 0);
                    this.i = true;
                    if (e78.Q(advancedSettingsFragment, k7iVar, gwVar, this) == vo6Var2) {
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
