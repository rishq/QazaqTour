package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kk2 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Throwable i;
    public final /* synthetic */ pk2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk2(pk2 pk2Var, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.j = pk2Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        pk2 pk2Var = this.j;
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                kk2 kk2Var = new kk2(pk2Var, continuation, (byte) 0);
                kk2Var.i = th;
                return kk2Var.invokeSuspend(Unit.a);
            case 1:
                kk2 kk2Var2 = new kk2(pk2Var, continuation, (byte) 1);
                kk2Var2.i = th;
                return kk2Var2.invokeSuspend(Unit.a);
            default:
                kk2 kk2Var3 = new kk2(pk2Var, continuation, (byte) 2);
                kk2Var3.i = th;
                return kk2Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String message;
        byte b = this.h;
        pk2 pk2Var = this.j;
        Throwable th = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i63 i63Var = th instanceof i63 ? (i63) th : null;
                pk2Var.B6(new ze2((i63Var == null || (message = i63Var.getMessage()) == null) ? new bpy(R.string.error_occurred_retry_later) : new apy(message)));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pk2Var.B6(new se2(th));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pk2Var.B6(new ve2(th));
                break;
        }
        return Unit.a;
    }
}
