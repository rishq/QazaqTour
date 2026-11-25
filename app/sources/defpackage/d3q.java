package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d3q extends y4 implements Collection, ffh {
    public c3q b;
    public Object c;
    public Object d;
    public final t2q e;

    public d3q(c3q c3qVar) {
        this.b = c3qVar;
        this.c = c3qVar.c;
        this.d = c3qVar.d;
        this.e = c3qVar.e.builder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        t2q t2qVar = this.e;
        if (t2qVar.containsKey(obj)) {
            return false;
        }
        if (isEmpty()) {
            this.c = obj;
            this.d = obj;
            t2qVar.put(obj, new fei());
            return true;
        }
        V v = t2qVar.get(this.d);
        v.getClass();
        t2qVar.put(this.d, new fei(((fei) v).a, obj));
        t2qVar.put(obj, new fei(this.d));
        this.d = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.e.clear();
        jy9 jy9Var = jy9.u;
        this.c = jy9Var;
        this.d = jy9Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // defpackage.y4
    public final int d() {
        return this.e.c();
    }

    public final c3q f() {
        r2q r2qVarH = this.e.h();
        c3q c3qVar = this.b;
        if (r2qVarH != c3qVar.e) {
            c3qVar = new c3q(this.c, this.d, r2qVarH);
        }
        this.b = c3qVar;
        return c3qVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e3q(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        t2q t2qVar = this.e;
        fei feiVar = (fei) t2qVar.remove(obj);
        if (feiVar == null) {
            return false;
        }
        Object obj2 = feiVar.b;
        Object obj3 = feiVar.a;
        jy9 jy9Var = jy9.u;
        if (obj3 != jy9Var) {
            V v = t2qVar.get(obj3);
            v.getClass();
            t2qVar.put(obj3, new fei(((fei) v).a, obj2));
        } else {
            this.c = obj2;
        }
        if (obj2 == jy9Var) {
            this.d = obj3;
            return true;
        }
        V v2 = t2qVar.get(obj2);
        v2.getClass();
        t2qVar.put(obj2, new fei(obj3, ((fei) v2).b));
        return true;
    }
}
