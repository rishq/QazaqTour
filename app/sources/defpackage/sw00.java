package defpackage;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sw00 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uw00 j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw00(uw00 uw00Var, String str, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = uw00Var;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        String str = this.k;
        uw00 uw00Var = this.j;
        switch (b) {
            case 0:
                return new sw00(uw00Var, str, continuation, (byte) 0);
            default:
                return new sw00(uw00Var, str, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((sw00) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        String str = this.k;
        uw00 uw00Var = this.j;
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
                by00 by00Var = uw00Var.d;
                this.i = true;
                ((duy) by00Var.e).getClass();
                Object objD = by00Var.d(SystemClock.elapsedRealtime(), this, str);
                return objD == vo6Var ? vo6Var : objD;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                by00 by00Var2 = uw00Var.d;
                this.i = true;
                ((duy) by00Var2.e).getClass();
                Object objD2 = by00Var2.d(SystemClock.elapsedRealtime(), this, str);
                return objD2 == vo6Var2 ? vo6Var2 : objD2;
        }
    }
}
