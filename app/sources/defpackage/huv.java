package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class huv extends AbstractSet {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ Set d;

    public /* synthetic */ huv(Set set, Set set2, byte b) {
        this.b = b;
        this.c = set;
        this.d = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        Set set = this.d;
        Set set2 = this.c;
        switch (b) {
            case 0:
                return set2.contains(obj) && set.contains(obj);
            default:
                return set2.contains(obj) && set.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        byte b = this.b;
        Set set = this.d;
        Set set2 = this.c;
        switch (b) {
            case 0:
                return set2.containsAll(collection) && set.containsAll(collection);
            default:
                return set2.containsAll(collection) && set.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.b;
        Set set = this.c;
        Set set2 = this.d;
        switch (b) {
            case 0:
                break;
        }
        return Collections.disjoint(set2, set);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new k4h(this);
            default:
                return new o260(this.c, this.d);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        Set set = this.d;
        int i = 0;
        Set set2 = this.c;
        switch (b) {
            case 0:
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (set.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (set.contains(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
