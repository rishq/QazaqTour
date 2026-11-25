package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t060 extends e4 implements ListIterator {
    public final /* synthetic */ n4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t060(n4 n4Var, int i) {
        super(n4Var, ((List) n4Var.d).listIterator(i), (byte) 0);
        this.f = n4Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        n4 n4Var = this.f;
        boolean zIsEmpty = n4Var.isEmpty();
        b();
        ((ListIterator) this.c).add(obj);
        ((c260) n4Var.h).f++;
        if (zIsEmpty) {
            n4Var.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) this.c).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        b();
        return ((ListIterator) this.c).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        return ((ListIterator) this.c).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        b();
        return ((ListIterator) this.c).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b();
        ((ListIterator) this.c).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t060(n4 n4Var) {
        super(n4Var, (byte) 0);
        this.f = n4Var;
    }
}
