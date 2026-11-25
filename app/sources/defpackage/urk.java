package defpackage;

import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class urk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ry7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ urk(ry7 ry7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = ry7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ry7 ry7Var = this.i;
        switch (b) {
            case 0:
                return new urk(ry7Var, continuation, (byte) 0);
            case 1:
                return new urk(ry7Var, continuation, (byte) 1);
            default:
                return new urk(ry7Var, continuation, (byte) 2);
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
        return ((urk) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ry7 ry7Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) ry7Var.f;
                authBottomSheetFragment.T().G6(vg2.a);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                AuthBottomSheetFragment authBottomSheetFragment2 = (AuthBottomSheetFragment) ry7Var.f;
                authBottomSheetFragment2.T().G6(wg2.a);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((AuthBottomSheetFragment) ry7Var.f).T().F6(true);
                break;
        }
        return Unit.a;
    }
}
