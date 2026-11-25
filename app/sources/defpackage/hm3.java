package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hm3 extends w3 {
    public final Object[] d;

    public hm3(int i, int i2, Object[] objArr) {
        super(i, i2);
        this.d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        int i = this.b;
        this.b = i + 1;
        return this.d[i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ea20.f();
            return null;
        }
        int i = this.b - 1;
        this.b = i;
        return this.d[i];
    }
}
