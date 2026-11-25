package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c21 implements qr9 {
    public final b21 a;
    public final /* synthetic */ d21 b;

    public c21(d21 d21Var) {
        this.b = d21Var;
        this.a = new b21(d21Var, (byte) 0);
    }

    @Override // defpackage.qr9
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        Object objA = this.b.a(filVar, new a21(this, function2, (Continuation) null), continuation);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
