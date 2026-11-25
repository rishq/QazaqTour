package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t4 extends AbstractCollection {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ t4(Serializable serializable, byte b) {
        this.b = b;
        this.c = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((wfl) obj).d();
                break;
            case 1:
                ((kc5) obj).clear();
                break;
            case 2:
                ((AbstractMap) obj).clear();
                break;
            case 3:
                ((c260) obj).b();
                break;
            case 4:
                ((c160) obj).clear();
                break;
            default:
                ((f4) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Iterator it = ((wfl) obj2).a().values().iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            case 4:
            default:
                return super.contains(obj);
            case 2:
                return ((AbstractMap) obj2).containsValue(obj);
            case 3:
                Iterator it2 = ((f4) ((c260) obj2).a()).values().iterator();
                while (it2.hasNext()) {
                    if (((Collection) it2.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 5:
                return ((f4) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 2:
                return ((AbstractMap) obj).isEmpty();
            case 5:
                return ((f4) obj).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new c4((wfl) obj);
            case 1:
                kc5 kc5Var = (kc5) obj;
                Map mapB = kc5Var.b();
                return mapB != null ? mapB.values().iterator() : new gc5(kc5Var, (byte) 2);
            case 2:
                return new pjk(((AbstractMap) obj).entrySet().iterator(), (byte) 0);
            case 3:
                return new j060((c260) obj);
            case 4:
                c160 c160Var = (c160) obj;
                Map mapE = c160Var.e();
                return mapE != null ? mapE.values().iterator() : new w060(c160Var, (byte) 2);
            default:
                return new y160(((f4) obj).entrySet().iterator(), (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (z7j.C(obj, entry.getValue())) {
                            abstractMap.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 5:
                f4 f4Var = (f4) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused2) {
                    for (Map.Entry entry2 : f4Var.entrySet()) {
                        if (mz50.k(obj, entry2.getValue())) {
                            f4Var.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            case 5:
                f4 f4Var = (f4) obj;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : f4Var.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return f4Var.keySet().removeAll(hashSet2);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 2:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            case 5:
                f4 f4Var = (f4) obj;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : f4Var.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return f4Var.keySet().retainAll(hashSet2);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((wfl) obj).f;
            case 1:
                return ((kc5) obj).size();
            case 2:
                return ((AbstractMap) obj).size();
            case 3:
                return ((c260) obj).f;
            case 4:
                return ((c160) obj).size();
            default:
                return ((f4) obj).c.size();
        }
    }

    public /* synthetic */ t4(AbstractMap abstractMap, byte b) {
        this.b = b;
        this.c = abstractMap;
    }
}
