package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q2q extends r2q implements b3q, hm5 {
    public static final q2q h = new q2q(zr00.e, 0);

    @Override // defpackage.r2q, defpackage.b3q
    public final t2q builder() {
        p2q p2qVar = new p2q(this);
        p2qVar.h = this;
        return p2qVar;
    }

    @Override // defpackage.r2q, defpackage.b4, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof bor) {
            return super.containsKey((bor) obj);
        }
        return false;
    }

    @Override // defpackage.b4, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ec20) {
            return super.containsValue((ec20) obj);
        }
        return false;
    }

    @Override // defpackage.r2q, defpackage.b4, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof bor) {
            return (ec20) super.get((bor) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof bor) ? obj2 : (ec20) super.getOrDefault((bor) obj, (ec20) obj2);
    }

    @Override // defpackage.r2q
    /* JADX INFO: renamed from: h */
    public final t2q builder() {
        p2q p2qVar = new p2q(this);
        p2qVar.h = this;
        return p2qVar;
    }

    public final q2q j(bor borVar, ec20 ec20Var) {
        uf3 uf3VarU = this.e.u(borVar.hashCode(), 0, borVar, ec20Var);
        return uf3VarU == null ? this : new q2q((zr00) uf3VarU.c, this.f + (uf3VarU.b ? 1 : 0));
    }
}
