package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c3q extends u5 implements dgg, Collection, efh {
    public static final c3q f;
    public final Object c;
    public final Object d;
    public final r2q e;

    static {
        jy9 jy9Var = jy9.u;
        f = new c3q(jy9Var, jy9Var, r2q.g);
    }

    public c3q(Object obj, Object obj2, r2q r2qVar) {
        this.c = obj;
        this.d = obj2;
        this.e = r2qVar;
    }

    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // defpackage.x1
    public final int d() {
        return this.e.c();
    }

    public final c3q f(Object obj) {
        r2q r2qVar = this.e;
        if (r2qVar.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new c3q(obj, obj, r2qVar.i(obj, new fei()));
        }
        Object obj2 = this.d;
        Object obj3 = r2qVar.get(obj2);
        obj3.getClass();
        return new c3q(this.c, obj, r2qVar.i(obj2, new fei(((fei) obj3).a, obj)).i(obj, new fei(obj2)));
    }

    @Override // defpackage.u5, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new chl(this.c, this.e);
    }

    public final c3q k(Object obj) {
        r2q r2qVarI = this.e;
        fei feiVar = (fei) r2qVarI.get(obj);
        if (feiVar == null) {
            return this;
        }
        Object obj2 = feiVar.a;
        Object obj3 = feiVar.b;
        zr00 zr00Var = r2qVarI.e;
        zr00 zr00VarV = zr00Var.v(obj != null ? obj.hashCode() : 0, 0, obj);
        if (zr00Var != zr00VarV) {
            r2qVarI = zr00VarV == null ? r2q.g : new r2q(zr00VarV, r2qVarI.f - 1);
        }
        jy9 jy9Var = jy9.u;
        if (obj2 != jy9Var) {
            Object obj4 = r2qVarI.get(obj2);
            obj4.getClass();
            r2qVarI = r2qVarI.i(obj2, new fei(((fei) obj4).a, obj3));
        }
        if (obj3 != jy9Var) {
            Object obj5 = r2qVarI.get(obj3);
            obj5.getClass();
            r2qVarI = r2qVarI.i(obj3, new fei(obj2, ((fei) obj5).b));
        }
        Object obj6 = obj2 != jy9Var ? this.c : obj3;
        if (obj3 != jy9Var) {
            obj2 = this.d;
        }
        return new c3q(obj6, obj2, r2qVarI);
    }
}
