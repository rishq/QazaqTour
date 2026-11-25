package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface two {
    static void B(lvw lvwVar, int i, int i2) {
        if (i == 0) {
            return;
        }
        lvwVar.g(Integer.valueOf(i), "page_ui_dropped_trails");
        tfj.h(lvwVar.d, "PageUi", fbu.e(i, i2, "Dropped ", " of ", " trail(s)"), null, null, null, 28);
    }

    static void G(lvw lvwVar, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strA = tos.a.b(((rxo) it.next()).getClass()).A();
            if (strA == null) {
                strA = "unknown";
            }
            arrayList2.add(strA);
        }
        List listA0 = CollectionsKt.A0(CollectionsKt.M0(CollectionsKt.P0(arrayList2)));
        lvwVar.g(Integer.valueOf(arrayList.size()), "page_ui_unmapped_sections");
        tfj.h(lvwVar.d, "PageUi", "Dropped " + arrayList.size() + " unmapped section(s): " + listA0, null, null, null, 28);
    }
}
