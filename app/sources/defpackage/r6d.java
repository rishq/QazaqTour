package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r6d implements Iterator, efh {
    public final Iterator b;
    public Iterator c;
    public byte d;
    public final /* synthetic */ s6d e;

    public r6d(s6d s6dVar) {
        this.e = s6dVar;
        this.b = s6dVar.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.c;
        if (it2 != null && it2.hasNext()) {
            this.d = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.b;
            if (!it3.hasNext()) {
                this.d = (byte) 2;
                this.c = null;
                return false;
            }
            Object next = it3.next();
            s6d s6dVar = this.e;
            it = (Iterator) s6dVar.c.invoke(s6dVar.b.invoke(next));
        } while (!it.hasNext());
        this.c = it;
        this.d = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.d;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.d;
        if (b == 2) {
            ea20.f();
            return null;
        }
        if (b == 0 && !a()) {
            ea20.f();
            return null;
        }
        this.d = (byte) 0;
        Iterator it = this.c;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
