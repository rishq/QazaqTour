package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f800 extends lwx implements a4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ int i;
    public /* synthetic */ boolean j;

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        f800 f800Var = new f800(4, (Continuation) obj4);
        f800Var.h = zBooleanValue;
        f800Var.i = iIntValue;
        f800Var.j = zBooleanValue2;
        return f800Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.h;
        int i = this.i;
        boolean z2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Integer num = new Integer(i);
        if (!z || z2) {
            return null;
        }
        return num;
    }
}
