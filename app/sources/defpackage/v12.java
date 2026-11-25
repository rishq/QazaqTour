package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v12 implements two {
    public final u8h b;

    public v12(u8h u8hVar, byte b) {
        u8hVar.getClass();
        switch (b) {
            case 1:
                this.b = u8hVar;
                break;
            default:
                this.b = u8hVar;
                break;
        }
    }

    public static String b(k9h k9hVar) {
        bah bahVar = k9hVar instanceof bah ? (bah) k9hVar : null;
        k9h k9hVar2 = bahVar != null ? (k9h) bahVar.get("sectionType") : null;
        hah hahVar = k9hVar2 instanceof hah ? (hah) k9hVar2 : null;
        if (hahVar == null) {
            return "absent";
        }
        cmg cmgVar = l9h.a;
        String strK = hahVar instanceof y9h ? null : hahVar.k();
        return strK == null ? "absent" : strK;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x001e A[SYNTHETIC] */
    public ArrayList a(lvw lvwVar, List list) {
        Object fctVar;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        Throwable thB = null;
        while (it.hasNext()) {
            k9h k9hVar = (k9h) it.next();
            try {
                ect ectVar = gct.c;
                try {
                    u8h u8hVar = this.b;
                    u8hVar.getClass();
                    fctVar = (rxo) u8hVar.a(rxo.Companion.serializer(), k9hVar);
                } catch (Throwable th) {
                    th = th;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            rxo rxoVar = (rxo) (fctVar instanceof fct ? null : fctVar);
            if (rxoVar == null) {
                arrayList.add(b(k9hVar));
                if (thB == null) {
                    thB = gct.b(fctVar);
                }
            } else {
                if (rxoVar instanceof qxo) {
                    arrayList2.add(b(k9hVar));
                }
                if (rxoVar != null) {
                    arrayList3.add(rxoVar);
                }
            }
            rxoVar = null;
            if (rxoVar != null) {
                arrayList3.add(rxoVar);
            }
        }
        kvw kvwVar = lvwVar.d;
        if (!arrayList.isEmpty()) {
            lvwVar.g(Integer.valueOf(arrayList.size()), "page_ui_malformed_sections");
            tfj.k(kvwVar, "PageUi", "Dropped " + arrayList.size() + " malformed section(s): " + CollectionsKt.M0(CollectionsKt.P0(arrayList)), thB, null, null, 24);
        }
        if (!arrayList2.isEmpty()) {
            lvwVar.g(Integer.valueOf(arrayList2.size()), "page_ui_unmodelled_sections");
            tfj.h(kvwVar, "PageUi", "Dropped " + arrayList2.size() + " unmodelled section(s): " + CollectionsKt.M0(CollectionsKt.P0(arrayList2)), null, null, null, 28);
        }
        return arrayList3;
    }
}
