package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nq8 implements ozu {
    public final Function1 a;
    public final mq8 b = new mq8(this);
    public final kil c = new kil();
    public final uhl d;
    public final uhl e;
    public final uhl f;

    public nq8(Function1 function1) {
        this.a = function1;
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.d = b.d(bool, vlfVar);
        this.e = b.d(bool, vlfVar);
        this.f = b.d(bool, vlfVar);
    }

    @Override // defpackage.ozu
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        Object objA0 = al6.a0(new ed1(this, filVar, function2, null, (byte) 5), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return ((Boolean) ((nqw) this.d).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return ((Number) this.a.invoke(Float.valueOf(f))).floatValue();
    }
}
