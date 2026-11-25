package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jy1 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ cw8 i;
    public /* synthetic */ bw8 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy1(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        cw8 cw8Var = (cw8) obj;
        bw8 bw8Var = (bw8) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                jy1 jy1Var = new jy1(i, continuation, (byte) 0);
                jy1Var.i = cw8Var;
                jy1Var.j = bw8Var;
                return jy1Var.invokeSuspend(Unit.a);
            default:
                jy1 jy1Var2 = new jy1(i, continuation, (byte) 1);
                jy1Var2.i = cw8Var;
                jy1Var2.j = bw8Var;
                return jy1Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                cw8 cw8Var = this.i;
                bw8 bw8Var = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(cw8Var, bw8Var);
            default:
                cw8 cw8Var2 = this.i;
                bw8 bw8Var2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (cw8Var2 == null) {
                    return null;
                }
                return new Pair(cw8Var2, bw8Var2);
        }
    }
}
