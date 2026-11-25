package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o1d implements Iterator, efh {
    public final Iterator b;
    public int c = -1;
    public Object d;
    public final /* synthetic */ p1d e;

    public o1d(p1d p1dVar) {
        this.e = p1dVar;
        this.b = p1dVar.a.iterator();
    }

    public final void a() {
        Object next;
        p1d p1dVar;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            } else {
                next = it.next();
                p1dVar = this.e;
            }
        } while (((Boolean) p1dVar.c.invoke(next)).booleanValue() != p1dVar.b);
        this.d = next;
        this.c = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c == -1) {
            a();
        }
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c == -1) {
            a();
        }
        if (this.c == 0) {
            ea20.f();
            return null;
        }
        Object obj = this.d;
        this.d = null;
        this.c = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
