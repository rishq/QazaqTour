package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pf40 implements uq30 {
    public boolean a = false;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ pq30 c;
    public final /* synthetic */ HashMap d;
    public final /* synthetic */ Map e;

    public pf40(boolean z, pq30 pq30Var, HashMap map, Map map2) {
        this.b = z;
        this.c = pq30Var;
        this.d = map;
        this.e = map2;
    }

    @Override // defpackage.uq30
    public final void x(boolean z) {
        if (this.a) {
            return;
        }
        pq30 pq30Var = this.c;
        if (z && this.b) {
            ((o450) pq30Var).p0();
        }
        this.a = true;
        String str = (String) this.e.get("event_id");
        Boolean boolValueOf = Boolean.valueOf(z);
        HashMap map = this.d;
        map.put(str, boolValueOf);
        ((ch40) pq30Var).c("openIntentAsync", map);
    }

    @Override // defpackage.uq30
    public final void w(int i) {
    }
}
