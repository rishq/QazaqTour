package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class f4 extends AbstractMap {
    public final /* synthetic */ byte b;
    public final transient Map c;
    public transient AbstractSet d;
    public transient AbstractCollection e;
    public final /* synthetic */ Serializable f;

    public /* synthetic */ f4(Serializable serializable, Map map, byte b) {
        this.b = b;
        this.f = serializable;
        this.c = map;
    }

    public kfg a(Map.Entry entry) {
        Object key = entry.getKey();
        wfl wflVar = (wfl) this.f;
        List list = (List) ((Collection) entry.getValue());
        return new kfg(key, list instanceof RandomAccess ? new j4(wflVar, key, list, null) : new n4(wflVar, key, list, (n4) null));
    }

    public k160 b(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        c260 c260Var = (c260) this.f;
        List list = (List) collection;
        return new k160(key, list instanceof RandomAccess ? new q060(c260Var, key, list, null) : new n4(c260Var, key, list, (n4) null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        byte b = this.b;
        Map map = this.c;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                wfl wflVar = (wfl) serializable;
                if (map != wflVar.e) {
                    e4 e4Var = new e4(this);
                    while (e4Var.hasNext()) {
                        e4Var.next();
                        e4Var.remove();
                    }
                } else {
                    wflVar.d();
                }
                break;
            default:
                c260 c260Var = (c260) serializable;
                if (map != c260Var.e) {
                    e4 e4Var2 = new e4(this, (byte) 0);
                    while (e4Var2.hasNext()) {
                        e4Var2.next();
                        e4Var2.remove();
                    }
                } else {
                    c260Var.b();
                }
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        switch (this.b) {
            case 0:
                d4 d4Var = (d4) this.d;
                if (d4Var != null) {
                    return d4Var;
                }
                d4 d4Var2 = new d4(this);
                this.d = d4Var2;
                return d4Var2;
            default:
                k060 k060Var = (k060) this.d;
                if (k060Var != null) {
                    return k060Var;
                }
                k060 k060Var2 = new k060(this);
                this.d = k060Var2;
                return k060Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                return this == obj || this.c.equals(obj);
            default:
                return this == obj || this.c.equals(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        byte b = this.b;
        Serializable serializable = this.f;
        Map map = this.c;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    obj2 = map.get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection == null) {
                    return null;
                }
                wfl wflVar = (wfl) serializable;
                List list = (List) collection;
                return list instanceof RandomAccess ? new j4(wflVar, obj, list, null) : new n4(wflVar, obj, list, (n4) null);
            default:
                map.getClass();
                try {
                    obj3 = map.get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                c260 c260Var = (c260) serializable;
                List list2 = (List) collection2;
                return list2 instanceof RandomAccess ? new q060(c260Var, obj, list2, null) : new n4(c260Var, obj, list2, (n4) null);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        switch (this.b) {
            case 0:
                return this.c.hashCode();
            default:
                return this.c.hashCode();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        n060 s060Var;
        byte b = this.b;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                wfl wflVar = (wfl) serializable;
                Set set = wflVar.b;
                if (set != null) {
                    return set;
                }
                Set setC = wflVar.c();
                wflVar.b = setC;
                return setC;
            default:
                c260 c260Var = (c260) serializable;
                n060 n060Var = c260Var.b;
                if (n060Var == null) {
                    Map map = c260Var.e;
                    if (map instanceof NavigableMap) {
                        s060Var = new p060(c260Var, (NavigableMap) map);
                    } else {
                        s060Var = map instanceof SortedMap ? new s060(c260Var, (SortedMap) map) : new n060(c260Var, map);
                    }
                    n060Var = s060Var;
                    c260Var.b = n060Var;
                }
                return n060Var;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        byte b = this.b;
        Map map = this.c;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                wfl wflVar = (wfl) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection collectionE = wflVar.e();
                collectionE.addAll(collection);
                wflVar.f -= collection.size();
                collection.clear();
                return collectionE;
            default:
                c260 c260Var = (c260) serializable;
                Collection collection2 = (Collection) map.remove(obj);
                if (collection2 == null) {
                    return null;
                }
                List list = (List) c260Var.g.mo550b();
                list.addAll(collection2);
                c260Var.f -= collection2.size();
                collection2.clear();
                return list;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.b) {
            case 0:
                t4 t4Var = (t4) this.e;
                if (t4Var != null) {
                    return t4Var;
                }
                t4 t4Var2 = new t4((AbstractMap) this, (byte) 2);
                this.e = t4Var2;
                return t4Var2;
            default:
                t4 t4Var3 = (t4) this.e;
                if (t4Var3 != null) {
                    return t4Var3;
                }
                t4 t4Var4 = new t4((AbstractMap) this, (byte) 5);
                this.e = t4Var4;
                return t4Var4;
        }
    }
}
