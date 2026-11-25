package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jn50 extends AbstractList implements RandomAccess, k150 {
    public final v050 b;

    public jn50(v050 v050Var) {
        this.b = v050Var;
    }

    @Override // defpackage.k150
    public final void f0(re40 re40Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.k150
    public final Object g(int i) {
        return this.b.c.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.b.get(i);
    }

    @Override // defpackage.k150
    public final List h() {
        return Collections.unmodifiableList(this.b.c);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ybw(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new zbw(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.c.size();
    }

    @Override // defpackage.k150
    public final k150 c() {
        return this;
    }
}
