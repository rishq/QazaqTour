package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v2q extends y4 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ v2q(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        switch (this.b) {
            case 2:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((t2q) obj).clear();
                break;
            case 1:
                ((t2q) obj).clear();
                break;
            default:
                ((bqj) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                        t2q t2qVar = (t2q) this.c;
                        Object obj3 = t2qVar.get(entry.getKey());
                        if (obj3 != null) {
                            return obj3.equals(entry.getValue());
                        }
                        if (entry.getValue() == null && t2qVar.containsKey(entry.getKey())) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                return ((t2q) obj2).containsKey(obj);
            default:
                return ((bqj) obj2).containsKey(obj);
        }
    }

    @Override // defpackage.y4
    public final int d() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((t2q) obj).g;
            case 1:
                return ((t2q) obj).g;
            default:
                return ((bqj) obj).j;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.b) {
            case 2:
                return ((bqj) this.c).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new kz4((t2q) obj);
            case 1:
                t2q t2qVar = (t2q) obj;
                as00[] as00VarArr = new as00[8];
                for (int i = 0; i < 8; i++) {
                    as00VarArr[i] = new cs00((byte) 0);
                }
                return new w2q(t2qVar, as00VarArr);
            default:
                return new aqj((bqj) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return ((t2q) this.c).remove(entry.getKey(), entry.getValue());
                }
                return false;
            case 1:
                t2q t2qVar = (t2q) obj2;
                if (!t2qVar.containsKey(obj)) {
                    return false;
                }
                t2qVar.remove(obj);
                return true;
            default:
                bqj bqjVar = (bqj) obj2;
                bqjVar.c();
                int i = bqjVar.i(obj);
                if (i < 0) {
                    return false;
                }
                bqjVar.m(i);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.b) {
            case 2:
                collection.getClass();
                ((bqj) this.c).c();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.b) {
            case 2:
                collection.getClass();
                ((bqj) this.c).c();
                break;
        }
        return super.retainAll(collection);
    }
}
