package defpackage;

import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gp10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp10(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new gp10((kp10) obj2, continuation, (byte) 0);
            case 1:
                return new gp10((UserDetailsFragment) obj2, continuation, (byte) 1);
            default:
                return new gp10((ky10) obj2, continuation, (byte) 2);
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
        return ((gp10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                acc accVar = ((kp10) obj2).p;
                accVar.a.setValue(accVar, acc.b[0], Boolean.FALSE);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) obj2;
                kmu kmuVar = UserDetailsFragment.z;
                userDetailsFragment.V().u.c.setContent(new gh5(true, -615269995, new eu10(userDetailsFragment, (byte) 6)));
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((ky10) obj2).b;
        }
    }
}
