package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ydp extends lwx implements a4e {
    public /* synthetic */ Pair h;
    public /* synthetic */ int i;
    public /* synthetic */ obe j;

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        ydp ydpVar = new ydp(4, (Continuation) obj4);
        ydpVar.h = (Pair) obj;
        ydpVar.i = iIntValue;
        ydpVar.j = (obe) obj3;
        return ydpVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair = this.h;
        int i = this.i;
        obe obeVar = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new pce(obeVar, (tfg) pair.b, i, ((Number) pair.c).intValue(), false, 48);
    }
}
