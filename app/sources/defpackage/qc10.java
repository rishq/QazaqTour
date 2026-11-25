package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qc10 extends AbstractList implements RandomAccess, c2i {
    public final y1i b;

    public qc10(y1i y1iVar) {
        this.b = y1iVar;
    }

    @Override // defpackage.c2i
    public final as3 Y(int i) {
        return this.b.Y(i);
    }

    @Override // defpackage.c2i
    public final void b0(pqi pqiVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.c2i
    public final List e() {
        return Collections.unmodifiableList(this.b.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.b.get(i);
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
        return this.b.size();
    }

    @Override // defpackage.c2i
    public final qc10 j() {
        return this;
    }
}
