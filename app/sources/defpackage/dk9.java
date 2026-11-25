package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dk9 implements ycd {
    public final ycd b;
    public final Function1 c;
    public final Function2 d;

    public dk9(ycd ycdVar, Function1 function1, Function2 function2) {
        this.b = ycdVar;
        this.c = function1;
        this.d = function2;
    }

    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        els elsVar = new els();
        elsVar.b = o41.c;
        Object objCollect = this.b.collect(new dd1(this, elsVar, addVar, (byte) 1), continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }
}
