package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cwt implements Iterator {
    public final bwt b;
    public pr3 c;
    public int d;

    public cwt(dwt dwtVar) {
        bwt bwtVar = new bwt(dwtVar);
        this.b = bwtVar;
        this.c = new pr3(bwtVar.a());
        this.d = dwtVar.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.c.hasNext()) {
            this.c = new pr3(this.b.a());
        }
        this.d--;
        return Byte.valueOf(this.c.a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
