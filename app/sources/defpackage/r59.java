package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r59 extends k59 implements agh {
    public final s59 l;

    public r59(s59 s59Var) {
        this.l = s59Var;
    }

    @Override // defpackage.i59
    public final w59 K() {
        return this.l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.l.get(obj);
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.l;
    }
}
