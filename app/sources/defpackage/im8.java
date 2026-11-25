package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class im8 implements qr9 {
    public final Function1 a;
    public final b21 b = new b21(this, 1);
    public final kil c = new kil();

    public im8(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.qr9
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        Object objA0 = al6.a0(new ed1(this, filVar, function2, null, (byte) 3), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }
}
