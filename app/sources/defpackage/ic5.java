package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ic5 implements Iterator {
    public final /* synthetic */ byte b = 1;
    public int c;
    public int d;
    public int e;
    public final /* synthetic */ AbstractMap f;

    public ic5(c160 c160Var) {
        this.f = c160Var;
        this.c = c160Var.f;
        this.d = c160Var.isEmpty() ? -1 : 0;
        this.e = -1;
    }

    public abstract Object a(int i);

    public abstract Object b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return this.d >= 0;
            default:
                return this.d >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        Object objA = null;
        switch (b) {
            case 0:
                kc5 kc5Var = (kc5) abstractMap;
                if (kc5Var.f != this.c) {
                    b31.c();
                } else if (!hasNext()) {
                    ea20.f();
                } else {
                    int i = this.d;
                    this.e = i;
                    objA = a(i);
                    int i2 = this.d + 1;
                    this.d = i2 < kc5Var.g ? i2 : -1;
                }
                break;
            default:
                c160 c160Var = (c160) abstractMap;
                if (c160Var.f != this.c) {
                    b31.c();
                } else if (!hasNext()) {
                    ea20.f();
                } else {
                    int i3 = this.d;
                    this.e = i3;
                    objA = b(i3);
                    int i4 = this.d + 1;
                    this.d = i4 < c160Var.g ? i4 : -1;
                }
                break;
        }
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        switch (b) {
            case 0:
                kc5 kc5Var = (kc5) abstractMap;
                if (kc5Var.f != this.c) {
                    b31.c();
                } else {
                    ln1.E("no calls to next() since the last call to remove()", this.e >= 0);
                    this.c += 32;
                    int i = this.e;
                    Object obj = kc5.k;
                    kc5Var.remove(kc5Var.l()[i]);
                    this.d--;
                    this.e = -1;
                }
                break;
            default:
                c160 c160Var = (c160) abstractMap;
                if (c160Var.f != this.c) {
                    b31.c();
                } else {
                    oz50.o("no calls to next() since the last call to remove()", this.e >= 0);
                    this.c += 32;
                    c160Var.remove(c160Var.b()[this.e]);
                    this.d--;
                    this.e = -1;
                }
                break;
        }
    }

    public ic5(kc5 kc5Var) {
        this.f = kc5Var;
        this.c = kc5Var.f;
        this.d = kc5Var.isEmpty() ? -1 : 0;
        this.e = -1;
    }
}
