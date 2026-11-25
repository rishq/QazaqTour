package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m01 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ tfg i;
    public /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m01(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        tfg tfgVar = (tfg) obj;
        Boolean bool = (Boolean) obj2;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                m01 m01Var = new m01(i, (Continuation) obj3, (byte) 0);
                m01Var.i = tfgVar;
                m01Var.j = zBooleanValue;
                return m01Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                m01 m01Var2 = new m01(i, (Continuation) obj3, (byte) 1);
                m01Var2.i = tfgVar;
                m01Var2.j = zBooleanValue2;
                return m01Var2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                m01 m01Var3 = new m01(i, (Continuation) obj3, (byte) 2);
                m01Var3.i = tfgVar;
                m01Var3.j = zBooleanValue3;
                return m01Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                tfg tfgVar = this.i;
                boolean z = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new p01(tfgVar, z);
            case 1:
                tfg tfgVar2 = this.i;
                boolean z2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return z2 ? tfgVar2 : isg.H(new nuq[0]);
            default:
                tfg tfgVar3 = this.i;
                boolean z3 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return z3 ? isg.H(new nhi[0]) : tfgVar3;
        }
    }
}
