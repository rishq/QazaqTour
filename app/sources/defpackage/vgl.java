package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vgl implements ListIterator, efh {
    public final List b;
    public int c;

    public vgl(int i, List list) {
        this.b = list;
        this.c = i - 1;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.c + 1;
        this.c = i;
        this.b.add(i, obj);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.c >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.c + 1;
        this.c = i;
        return this.b.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.c + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.c;
        this.c = i - 1;
        return this.b.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.c;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.b.remove(this.c);
        this.c--;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.b.set(this.c, obj);
    }
}
