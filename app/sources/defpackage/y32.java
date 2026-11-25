package defpackage;

import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y32 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ Set j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32() {
        super(3, null);
        this.h = (byte) 1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                y32 y32Var = new y32(i, (Continuation) obj3, (byte) 0);
                y32Var.j = (Set) obj;
                y32Var.i = zBooleanValue;
                return y32Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                y32 y32Var2 = new y32(i, (Continuation) obj3, (byte) 1);
                y32Var2.i = zBooleanValue2;
                y32Var2.j = (Set) obj2;
                return y32Var2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                y32 y32Var3 = new y32(i, (Continuation) obj3, (byte) 2);
                y32Var3.j = (Set) obj;
                y32Var3.i = zBooleanValue3;
                return y32Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Set set = this.j;
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(set, Boolean.valueOf(z));
            case 1:
                boolean z2 = this.i;
                Set set2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z2 || !set2.isEmpty());
            default:
                Set set3 = this.j;
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(set3, Boolean.valueOf(z3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
