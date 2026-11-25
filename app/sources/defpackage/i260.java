package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i260 extends t160 {
    public final transient l260 e;
    public final transient Object[] f;
    public final transient int g;

    public i260(l260 l260Var, Object[] objArr, int i) {
        this.e = l260Var;
        this.f = objArr;
        this.g = i;
    }

    @Override // defpackage.j160, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.e.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.j160
    public final int d(int i, Object[] objArr) {
        return l().d(i, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return l().listIterator(0);
    }

    @Override // defpackage.j160
    public final wx30 n() {
        return l().listIterator(0);
    }

    @Override // defpackage.j160
    public final boolean p() {
        return true;
    }

    @Override // defpackage.t160
    public final o160 s() {
        return new h260(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.g;
    }
}
