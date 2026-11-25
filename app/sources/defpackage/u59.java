package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u59 extends k59 implements Function2 {
    public final v59 l;

    public u59(v59 v59Var) {
        this.l = v59Var;
    }

    @Override // defpackage.i59
    public final w59 K() {
        return this.l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u59) this.l.r.getValue()).call(obj, obj2);
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.l;
    }
}
