package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ulc implements prj {
    public final prj a;
    public final wic b;
    public final int c;
    public final a d;
    public final ae0 e;
    public final af0 f;

    public ulc(prj prjVar, wic wicVar, int i, a aVar, ae0 ae0Var, af0 af0Var) {
        prjVar.getClass();
        wicVar.getClass();
        ae0Var.getClass();
        af0Var.getClass();
        this.a = prjVar;
        this.b = wicVar;
        this.c = i;
        this.d = aVar;
        this.e = ae0Var;
        this.f = af0Var;
    }

    @Override // defpackage.prj
    public final void a(long j) {
        this.a.a(j);
    }

    @Override // defpackage.prj
    public final void b(MapIdentifier mapIdentifier, String str) {
        a aVar = this.d;
        if (aVar != null) {
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            this.b.c(new pc0(Long.valueOf(mapRemoteId != null ? mapRemoteId.longValue() : 0L), this.c, aVar, this.f, (of0) null, 48));
        }
        this.a.b(mapIdentifier, str);
    }

    @Override // defpackage.prj
    public final void c(yrj yrjVar, boolean z, ae0 ae0Var) {
        ae0Var.getClass();
        this.a.c(yrjVar, z, this.e);
        long j = yrjVar.a;
        this.b.b(new pc0(Long.valueOf(j), this.c, this.d, this.f, of0.Activity, 32));
    }

    @Override // defpackage.prj
    public final void d(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        a aVar = this.d;
        if (aVar != null) {
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            this.b.a(new pc0(Long.valueOf(mapRemoteId != null ? mapRemoteId.longValue() : 0L), this.c, aVar, this.f, (of0) null, 48), this.e);
        }
        this.a.d(mapIdentifier);
    }

    @Override // defpackage.prj
    public final void e(yrj yrjVar, Long l) {
        this.a.e(yrjVar, l);
    }

    @Override // defpackage.prj
    public final void g(yrj yrjVar) {
        this.a.g(yrjVar);
    }
}
