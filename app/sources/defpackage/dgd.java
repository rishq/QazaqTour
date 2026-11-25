package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dgd implements ycd {
    public final /* synthetic */ ycd b;
    public final /* synthetic */ bvt c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;

    public dgd(ycd ycdVar, bvt bvtVar, boolean z, Function1 function1) {
        this.b = ycdVar;
        this.c = bvtVar;
        this.d = z;
        this.e = function1;
    }

    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        Object objCollect = this.b.collect(new cgd(addVar, this.c, this.d, this.e), continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }
}
