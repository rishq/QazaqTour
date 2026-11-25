package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zbw implements ListIterator {
    public final /* synthetic */ byte b;
    public ListIterator c;

    public zbw(jn50 jn50Var, int i) {
        this.b = (byte) 4;
        this.c = jn50Var.b.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.b) {
            case 0:
                throw acw.R("listIterator().add");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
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
        }
        return this.c.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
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
            default:
                return (String) this.c.next();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.b) {
            case 0:
                return (gt5) this.c.previous();
            case 1:
                return (String) this.c.previous();
            case 2:
                return (String) this.c.previous();
            case 3:
                return (String) this.c.previous();
            default:
                return (String) this.c.previous();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw acw.R("listIterator().remove");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.b) {
            case 0:
                throw acw.R("listIterator().set");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ zbw(byte b) {
        this.b = b;
    }

    public zbw(qc10 qc10Var, int i) {
        this.b = (byte) 2;
        this.c = qc10Var.b.listIterator(i);
    }

    public zbw(ListIterator listIterator) {
        this.b = (byte) 0;
        this.c = listIterator;
    }
}
