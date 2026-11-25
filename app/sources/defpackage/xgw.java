package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xgw extends cgg {
    public final transient Object e;

    public xgw(Object obj) {
        obj.getClass();
        this.e = obj;
    }

    @Override // defpackage.jfg, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.e.equals(obj);
    }

    @Override // defpackage.cgg, defpackage.jfg
    public final sfg d() {
        return sfg.z(this.e);
    }

    @Override // defpackage.jfg
    public final int f(int i, Object[] objArr) {
        objArr[i] = this.e;
        return i + 1;
    }

    @Override // defpackage.cgg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e.hashCode();
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q */
    public final oc10 iterator() {
        return new m4h(this.e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.e.toString() + ']';
    }

    @Override // defpackage.cgg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
