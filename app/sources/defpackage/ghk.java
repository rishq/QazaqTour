package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ghk extends lwx implements y3e {
    public /* synthetic */ double h;
    public /* synthetic */ lcw i;

    public ghk() {
        super(3, null);
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        double dDoubleValue = ((Number) obj).doubleValue();
        ghk ghkVar = new ghk(3, (Continuation) obj3);
        ghkVar.h = dDoubleValue;
        ghkVar.i = (lcw) obj2;
        return ghkVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        lcw lcwVar = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new qvj(lcwVar, d);
    }
}
