package defpackage;

import kotlin.Unit;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z49 extends m59 implements mfh {
    public final a59 l;

    public z49(a59 a59Var) {
        this.l = a59Var;
    }

    @Override // defpackage.i59
    public final w59 K() {
        return this.l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IllegalCallableAccessException {
        this.l.set(obj, obj2);
        return Unit.a;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.l;
    }
}
