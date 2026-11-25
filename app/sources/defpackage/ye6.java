package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ye6 implements prj {
    public final qzi a;
    public final prj b;
    public final qj2 c;
    public final zz9 d;

    public ye6(qzi qziVar, prj prjVar, qj2 qj2Var, zz9 zz9Var) {
        zz9Var.getClass();
        this.a = qziVar;
        this.b = prjVar;
        this.c = qj2Var;
        this.d = zz9Var;
    }

    @Override // defpackage.prj
    public final void a(long j) {
        this.b.a(j);
    }

    @Override // defpackage.prj
    public final void b(MapIdentifier mapIdentifier, String str) {
        String str2;
        r020.b listItemType = t020.toListItemType(str);
        Long mapRemoteId = mapIdentifier.getMapRemoteId();
        long jLongValue = mapRemoteId != null ? mapRemoteId.longValue() : 0L;
        nl0 nl0Var = ol0.Companion;
        listItemType.getClass();
        int i = cz0.d[listItemType.ordinal()];
        if (i == 1) {
            str2 = "cloned";
        } else if (i == 2) {
            str2 = ggz.ACTIVITY;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            str2 = "trail";
        }
        nl0Var.getClass();
        this.c.d(this.a, jLongValue, nl0.a(str2), kl0.SavedMap);
        this.b.b(mapIdentifier, str);
    }

    @Override // defpackage.prj
    public final void c(yrj yrjVar, boolean z, ae0 ae0Var) {
        ae0Var.getClass();
        this.b.c(yrjVar, z, qj2.a(this.a));
    }

    @Override // defpackage.prj
    public final void d(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        this.c.c(this.a, mapIdentifier.getMapRemoteId(), this.d, null, mapIdentifier.getMapRemoteId());
        this.b.d(mapIdentifier);
    }

    @Override // defpackage.prj
    public final void e(yrj yrjVar, Long l) {
        this.b.e(yrjVar, l);
    }

    @Override // defpackage.prj
    public final void g(yrj yrjVar) {
        this.b.g(yrjVar);
    }
}
