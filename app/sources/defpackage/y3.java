package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y3 implements Iterator, efh {
    public final /* synthetic */ byte b;
    public final Iterator c;

    public y3(pd20 pd20Var) {
        this.b = (byte) 2;
        this.c = pd20Var.k.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                return ((Map.Entry) this.c.next()).getKey();
            case 1:
                return ((Map.Entry) this.c.next()).getValue();
            default:
                return (rd20) this.c.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ y3(Iterator it, byte b) {
        this.b = b;
        this.c = it;
    }
}
