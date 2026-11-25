package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ulv implements Iterator, efh {
    public final /* synthetic */ byte b;
    public final Object c;
    public boolean d = true;

    public /* synthetic */ ulv(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.d) {
                    this.d = false;
                    return obj;
                }
                ea20.f();
                return null;
            case 1:
                if (this.d) {
                    this.d = false;
                    return obj;
                }
                ea20.f();
                return null;
            default:
                if (this.d) {
                    this.d = false;
                    return ((j8o) obj).b;
                }
                ea20.f();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
