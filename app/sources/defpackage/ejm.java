package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ejm extends x3b {
    public static final ejm h;

    static {
        fjm fjmVar = fjm.CONTROL;
        nn3 nn3Var = nn3.Prod;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        nn3Var.getClass();
        fjmVar.getClass();
        linkedHashMap.put(nn3Var, fjmVar);
        Unit unit = Unit.a;
        h = new ejm("android-trex-rm-poi-navigator-drawer", fjmVar, new x5b(linkedHashMap), new n5b(m5b.Remote), "Navigator POI Drawer", 34);
    }

    @Override // defpackage.x3b
    public final List b() {
        return CollectionsKt.M0(fjm.getEntries());
    }
}
