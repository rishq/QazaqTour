package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xmw implements Iterator {
    public boolean b;
    public final int c;
    public final /* synthetic */ ymw d;

    public xmw(ymw ymwVar) {
        this.d = ymwVar;
        this.c = ((AbstractList) ymwVar).modCount;
    }

    public final void a() {
        ymw ymwVar = this.d;
        int i = ((AbstractList) ymwVar).modCount;
        int i2 = this.c;
        if (i == i2) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) ymwVar).modCount + "; expected: " + i2);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            ea20.f();
            return null;
        }
        this.b = true;
        a();
        return this.d.c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.d.clear();
    }
}
