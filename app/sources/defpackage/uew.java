package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uew extends w3 {
    public final Object d;

    public uew(int i, Object obj) {
        super(i, 1);
        this.d = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.b++;
            return this.d;
        }
        ea20.f();
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            this.b--;
            return this.d;
        }
        ea20.f();
        return null;
    }
}
