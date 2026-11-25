package kotlin.collections;

import defpackage.vei;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static vei a(List list) {
        list.getClass();
        vei veiVar = (vei) list;
        veiVar.p();
        veiVar.d = true;
        return veiVar.c > 0 ? veiVar : vei.f;
    }

    public static vei b() {
        return new vei(0, 1, null);
    }

    public static List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List d(Iterable iterable) {
        iterable.getClass();
        List listI = CollectionsKt___CollectionsKt.I(iterable);
        Collections.shuffle(listI);
        return listI;
    }

    public static List e(ArrayList arrayList, SecureRandom secureRandom) {
        List listI = CollectionsKt___CollectionsKt.I(arrayList);
        Collections.shuffle(listI, secureRandom);
        return listI;
    }
}
