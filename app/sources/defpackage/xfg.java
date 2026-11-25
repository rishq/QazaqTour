package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xfg implements Map, Serializable {
    public transient eqs b;
    public transient fqs c;
    public transient gqs d;

    public static pl1 a(int i) {
        szr.m(i, "expectedSize");
        return new pl1(i);
    }

    public static xfg b(Map map) {
        if ((map instanceof xfg) && !(map instanceof SortedMap)) {
            return (xfg) map;
        }
        Set setEntrySet = map.entrySet();
        pl1 pl1Var = new pl1(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        pl1Var.h(setEntrySet);
        return pl1Var.d(true);
    }

    public static hqs g(Serializable serializable, Object obj, Serializable serializable2, Object obj2) {
        szr.l(serializable, obj);
        szr.l(serializable2, obj2);
        return hqs.k(2, new Object[]{serializable, obj, serializable2, obj2}, null);
    }

    public static hqs h(Class cls, y62 y62Var) {
        szr.l(cls, y62Var);
        return hqs.k(1, new Object[]{cls, y62Var}, null);
    }

    public static hqs i(Class cls, y62 y62Var, Class cls2, y62 y62Var2, Class cls3, y62 y62Var3) {
        szr.l(cls, y62Var);
        szr.l(cls2, y62Var2);
        szr.l(cls3, y62Var3);
        return hqs.k(3, new Object[]{cls, y62Var, cls2, y62Var2, cls3, y62Var3}, null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final cgg entrySet() {
        eqs eqsVar = this.b;
        if (eqsVar != null) {
            return eqsVar;
        }
        hqs hqsVar = (hqs) this;
        eqs eqsVar2 = new eqs(hqsVar, hqsVar.f, hqsVar.g);
        this.b = eqsVar2;
        return eqsVar2;
    }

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
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final cgg keySet() {
        fqs fqsVar = this.c;
        if (fqsVar != null) {
            return fqsVar;
        }
        hqs hqsVar = (hqs) this;
        fqs fqsVar2 = new fqs(hqsVar, new gqs(0, hqsVar.g, hqsVar.f));
        this.c = fqsVar2;
        return fqsVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return swi.u(obj, this);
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
        return rzi.N(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((hqs) this).size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final jfg values() {
        gqs gqsVar = this.d;
        if (gqsVar != null) {
            return gqsVar;
        }
        hqs hqsVar = (hqs) this;
        gqs gqsVar2 = new gqs(1, hqsVar.g, hqsVar.f);
        this.d = gqsVar2;
        return gqsVar2;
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
        return swi.P(this);
    }

    public Object writeReplace() {
        return new wfg(this);
    }
}
