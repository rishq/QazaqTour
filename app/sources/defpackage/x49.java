package defpackage;

import kotlin.Unit;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x49 extends m59 implements kfh {
    public final y49 l;

    public x49(y49 y49Var) {
        this.l = y49Var;
    }

    @Override // defpackage.i59
    public final w59 K() {
        return this.l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalCallableAccessException {
        ((x49) this.l.t.getValue()).call(obj);
        return Unit.a;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.l;
    }
}
