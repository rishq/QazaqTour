package defpackage;

import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wu10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ UserDetailsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu10(byte b, UserDetailsFragment userDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = userDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        UserDetailsFragment userDetailsFragment = this.j;
        switch (b) {
            case 0:
                return new wu10((byte) 0, userDetailsFragment, continuation);
            case 1:
                return new wu10((byte) 1, userDetailsFragment, continuation);
            default:
                return new wu10((byte) 2, userDetailsFragment, continuation);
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
        }
        return ((wu10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        UserDetailsFragment userDetailsFragment = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    kmu kmuVar = UserDetailsFragment.z;
                    g1s g1sVar = userDetailsFragment.b0().M;
                    rd10 rd10Var = new rd10(userDetailsFragment, b2);
                    this.i = true;
                    if (g1sVar.b.collect(rd10Var, this) == vo6Var) {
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
                    k7i k7iVar = k7i.RESUMED;
                    wu10 wu10Var = new wu10((byte) 0, userDetailsFragment, continuation);
                    this.i = true;
                    if (e78.Q(userDetailsFragment, k7iVar, wu10Var, this) == vo6Var2) {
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
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVarB = userDetailsFragment.X().b(0L);
                    a10 a10Var = new a10(userDetailsFragment, continuation, (byte) 21);
                    this.i = true;
                    if (uq50.r(ycdVarB, a10Var, this) == vo6Var3) {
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
        }
    }
}
