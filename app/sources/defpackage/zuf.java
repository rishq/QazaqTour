package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zuf implements ListIterator, efh {
    public final /* synthetic */ byte b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public zuf(sei seiVar, int i) {
        this.b = (byte) 1;
        this.f = seiVar;
        this.c = i;
        this.d = -1;
        this.e = ((AbstractList) seiVar).modCount;
    }

    public void a() {
        if (((AbstractList) ((sei) this.f).f).modCount == this.e) {
            return;
        }
        b31.c();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                sei seiVar = (sei) this.f;
                int i = this.c;
                this.c = i + 1;
                seiVar.add(i, obj);
                this.d = -1;
                this.e = ((AbstractList) seiVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return this.c < this.e;
            default:
                return this.c < ((sei) this.f).d;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.b) {
            case 0:
                return this.c > this.d;
            default:
                return this.c > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                ygl yglVar = ((bvf) obj).b;
                int i = this.c;
                this.c = i + 1;
                Object objG = yglVar.g(i);
                objG.getClass();
                return (n7l) objG;
            default:
                a();
                int i2 = this.c;
                sei seiVar = (sei) obj;
                if (i2 >= seiVar.d) {
                    ea20.f();
                    return null;
                }
                this.c = i2 + 1;
                this.d = i2;
                return seiVar.b[seiVar.c + i2];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.b) {
            case 0:
                return this.c - this.d;
            default:
                return this.c;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                ygl yglVar = ((bvf) obj).b;
                int i = this.c - 1;
                this.c = i;
                Object objG = yglVar.g(i);
                objG.getClass();
                return (n7l) objG;
            default:
                a();
                int i2 = this.c;
                if (i2 <= 0) {
                    ea20.f();
                    return null;
                }
                int i3 = i2 - 1;
                this.c = i3;
                this.d = i3;
                sei seiVar = (sei) obj;
                return seiVar.b[seiVar.c + i3];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.b) {
            case 0:
                return (this.c - this.d) - 1;
            default:
                return this.c - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                sei seiVar = (sei) this.f;
                a();
                int i = this.d;
                if (i == -1) {
                    k530.f("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                seiVar.f(i);
                this.c = this.d;
                this.d = -1;
                this.e = ((AbstractList) seiVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                int i = this.d;
                if (i != -1) {
                    ((sei) this.f).set(i, obj);
                    return;
                } else {
                    k530.f("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
        }
    }

    public zuf(bvf bvfVar, int i, int i2, int i3) {
        this.b = (byte) 0;
        this.f = bvfVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zuf(bvf bvfVar, int i, int i2) {
        this(bvfVar, (i2 & 1) != 0 ? 0 : i, 0, bvfVar.b.b);
        this.b = (byte) 0;
    }
}
