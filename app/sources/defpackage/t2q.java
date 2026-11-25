package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class t2q extends x4 implements Map, ifh {
    public r2q b;
    public c56 c = new c56(17);
    public zr00 d;
    public Object e;
    public int f;
    public int g;

    public t2q(r2q r2qVar) {
        this.b = r2qVar;
        this.d = r2qVar.e;
        this.g = r2qVar.f;
    }

    @Override // defpackage.x4
    public final Set a() {
        return new v2q(this, (byte) 0);
    }

    @Override // defpackage.x4
    public final Set b() {
        return new v2q(this, (byte) 1);
    }

    @Override // defpackage.x4
    public final int c() {
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.d = zr00.e;
        i(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.x4
    public final Collection e() {
        return new dqj(this, (byte) 1);
    }

    /* JADX INFO: renamed from: g */
    public r2q h() {
        zr00 zr00Var = this.d;
        r2q r2qVar = this.b;
        if (zr00Var != r2qVar.e) {
            this.c = new c56((byte) 17);
            r2qVar = new r2q(this.d, this.g);
        }
        this.b = r2qVar;
        return r2qVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public /* bridge */ b3q h() {
        return h();
    }

    public final void i(int i) {
        this.g = i;
        this.f++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.e = null;
        this.d = this.d.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        r2q r2qVarH = null;
        r2q r2qVar = map instanceof r2q ? (r2q) map : null;
        if (r2qVar == null) {
            t2q t2qVar = map instanceof t2q ? (t2q) map : null;
            if (t2qVar != null) {
                r2qVarH = t2qVar.h();
            }
        } else {
            r2qVarH = r2qVar;
        }
        if (r2qVarH == null) {
            super.putAll(map);
            return;
        }
        zv8 zv8Var = new zv8();
        zv8Var.a = 0;
        int i = this.g;
        this.d = this.d.m(r2qVarH.e, 0, zv8Var, this);
        int i2 = (r2qVarH.f + i) - zv8Var.a;
        if (i != i2) {
            i(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.g;
        zr00 zr00VarO = this.d.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (zr00VarO == null) {
            zr00VarO = zr00.e;
        }
        this.d = zr00VarO;
        return i != this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.e = null;
        zr00 zr00VarN = this.d.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (zr00VarN == null) {
            zr00VarN = zr00.e;
        }
        this.d = zr00VarN;
        return this.e;
    }
}
