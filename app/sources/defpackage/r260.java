package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r260 extends t160 {
    public final transient Object e;

    public r260(Object obj) {
        obj.getClass();
        this.e = obj;
    }

    @Override // defpackage.j160, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.e.equals(obj);
    }

    @Override // defpackage.j160
    public final int d(int i, Object[] objArr) {
        objArr[i] = this.e;
        return i + 1;
    }

    @Override // defpackage.t160, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new w160(this.e);
    }

    @Override // defpackage.t160, defpackage.j160
    public final o160 l() {
        return o160.v(this.e);
    }

    @Override // defpackage.j160
    public final wx30 n() {
        return new w160(this.e);
    }

    @Override // defpackage.j160
    public final boolean p() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return d6e.B("[", this.e.toString(), "]");
    }
}
