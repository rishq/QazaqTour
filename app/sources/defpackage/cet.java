package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cet implements ListIterator, efh {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final /* synthetic */ Object d;

    public cet(det detVar, int i) {
        this.d = detVar;
        this.c = detVar.b.listIterator(pz4.F(i, detVar));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.b) {
            case 0:
                ListIterator listIterator = (ListIterator) this.c;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((cls) obj).b < ((fgx) this.d).e - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            default:
                return ((cls) obj).b >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            default:
                cls clsVar = (cls) obj;
                int i = clsVar.b + 1;
                fgx fgxVar = (fgx) this.d;
                cn3.x0(i, fgxVar.e);
                clsVar.b = i;
                return fgxVar.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (((det) this.d).size() - 1) - ((ListIterator) obj).previousIndex();
            default:
                return ((cls) obj).b + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            default:
                cls clsVar = (cls) obj;
                int i = clsVar.b;
                fgx fgxVar = (fgx) this.d;
                cn3.x0(i, fgxVar.e);
                clsVar.b = i - 1;
                return fgxVar.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (((det) this.d).size() - 1) - ((ListIterator) obj).nextIndex();
            default:
                return ((cls) obj).b;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                ((ListIterator) this.c).remove();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.b) {
            case 0:
                ((ListIterator) this.c).set(obj);
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public cet(cls clsVar, fgx fgxVar) {
        this.c = clsVar;
        this.d = fgxVar;
    }
}
