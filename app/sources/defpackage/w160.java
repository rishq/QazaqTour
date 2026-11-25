package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w160 extends wx30 {
    public final Object c;
    public boolean d;

    public w160(Object obj) {
        super((byte) 2);
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.d;
    }

    @Override // defpackage.wx30, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (this.d) {
            ea20.f();
            return null;
        }
        this.d = true;
        return this.c;
    }
}
