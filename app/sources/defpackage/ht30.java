package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ht30 implements Iterator {
    public final /* synthetic */ Iterator b;
    public final /* synthetic */ Iterator c;

    public ht30(Iterator it, Iterator it2) {
        this.b = it;
        this.c = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b.hasNext()) {
            return true;
        }
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Iterator it = this.b;
        if (it.hasNext()) {
            return new j240(((Integer) it.next()).toString());
        }
        Iterator it2 = this.c;
        if (it2.hasNext()) {
            return new j240((String) it2.next());
        }
        ea20.f();
        return null;
    }
}
