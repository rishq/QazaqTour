package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cgu extends m2 {
    public final Function2 b;

    public cgu(Function2 function2) {
        this.b = function2;
    }

    @Override // defpackage.m2
    public final Object f(xfu xfuVar, l2 l2Var) {
        Object objInvoke = this.b.invoke(xfuVar, l2Var);
        return objInvoke == vo6.COROUTINE_SUSPENDED ? objInvoke : Unit.a;
    }
}
