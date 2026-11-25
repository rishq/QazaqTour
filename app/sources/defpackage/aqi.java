package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class aqi extends to00 implements ListIterator {
    public final /* synthetic */ byte d;
    public final /* synthetic */ AbstractList e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aqi(AbstractList abstractList, ListIterator listIterator, byte b) {
        super(listIterator, (byte) 0);
        this.d = b;
        this.e = abstractList;
    }

    @Override // defpackage.to00
    public final Object a(Object obj) {
        byte b = this.d;
        AbstractList abstractList = this.e;
        switch (b) {
            case 0:
                return ((t3e) ((bqi) abstractList).d).apply(obj);
            default:
                return ((t3e) ((cqi) abstractList).d).apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.c).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.c).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.c).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.c).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
