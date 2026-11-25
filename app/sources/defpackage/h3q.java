package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h3q extends w3 {
    public final Object[] d;
    public final yr00 e;

    public h3q(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.d = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.e = new yr00(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        yr00 yr00Var = this.e;
        if (yr00Var.hasNext()) {
            this.b++;
            return yr00Var.next();
        }
        int i = this.b;
        this.b = i + 1;
        return this.d[i - yr00Var.c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ea20.f();
            return null;
        }
        int i = this.b;
        yr00 yr00Var = this.e;
        int i2 = yr00Var.c;
        if (i <= i2) {
            this.b = i - 1;
            return yr00Var.previous();
        }
        int i3 = i - 1;
        this.b = i3;
        return this.d[i3 - i2];
    }
}
