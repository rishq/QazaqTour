package defpackage;

import java.util.List;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ejk {
    public static final List a = iz4.j("mapbox:", "qazaqtour:");

    public static final Boolean a(bah bahVar, String str) {
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar != null) {
            return l9h.d(hahVar);
        }
        return null;
    }

    public static final Integer b(bah bahVar, String str) {
        String strK;
        Double dF;
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar == null || (strK = hahVar.k()) == null || (dF = b.f(strK)) == null) {
            return null;
        }
        return Integer.valueOf((int) dF.doubleValue());
    }

    public static final String c(bah bahVar, String str) {
        k9h k9hVar = (k9h) bahVar.get(str);
        if (k9hVar != null) {
            hah hahVar = k9hVar instanceof hah ? (hah) k9hVar : null;
            if (hahVar != null) {
                if (!hahVar.l()) {
                    hahVar = null;
                }
                if (hahVar != null) {
                    return hahVar.k();
                }
            }
        }
        return null;
    }
}
