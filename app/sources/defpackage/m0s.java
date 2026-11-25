package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m0s implements Iterator {
    public int b = 0;
    public final /* synthetic */ n0s c;

    public m0s(n0s n0sVar) {
        this.c = n0sVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.c.b.b.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        Object objD = this.c.d(this.b);
        this.b += 2;
        return objD;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
