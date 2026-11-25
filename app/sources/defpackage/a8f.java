package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a8f implements Iterator, efh {
    public final bkw b;
    public final int c;
    public int d;
    public final int e;

    public a8f(bkw bkwVar, int i, int i2) {
        this.b = bkwVar;
        this.c = i2;
        this.d = i;
        this.e = bkwVar.i;
        if (bkwVar.h) {
            dkw.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d < this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        bkw bkwVar = this.b;
        int i = bkwVar.i;
        int i2 = this.e;
        if (i != i2) {
            dkw.e();
        }
        int i3 = this.d;
        this.d = bkwVar.b[(i3 * 5) + 3] + i3;
        return new ckw(bkwVar, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
