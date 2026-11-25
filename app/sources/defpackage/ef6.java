package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ef6 implements ygz {
    public final qzi b;
    public final g23 c;
    public final qj2 d;

    public ef6(qzi qziVar, g23 g23Var, qj2 qj2Var) {
        this.b = qziVar;
        this.c = g23Var;
        this.d = qj2Var;
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        this.d.c(this.b, mapIdentifier.getTrailRemoteId(), zz9.MAP_TYPE_TRAIL, q6pVar, mapIdentifier.getMapRemoteId());
        ygz.H(this.c, mapIdentifier, null, 6);
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        this.d.d(this.b, y60Var.b, ol0.Trail, kl0.SavedMap);
        this.c.f(y60Var, num, z);
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        this.d.a.b(new chz(null, qj2.a(this.b), null, null, null, null, null, null, null, cv0.StaticMap, String.valueOf(j), 1703931));
        this.c.k(j);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        long j = y60Var.b;
        this.d.a.b(new chz(null, qj2.a(this.b), null, null, null, null, null, null, null, cv0.Card, String.valueOf(j), 1703931));
        this.c.z(y60Var, num, z);
    }
}
