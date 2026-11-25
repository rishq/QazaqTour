package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ppa extends x3b {
    public static final ppa h;
    public static final wra i;

    static {
        opa opaVar = opa.Server;
        nn3 nn3Var = nn3.Prod;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        nn3Var.getClass();
        opaVar.getClass();
        linkedHashMap.put(nn3Var, opaVar);
        Unit unit = Unit.a;
        h = new ppa("mock-entitlements", opaVar, new x5b(linkedHashMap), l5b.d, null, 98);
        i = opa.getEntries();
    }

    @Override // defpackage.x3b
    public final List b() {
        return i;
    }
}
