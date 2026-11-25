package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pyf extends lwx implements a4e {
    public /* synthetic */ kyf h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        pyf pyfVar = new pyf(4, (Continuation) obj4);
        pyfVar.h = (kyf) obj;
        pyfVar.i = zBooleanValue;
        pyfVar.j = zBooleanValue2;
        return pyfVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        kyf kyfVar = this.h;
        boolean z = this.i;
        boolean z2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return (!z2 || z) ? iyf.a : kyfVar;
    }
}
