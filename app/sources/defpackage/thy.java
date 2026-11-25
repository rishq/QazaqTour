package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface thy {
    static String H(String... strArr) {
        vei veiVarB = a.b();
        for (String str : strArr) {
            if (str != null) {
                String strS0 = StringsKt.s0(sdx.J(30, new Regex("\\s+").replace(new Regex("[^a-zA-Z0-9\\s_]").replace(str, ""), "_")), '_');
                strS0.getClass();
                if (!StringsKt.T(strS0)) {
                    veiVarB.add(strS0);
                }
            }
        }
        vei veiVarA = a.a(veiVarB);
        veiVarA.getClass();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = veiVarA.listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                break;
            }
            Object next = ueiVar.next();
            if (!StringsKt.T((String) next)) {
                arrayList.add(next);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList, "__", null, null, null, 62);
        return StringsKt.T(strB0) ? "default" : strB0;
    }

    String G();

    String getName();
}
