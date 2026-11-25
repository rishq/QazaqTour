package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i060 extends wx30 {
    public Object c;
    public byte d;

    public i060() {
        super((byte) 2);
        this.d = (byte) 2;
    }

    public abstract Object b();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.d;
        if (b == 4) {
            ea20.q();
            return false;
        }
        int i = b - 1;
        if (b == 0) {
            throw null;
        }
        if (i == 0) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        this.d = (byte) 4;
        this.c = b();
        if (this.d == 3) {
            return false;
        }
        this.d = (byte) 1;
        return true;
    }

    @Override // defpackage.wx30, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        this.d = (byte) 2;
        Object obj = this.c;
        this.c = null;
        return obj;
    }
}
