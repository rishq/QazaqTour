package defpackage;

import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ooc implements ygz {
    public final ygz b;
    public final wic c;
    public final int d;
    public final a e;
    public final ae0 f;
    public final af0 g;

    public ooc(ygz ygzVar, wic wicVar, int i, a aVar, ae0 ae0Var, af0 af0Var) {
        ygzVar.getClass();
        wicVar.getClass();
        ae0Var.getClass();
        af0Var.getClass();
        this.b = ygzVar;
        this.c = wicVar;
        this.d = i;
        this.e = aVar;
        this.f = ae0Var;
        this.g = af0Var;
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        a aVar = this.e;
        if (aVar != null) {
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            this.c.a(new pc0(Long.valueOf(trailRemoteId != null ? trailRemoteId.longValue() : 0L), this.d, aVar, this.g, (of0) null, 48), this.f);
        }
        ygz.H(this.b, mapIdentifier, null, 6);
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        a aVar = this.e;
        if (aVar != null) {
            this.c.c(new pc0(Long.valueOf(y60Var.b), this.d, aVar, this.g, (of0) null, 48));
        }
        this.b.f(y60Var, num, z);
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        wic wicVar = this.c;
        wicVar.getClass();
        ae0 ae0Var = this.f;
        ae0Var.getClass();
        wicVar.a.b(new chz(null, ae0Var, null, null, null, null, null, null, null, cv0.StaticMap, String.valueOf(j), 1703931));
        this.b.k(j);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        long j = y60Var.b;
        wic wicVar = this.c;
        wicVar.getClass();
        ae0 ae0Var = this.f;
        ae0Var.getClass();
        wicVar.a.b(new chz(null, ae0Var, null, null, null, null, null, null, null, cv0.Card, String.valueOf(j), 1703931));
        wicVar.b(new pc0(Long.valueOf(j), this.d, this.e, this.g, of0.Trail, 32));
        this.b.z(y60Var, num, z);
    }
}
