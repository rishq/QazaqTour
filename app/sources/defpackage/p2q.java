package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p2q extends t2q {
    public q2q h;

    @Override // defpackage.t2q, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof bor) {
            return super.containsKey((bor) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ec20) {
            return super.containsValue((ec20) obj);
        }
        return false;
    }

    @Override // defpackage.t2q, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.t2q
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final q2q h() {
        zr00 zr00Var = this.d;
        q2q q2qVar = this.h;
        if (zr00Var != q2qVar.e) {
            this.c = new c56((byte) 17);
            q2qVar = new q2q(this.d, this.g);
        }
        this.h = q2qVar;
        return q2qVar;
    }

    @Override // defpackage.t2q, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof bor) {
            return (ec20) super.remove((bor) obj);
        }
        return null;
    }
}
