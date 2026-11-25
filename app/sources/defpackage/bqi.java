package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bqi extends AbstractList implements RandomAccess, Serializable {
    public final /* synthetic */ byte b = 1;
    public final List c;
    public final Object d;

    public bqi(List list, iz50 iz50Var) {
        list.getClass();
        this.c = list;
        this.d = iz50Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        byte b = this.b;
        Object obj = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                return ((t3e) obj).apply(list.get(i));
            default:
                return ((iz50) obj).apply(list.get(i));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                break;
        }
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.b) {
            case 0:
                return new aqi(this, this.c.listIterator(i), (byte) 0);
            default:
                return new x160(this, this.c.listIterator(i), (byte) 0);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        byte b = this.b;
        Object obj = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                return ((t3e) obj).apply(list.remove(i));
            default:
                return ((iz50) obj).apply(list.remove(i));
        }
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        switch (this.b) {
            case 0:
                this.c.subList(i, i2).clear();
                break;
            default:
                this.c.subList(i, i2).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.size();
    }

    public bqi(List list, t3e t3eVar) {
        list.getClass();
        this.c = list;
        this.d = t3eVar;
    }
}
