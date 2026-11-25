package defpackage;

import kotlin.Unit;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b59 extends m59 implements y3e {
    public final c59 l;

    public b59(c59 c59Var) {
        this.l = c59Var;
    }

    @Override // defpackage.i59
    public final w59 K() {
        return this.l;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) throws IllegalCallableAccessException {
        ((b59) this.l.s.getValue()).call(obj, obj2, obj3);
        return Unit.a;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.l;
    }
}
