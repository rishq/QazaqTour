package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l3 implements Iterator, efh {
    public byte b;
    public Object c;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        if (b == 0) {
            this.b = (byte) 3;
            a();
            return this.b == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        k530.l("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        if (b == 1) {
            this.b = (byte) 0;
            return this.c;
        }
        if (b != 2) {
            this.b = (byte) 3;
            a();
            if (this.b == 1) {
                this.b = (byte) 0;
                return this.c;
            }
        }
        ea20.f();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
