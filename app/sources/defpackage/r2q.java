package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class r2q extends b4 implements b3q {
    public static final r2q g = new r2q(zr00.e, 0);
    public final zr00 e;
    public final int f;

    public r2q(zr00 zr00Var, int i) {
        this.e = zr00Var;
        this.f = i;
    }

    @Override // defpackage.b4
    public final Set a() {
        return new x2q(this);
    }

    @Override // defpackage.b4
    public final Set b() {
        return new z2q(this);
    }

    @Override // defpackage.b4
    public final int c() {
        return this.f;
    }

    @Override // defpackage.b4, java.util.Map
    public boolean containsKey(Object obj) {
        return this.e.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.b4
    public final Collection e() {
        return new a4(this, (byte) 1);
    }

    @Override // defpackage.b4, java.util.Map
    public Object get(Object obj) {
        return this.e.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.b3q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public t2q builder() {
        return new t2q(this);
    }

    public final r2q i(Object obj, fei feiVar) {
        uf3 uf3VarU = this.e.u(obj != null ? obj.hashCode() : 0, 0, obj, feiVar);
        return uf3VarU == null ? this : new r2q((zr00) uf3VarU.c, this.f + (uf3VarU.b ? 1 : 0));
    }
}
