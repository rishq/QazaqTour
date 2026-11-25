package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pn8 implements Map {
    public final /* synthetic */ byte b;
    public final Map c;

    public /* synthetic */ pn8(Map map, byte b) {
        this.b = b;
        this.c = map;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.b) {
            case 0:
                this.c.clear();
                return;
            default:
                throw new UnsupportedOperationException("Dagger map bindings are immutable");
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                return obj != null && map.containsKey(obj);
            default:
                if (obj instanceof Class) {
                    return ((hqs) map).containsKey(((Class) obj).getName());
                }
                k530.l("Key must be a class");
                return false;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.b) {
            case 0:
                pjk pjkVar = new pjk(entrySet().iterator(), (byte) 0);
                if (obj == null) {
                    while (pjkVar.hasNext()) {
                        if (pjkVar.next() == null) {
                        }
                    }
                    return false;
                }
                while (pjkVar.hasNext()) {
                    if (obj.equals(pjkVar.next())) {
                    }
                }
                return false;
                return true;
            default:
                return ((hqs) this.c).containsValue(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.b) {
            case 0:
                return rzi.J(this.c.entrySet(), new on8((byte) 0));
            default:
                throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
        }
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                return obj != null && swi.u(obj, this);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                if (obj == null) {
                    return null;
                }
                return (List) map.get(obj);
            default:
                if (obj instanceof Class) {
                    return ((hqs) map).get(((Class) obj).getName());
                }
                k530.l("Key must be a class");
                return null;
        }
    }

    @Override // java.util.Map
    public int hashCode() {
        switch (this.b) {
            case 0:
                return rzi.N(entrySet());
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                if (map.isEmpty()) {
                    return true;
                }
                return map.size() == 1 && map.containsKey(null);
            default:
                return ((hqs) map).isEmpty();
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.b) {
            case 0:
                return rzi.J(this.c.keySet(), new on8((byte) 1));
            default:
                throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return this.c.put(obj, obj2);
            default:
                throw new UnsupportedOperationException("Dagger map bindings are immutable");
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.b) {
            case 0:
                this.c.putAll(map);
                return;
            default:
                throw new UnsupportedOperationException("Dagger map bindings are immutable");
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.b) {
            case 0:
                return this.c.remove(obj);
            default:
                throw new UnsupportedOperationException("Dagger map bindings are immutable");
        }
    }

    @Override // java.util.Map
    public final int size() {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                return map.size() - (map.containsKey(null) ? 1 : 0);
            default:
                return ((hqs) map).g;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c.toString();
            default:
                return super.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                return map.values();
            default:
                return ((hqs) map).values();
        }
    }
}
