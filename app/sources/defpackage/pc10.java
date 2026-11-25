package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pc10 extends AbstractList implements b2i, RandomAccess {
    public final x1i b;

    public pc10(x1i x1iVar) {
        this.b = x1iVar;
    }

    @Override // defpackage.b2i
    public final List e() {
        return Collections.unmodifiableList(this.b.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.b.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ybw ybwVar = new ybw((byte) 1);
        ybwVar.c = this.b.iterator();
        return ybwVar;
    }

    @Override // defpackage.b2i
    public final void l0(xr3 xr3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        zbw zbwVar = new zbw((byte) 1);
        zbwVar.c = this.b.listIterator(i);
        return zbwVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.c.size();
    }

    @Override // defpackage.b2i
    public final Object w(int i) {
        return this.b.c.get(i);
    }

    @Override // defpackage.b2i
    public final b2i j() {
        return this;
    }
}
