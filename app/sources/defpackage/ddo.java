package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ddo extends x3b {
    public static final ddo h;

    static {
        feo feoVar = feo.CONTROL;
        nn3 nn3Var = nn3.Dev;
        nn3 nn3Var2 = nn3.QA;
        nn3 nn3Var3 = nn3.QAProd;
        nn3 nn3Var4 = nn3.Staging;
        nn3 nn3Var5 = nn3.StagingProd;
        nn3 nn3Var6 = nn3.Prod;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        nn3Var.getClass();
        feoVar.getClass();
        linkedHashMap.put(nn3Var, feoVar);
        nn3Var2.getClass();
        linkedHashMap.put(nn3Var2, feoVar);
        nn3Var3.getClass();
        linkedHashMap.put(nn3Var3, feoVar);
        nn3Var6.getClass();
        linkedHashMap.put(nn3Var6, feoVar);
        nn3Var4.getClass();
        linkedHashMap.put(nn3Var4, feoVar);
        nn3Var5.getClass();
        linkedHashMap.put(nn3Var5, feoVar);
        Unit unit = Unit.a;
        h = new ddo("android-tres-rm-outdoor-lens", feoVar, new x5b(linkedHashMap), new n5b(m5b.Remote), "Outdoor Lens", 34);
    }

    @Override // defpackage.x3b
    public final List b() {
        return CollectionsKt.M0(feo.getEntries());
    }
}
