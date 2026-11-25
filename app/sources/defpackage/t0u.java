package defpackage;

import java.util.LinkedHashMap;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t0u extends al6 {
    public final egh u;
    public final LinkedHashMap v;
    public final xzo w;
    public final LinkedHashMap x;
    public int y;

    public t0u(egh eghVar, LinkedHashMap linkedHashMap) {
        super((byte) 6);
        this.u = eghVar;
        this.v = linkedHashMap;
        this.w = env.a;
        this.x = new LinkedHashMap();
        this.y = -1;
    }

    @Override // defpackage.taa
    public final xzo c() {
        return this.w;
    }

    public final void c1(Object obj) {
        String strF = this.u.getDescriptor().f(this.y);
        yol yolVar = (yol) this.v.get(strF);
        if (yolVar != null) {
            this.x.put(strF, yolVar instanceof gz4 ? ((gz4) yolVar).k(obj) : a.c(yolVar.h(obj)));
        } else {
            k530.d(d6e.B("Cannot find NavType for argument ", strF, ". Please provide NavType through typeMap."));
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final taa i(emv emvVar) {
        emvVar.getClass();
        if (zfj.N(emvVar)) {
            this.y = 0;
        }
        return this;
    }

    @Override // defpackage.al6
    public final void l0(emv emvVar, int i) {
        emvVar.getClass();
        this.y = i;
    }

    @Override // defpackage.al6
    public final void m0(Object obj) {
        obj.getClass();
        c1(obj);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void u() {
        c1(null);
    }

    @Override // defpackage.taa
    public final void v(egh eghVar, Object obj) {
        eghVar.getClass();
        c1(obj);
    }
}
