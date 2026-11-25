package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.util.FileSize;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zn40 implements Map, Serializable {
    public transient hs40 b;
    public transient ws40 c;
    public transient mt40 d;

    public abstract mt40 a();

    public abstract hs40 b();

    public abstract ws40 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        mt40 mt40VarA = this.d;
        if (mt40VarA == null) {
            mt40VarA = a();
            this.d = mt40VarA;
        }
        return mt40VarA.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        hs40 hs40Var = this.b;
        if (hs40Var != null) {
            return hs40Var;
        }
        hs40 hs40VarB = b();
        this.b = hs40VarB;
        return hs40VarB;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        hs40 hs40VarB = this.b;
        if (hs40VarB == null) {
            hs40VarB = b();
            this.b = hs40VarB;
        }
        Iterator it = hs40VarB.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((xt40) this).size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        ws40 ws40Var = this.c;
        if (ws40Var != null) {
            return ws40Var;
        }
        ws40 ws40VarC = c();
        this.c = ws40VarC;
        return ws40VarC;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = ((xt40) this).size();
        if (size < 0) {
            k530.l(fbu.f(size, "size cannot be negative but was: "));
            return null;
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, FileSize.GB_COEFFICIENT));
        sb.append(CoreConstants.CURLY_LEFT);
        boolean z = true;
        for (Map.Entry entry : (hs40) entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        mt40 mt40Var = this.d;
        if (mt40Var != null) {
            return mt40Var;
        }
        mt40 mt40VarA = a();
        this.d = mt40VarA;
        return mt40VarA;
    }
}
