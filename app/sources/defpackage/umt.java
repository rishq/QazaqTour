package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class umt implements iyo {
    public final /* synthetic */ pjt b;
    public final /* synthetic */ l8i c;
    public final /* synthetic */ tmt d;

    public umt(pjt pjtVar, l8i l8iVar, tmt tmtVar) {
        this.b = pjtVar;
        this.c = l8iVar;
        this.d = tmtVar;
    }

    @Override // defpackage.iyo
    public final u7f C(Object obj) {
        emt emtVar = (emt) obj;
        emtVar.getClass();
        long j = emtVar.a.a;
        l8i l8iVar = this.c;
        tmt tmtVar = this.d;
        return new u420(j, emtVar, this.b, l8iVar, tmtVar, tmtVar);
    }

    @Override // defpackage.iyo
    public final Object s(u7f u7fVar, Object obj) {
        emt emtVar = (emt) obj;
        emtVar.getClass();
        if (!(u7fVar instanceof u420)) {
            return null;
        }
        ((u420) u7fVar).e = emtVar;
        return Unit.a;
    }
}
