package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class re00 {
    public final r9q a;

    public re00(r9q r9qVar) {
        r9qVar.getClass();
        this.a = r9qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    public final le00 a(ocq ocqVar) {
        ?? arrayList;
        Object fctVar;
        String smoothedElevationPolyline = ocqVar.getSmoothedElevationPolyline();
        if (smoothedElevationPolyline == null) {
            k530.f("smoothedElevationPolyline is a required field");
            return null;
        }
        List locations = ocqVar.getLocations();
        if (locations != null) {
            ArrayList<s9q> arrayListS = CollectionsKt.S(locations);
            arrayList = new ArrayList(jz4.q(10, arrayListS));
            for (s9q s9qVar : arrayListS) {
                this.a.getClass();
                s9qVar.getClass();
                try {
                    ect ectVar = gct.c;
                    fctVar = rzi.W(s9qVar);
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                hzg.W(fctVar);
                arrayList.add((q9q) fctVar);
            }
        } else {
            arrayList = y9a.b;
        }
        return new le00(smoothedElevationPolyline, arrayList);
    }
}
