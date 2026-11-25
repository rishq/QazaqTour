package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pr3 implements Iterator {
    public final /* synthetic */ byte b = 5;
    public int c = 0;
    public final int d;
    public final /* synthetic */ Iterable e;

    public pr3(re40 re40Var) {
        this.e = re40Var;
        this.d = re40Var.k();
    }

    public byte a() {
        byte b = this.b;
        int i = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 1:
                int i2 = this.c;
                if (i2 < i) {
                    this.c = i2 + 1;
                    return ((xr3) iterable).n(i2);
                }
                ea20.f();
                return (byte) 0;
            case 2:
                int i3 = this.c;
                if (i3 < i) {
                    this.c = i3 + 1;
                    return ((yr3) iterable).p(i3);
                }
                ea20.f();
                return (byte) 0;
            default:
                try {
                    byte[] bArr = ((pqi) iterable).c;
                    int i4 = this.c;
                    this.c = i4 + 1;
                    return bArr[i4];
                } catch (ArrayIndexOutOfBoundsException e) {
                    wg3.r(e.getMessage());
                    return (byte) 0;
                }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return this.c < this.d;
            case 1:
                return this.c < this.d;
            case 2:
                return this.c < this.d;
            case 3:
                return this.c < this.d;
            case 4:
                return this.c < this.d;
            case 5:
                return this.c < this.d;
            default:
                return this.c < this.d;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Iterable iterable = this.e;
        int i = this.d;
        switch (b) {
            case 0:
                int i2 = this.c;
                if (i2 < i) {
                    this.c = i2 + 1;
                    return Byte.valueOf(((wr3) iterable).n(i2));
                }
                ea20.f();
                return null;
            case 1:
                return Byte.valueOf(a());
            case 2:
                return Byte.valueOf(a());
            case 3:
                return Byte.valueOf(a());
            case 4:
                int i3 = this.c;
                if (i3 < i) {
                    this.c = i3 + 1;
                    return Byte.valueOf(((re40) iterable).f(i3));
                }
                ea20.f();
                return null;
            case 5:
                int i4 = this.c;
                if (i4 < i) {
                    this.c = i4 + 1;
                    return Byte.valueOf(((li50) iterable).f(i4));
                }
                ea20.f();
                return null;
            default:
                int i5 = this.c;
                if (i5 < i) {
                    this.c = i5 + 1;
                    return Byte.valueOf(((yo60) iterable).l(i5));
                }
                ea20.f();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public pr3(li50 li50Var) {
        this.e = li50Var;
        this.d = li50Var.k();
    }

    public pr3(yo60 yo60Var) {
        this.e = yo60Var;
        this.d = yo60Var.n();
    }

    public pr3(xr3 xr3Var) {
        this.e = xr3Var;
        this.d = xr3Var.size();
    }

    public pr3(yr3 yr3Var) {
        this.e = yr3Var;
        this.d = yr3Var.size();
    }

    public pr3(wr3 wr3Var) {
        this.e = wr3Var;
        this.d = wr3Var.size();
    }

    public pr3(pqi pqiVar) {
        this.e = pqiVar;
        this.d = pqiVar.c.length;
    }
}
