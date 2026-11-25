package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i3q extends w3 {
    public final g3q d;
    public int e;
    public yr00 f;
    public int g;

    public i3q(g3q g3qVar, int i) {
        super(i, g3qVar.i);
        this.d = g3qVar;
        this.e = g3qVar.n();
        this.g = -1;
        b();
    }

    public final void a() {
        if (this.e == this.d.n()) {
            return;
        }
        b31.c();
    }

    @Override // defpackage.w3, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.b;
        g3q g3qVar = this.d;
        g3qVar.add(i, obj);
        this.b++;
        this.c = g3qVar.d();
        this.e = g3qVar.n();
        this.g = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        g3q g3qVar = this.d;
        Object[] objArr = g3qVar.g;
        if (objArr == null) {
            this.f = null;
            return;
        }
        int i = (g3qVar.i - 1) & (-32);
        int i2 = this.b;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (g3qVar.e / 5) + 1;
        yr00 yr00Var = this.f;
        if (yr00Var == null) {
            this.f = new yr00(objArr, i2, i, i3);
            return;
        }
        yr00Var.b = i2;
        yr00Var.c = i;
        yr00Var.d = i3;
        Object[] objArr2 = yr00Var.e;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            yr00Var.e = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        yr00Var.f = r0;
        yr00Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        int i = this.b;
        this.g = i;
        yr00 yr00Var = this.f;
        g3q g3qVar = this.d;
        if (yr00Var == null) {
            Object[] objArr = g3qVar.h;
            this.b = i + 1;
            return objArr[i];
        }
        if (yr00Var.hasNext()) {
            this.b++;
            return yr00Var.next();
        }
        Object[] objArr2 = g3qVar.h;
        int i2 = this.b;
        this.b = i2 + 1;
        return objArr2[i2 - yr00Var.c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            ea20.f();
            return null;
        }
        int i = this.b;
        this.g = i - 1;
        yr00 yr00Var = this.f;
        g3q g3qVar = this.d;
        if (yr00Var == null) {
            Object[] objArr = g3qVar.h;
            int i2 = i - 1;
            this.b = i2;
            return objArr[i2];
        }
        int i3 = yr00Var.c;
        if (i <= i3) {
            this.b = i - 1;
            return yr00Var.previous();
        }
        Object[] objArr2 = g3qVar.h;
        int i4 = i - 1;
        this.b = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.w3, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.g;
        if (i == -1) {
            ea20.q();
            return;
        }
        g3q g3qVar = this.d;
        g3qVar.f(i);
        int i2 = this.g;
        if (i2 < this.b) {
            this.b = i2;
        }
        this.c = g3qVar.d();
        this.e = g3qVar.n();
        this.g = -1;
        b();
    }

    @Override // defpackage.w3, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.g;
        if (i == -1) {
            ea20.q();
            return;
        }
        g3q g3qVar = this.d;
        g3qVar.set(i, obj);
        this.e = g3qVar.n();
        b();
    }
}
