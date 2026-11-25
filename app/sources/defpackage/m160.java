package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m160 extends wx30 implements ListIterator {
    public final int c;
    public int d;
    public final o160 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m160(o160 o160Var, int i) {
        super((byte) 2);
        int size = o160Var.size();
        oz50.c(i, size);
        this.c = size;
        this.d = i;
        this.e = o160Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object b(int i) {
        return this.e.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.d < this.c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.d > 0;
    }

    @Override // defpackage.wx30, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        int i = this.d;
        this.d = i + 1;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.d;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ea20.f();
            return null;
        }
        int i = this.d - 1;
        this.d = i;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.d - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
