package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j260 extends t160 {
    public final transient l260 e;
    public final transient k260 f;

    public j260(l260 l260Var, k260 k260Var) {
        this.e = l260Var;
        this.f = k260Var;
    }

    @Override // defpackage.j160, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.e.get(obj) != null;
    }

    @Override // defpackage.j160
    public final int d(int i, Object[] objArr) {
        return this.f.d(i, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f.listIterator(0);
    }

    @Override // defpackage.t160, defpackage.j160
    public final o160 l() {
        return this.f;
    }

    @Override // defpackage.j160
    public final wx30 n() {
        return this.f.listIterator(0);
    }

    @Override // defpackage.j160
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e.g;
    }
}
