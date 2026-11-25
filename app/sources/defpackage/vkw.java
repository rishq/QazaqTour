package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vkw implements Iterator {
    public int b = -1;
    public boolean c;
    public Iterator d;
    public final /* synthetic */ lkw e;

    public vkw(lkw lkwVar) {
        this.e = lkwVar;
    }

    public final Iterator a() {
        Iterator it = this.d;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.e.d.entrySet().iterator();
        this.d = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b + 1 < this.e.c.size() || a().hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.c = true;
        int i = this.b + 1;
        this.b = i;
        lkw lkwVar = this.e;
        return i < lkwVar.c.size() ? (Map.Entry) lkwVar.c.get(this.b) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            k530.f("remove() was called before next()");
            return;
        }
        this.c = false;
        int i = lkw.g;
        lkw lkwVar = this.e;
        lkwVar.b();
        if (this.b >= lkwVar.c.size()) {
            a().remove();
            return;
        }
        int i2 = this.b;
        this.b = i2 - 1;
        lkwVar.h(i2);
    }
}
