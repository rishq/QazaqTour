package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hig implements Iterator, efh {
    public int b;
    public int c;
    public boolean d;

    public hig(int i) {
        this.b = i;
    }

    public abstract Object a(int i);

    public abstract void b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        Object objA = a(this.c);
        this.c++;
        this.d = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.d) {
            tsi.N("Call next() before removing an element.");
            throw null;
        }
        int i = this.c - 1;
        this.c = i;
        b(i);
        this.b--;
        this.d = false;
    }
}
