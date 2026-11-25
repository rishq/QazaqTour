package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2q implements Iterator, efh {
    public final as00[] b;
    public int c;
    public boolean d = true;

    public s2q(zr00 zr00Var, as00[] as00VarArr) {
        this.b = as00VarArr;
        as00VarArr[0].a(Integer.bitCount(zr00Var.a) * 2, 0, zr00Var.d);
        this.c = 0;
        a();
    }

    public final void a() {
        int i = this.c;
        as00[] as00VarArr = this.b;
        as00 as00Var = as00VarArr[i];
        if (as00Var.d < as00Var.c) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                as00 as00Var2 = as00VarArr[i];
                int i2 = as00Var2.d;
                Object[] objArr = as00Var2.b;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    as00Var2.d = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.c = iB;
                return;
            }
            if (i > 0) {
                as00 as00Var3 = as00VarArr[i - 1];
                int i3 = as00Var3.d;
                int length2 = as00Var3.b.length;
                as00Var3.d = i3 + 1;
            }
            as00VarArr[i].a(0, 0, zr00.e.d);
            i--;
        }
        this.d = false;
    }

    public final int b(int i) {
        as00[] as00VarArr = this.b;
        as00 as00Var = as00VarArr[i];
        int i2 = as00Var.d;
        if (i2 < as00Var.c) {
            return i;
        }
        Object[] objArr = as00Var.b;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        zr00 zr00Var = (zr00) obj;
        if (i == 6) {
            as00 as00Var2 = as00VarArr[i + 1];
            Object[] objArr2 = zr00Var.d;
            as00Var2.a(objArr2.length, 0, objArr2);
        } else {
            as00VarArr[i + 1].a(Integer.bitCount(zr00Var.a) * 2, 0, zr00Var.d);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.d) {
            ea20.f();
            return null;
        }
        Object next = this.b[this.c].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
