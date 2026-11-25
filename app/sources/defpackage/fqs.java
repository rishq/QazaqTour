package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fqs extends cgg {
    public final transient xfg e;
    public final transient gqs f;

    public fqs(xfg xfgVar, gqs gqsVar) {
        this.e = xfgVar;
        this.f = gqsVar;
    }

    @Override // defpackage.jfg, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.e.get(obj) != null;
    }

    @Override // defpackage.cgg, defpackage.jfg
    public final sfg d() {
        return this.f;
    }

    @Override // defpackage.jfg
    public final int f(int i, Object[] objArr) {
        return this.f.f(i, objArr);
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q */
    public final oc10 iterator() {
        return this.f.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((hqs) this.e).g;
    }

    @Override // defpackage.cgg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
