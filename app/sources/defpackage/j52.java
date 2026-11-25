package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class j52 extends obw implements Map {
    public c52 e;
    public e52 f;
    public g52 g;

    @Override // java.util.Map
    public final Set entrySet() {
        c52 c52Var = this.e;
        if (c52Var != null) {
            return c52Var;
        }
        c52 c52Var2 = new c52(this, (byte) 0);
        this.e = c52Var2;
        return c52Var2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        e52 e52Var = this.f;
        if (e52Var != null) {
            return e52Var;
        }
        e52 e52Var2 = new e52(this);
        this.f = e52Var2;
        return e52Var2;
    }

    public final boolean m(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean n(Collection collection) {
        int i = this.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.d;
    }

    public final boolean o(Collection collection) {
        int i = this.d;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(h(i2))) {
                j(i2);
            }
        }
        return i != this.d;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.d);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        g52 g52Var = this.g;
        if (g52Var != null) {
            return g52Var;
        }
        g52 g52Var2 = new g52(this);
        this.g = g52Var2;
        return g52Var2;
    }
}
