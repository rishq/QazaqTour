package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mmh extends fmh implements agh {
    public final nmh e;

    public mmh(nmh nmhVar) {
        this.e = nmhVar;
    }

    @Override // defpackage.emh
    public final omh H() {
        return this.e;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.e.get(obj);
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.e;
    }
}
