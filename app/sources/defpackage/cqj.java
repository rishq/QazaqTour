package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cqj extends o4 {
    public final bqj b;

    public cqj(bqj bqjVar) {
        this.b = bqjVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        ((Map.Entry) obj).getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        return this.b.g(collection);
    }

    @Override // defpackage.y4
    public final int d() {
        return this.b.j;
    }

    @Override // defpackage.o4
    public final boolean f(Map.Entry entry) {
        Object key = entry.getKey();
        bqj bqjVar = this.b;
        int i = bqjVar.i(key);
        if (i < 0) {
            return false;
        }
        Object[] objArr = bqjVar.c;
        objArr.getClass();
        return Intrinsics.f(objArr[i], entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new xpj(this.b, false);
    }

    @Override // defpackage.o4
    public final boolean k(Map.Entry entry) {
        bqj bqjVar = this.b;
        bqjVar.c();
        int i = bqjVar.i(entry.getKey());
        if (i < 0) {
            return false;
        }
        Object[] objArr = bqjVar.c;
        objArr.getClass();
        if (!Intrinsics.f(objArr[i], entry.getValue())) {
            return false;
        }
        bqjVar.m(i);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.b.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.b.c();
        return super.retainAll(collection);
    }
}
