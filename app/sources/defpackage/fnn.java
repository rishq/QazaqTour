package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fnn extends lwx implements a4e {
    public /* synthetic */ int h;
    public /* synthetic */ int i;
    public /* synthetic */ int j;

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        fnn fnnVar = new fnn(4, (Continuation) obj4);
        fnnVar.h = iIntValue;
        fnnVar.i = iIntValue2;
        fnnVar.j = iIntValue3;
        return fnnVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        int i2 = this.i;
        int i3 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return Boolean.valueOf(i > 0 && i2 == 0 && i3 == 0);
    }
}
