package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dqj extends v4 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ dqj(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((bqj) obj).clear();
                break;
            default:
                ((t2q) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return ((bqj) obj2).containsValue(obj);
            default:
                return ((t2q) obj2).containsValue(obj);
        }
    }

    @Override // defpackage.v4
    public final int d() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((bqj) obj).j;
            default:
                return ((t2q) obj).g;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.b) {
            case 0:
                return ((bqj) this.c).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                return new xpj((bqj) obj, b2);
            default:
                t2q t2qVar = (t2q) obj;
                as00[] as00VarArr = new as00[8];
                for (int i = 0; i < 8; i++) {
                    as00VarArr[i] = new cs00((byte) 1);
                }
                return new w2q(t2qVar, as00VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                bqj bqjVar = (bqj) this.c;
                bqjVar.c();
                int iJ = bqjVar.j(obj);
                if (iJ < 0) {
                    return false;
                }
                bqjVar.m(iJ);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                collection.getClass();
                ((bqj) this.c).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.b) {
            case 0:
                collection.getClass();
                ((bqj) this.c).c();
                break;
        }
        return super.retainAll(collection);
    }
}
