package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zv10 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jx10 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zv10(byte b, jx10 jx10Var, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.i = jx10Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        jx10 jx10Var = this.i;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                return new zv10((byte) 0, jx10Var, continuation).invokeSuspend(Unit.a);
            default:
                return new zv10((byte) 1, jx10Var, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        jx10 jx10Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var = jx10Var.H;
                jx10Var.d.getClass();
                cl20Var.b(jv10.f);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jx10Var.x.c(np1.ProfileHeaderFetch);
                break;
        }
        return Unit.a;
    }
}
