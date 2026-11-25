package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ylw extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ cmw i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ylw(cmw cmwVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = cmwVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new ylw(this.i, this.j, continuation, (byte) 0);
            default:
                return new ylw(this.i, this.j, continuation, (byte) 1);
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
        return ((ylw) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.j;
        cmw cmwVar = this.i;
        byte b2 = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lc8 lc8Var = cmwVar.a;
                khg.x0(lc8Var.a, false, true, new yb8((Object) lc8Var, (Object) new hc8(j, System.currentTimeMillis()), (byte) 6));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z = ((Number) khg.x0(cmwVar.a.a, false, true, new jc8(j, b2))).intValue() > 0;
                Boolean boolValueOf = Boolean.valueOf(z);
                if (z) {
                    cmwVar.j.b(gsv.B(new jlw(j)));
                }
                return boolValueOf;
        }
    }
}
