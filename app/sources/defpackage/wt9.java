package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wt9 implements Iterator, efh {
    public final /* synthetic */ byte b = 0;
    public int c;
    public final Iterator d;

    public wt9(xt9 xt9Var, byte b) {
        this.c = xt9Var.c;
        this.d = xt9Var.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Iterator it = this.d;
        switch (b) {
            case 0:
                break;
            default:
                return this.c > 0 && it.hasNext();
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Iterator it = this.d;
        switch (b) {
            case 0:
                break;
            default:
                int i = this.c;
                if (i != 0) {
                    this.c = i - 1;
                    return it.next();
                }
                ea20.f();
                return null;
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public wt9(xt9 xt9Var) {
        this.d = xt9Var.b.iterator();
        this.c = xt9Var.c;
    }
}
