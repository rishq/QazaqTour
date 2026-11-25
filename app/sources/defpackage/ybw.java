package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ybw implements Iterator {
    public final /* synthetic */ byte b;
    public Iterator c;

    public ybw(jn50 jn50Var) {
        this.b = (byte) 5;
        this.c = jn50Var.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                return (gt5) this.c.next();
            case 1:
                return (String) this.c.next();
            case 2:
                return (String) this.c.next();
            case 3:
                return (String) this.c.next();
            case 4:
                return (String) this.c.next();
            default:
                return (String) this.c.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw acw.R("iterator().remove");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException("Remove not supported");
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ ybw(byte b) {
        this.b = b;
    }

    public ybw(qc10 qc10Var) {
        this.b = (byte) 2;
        this.c = qc10Var.b.iterator();
    }

    public ybw(Iterator it) {
        this.b = (byte) 0;
        this.c = it;
    }
}
