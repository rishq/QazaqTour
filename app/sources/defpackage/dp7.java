package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dp7 extends lwx implements d4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ List i;
    public /* synthetic */ tfg j;
    public /* synthetic */ tfg k;
    public /* synthetic */ int l;

    public dp7(Continuation continuation) {
        super(6, continuation);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.h;
        List list = this.i;
        tfg tfgVar = this.j;
        tfg tfgVar2 = this.k;
        int i = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ep7 ep7Var = new ep7(list, tfgVar, i, tfgVar2);
        if (z) {
            return ep7Var;
        }
        return null;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj5).intValue();
        dp7 dp7Var = new dp7((Continuation) obj6);
        dp7Var.h = zBooleanValue;
        dp7Var.i = (List) obj2;
        dp7Var.j = (tfg) obj3;
        dp7Var.k = (tfg) obj4;
        dp7Var.l = iIntValue;
        return dp7Var.invokeSuspend(Unit.a);
    }
}
