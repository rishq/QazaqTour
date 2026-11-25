package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u4m extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4m(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Boolean bool = (Boolean) obj;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                int iIntValue = ((Number) obj2).intValue();
                u4m u4mVar = new u4m(i, (Continuation) obj3, (byte) 0);
                u4mVar.i = zBooleanValue;
                u4mVar.j = iIntValue;
                return u4mVar.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                int iIntValue2 = ((Number) obj2).intValue();
                u4m u4mVar2 = new u4m(i, (Continuation) obj3, (byte) 1);
                u4mVar2.i = zBooleanValue2;
                u4mVar2.j = iIntValue2;
                return u4mVar2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                int iIntValue3 = ((Number) obj2).intValue();
                u4m u4mVar3 = new u4m(i, (Continuation) obj3, (byte) 2);
                u4mVar3.i = zBooleanValue3;
                u4mVar3.j = iIntValue3;
                return u4mVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                boolean z = this.i;
                int i = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new r4m(z, i);
            case 1:
                boolean z2 = this.i;
                int i2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z2 && i2 < 10);
            default:
                boolean z3 = this.i;
                int i3 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(Boolean.valueOf(z3), new Integer(i3));
        }
    }
}
