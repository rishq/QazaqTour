package defpackage;

import com.qazaqtour.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface tbb {
    static void a(tbb tbbVar, Filter filter, int i) {
        boolean z = (i & 2) == 0;
        boolean z2 = (i & 4) == 0;
        dab dabVar = (dab) tbbVar;
        dabVar.getClass();
        filter.getClass();
        y.e("ExploreFilterProvider", "Emitting new filter");
        dabVar.b.g(new sbb(filter, z, z2, 8));
    }
}
