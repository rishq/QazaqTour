package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c5e {
    public static final c5e b = new c5e(iz4.j(w4e.d, z4e.d, x4e.d, y4e.d));
    public final LinkedHashMap a;

    public c5e(List list) {
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            evd evdVar = ((a5e) obj).a;
            Object arrayList = linkedHashMap.get(evdVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(evdVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.a = linkedHashMap;
    }

    public final b5e a(evd evdVar, String str) {
        Integer numValueOf;
        evdVar.getClass();
        str.getClass();
        List<a5e> list = (List) this.a.get(evdVar);
        if (list == null) {
            return null;
        }
        for (a5e a5eVar : list) {
            int i = 0;
            if (c.t(str, a5eVar.b, false)) {
                String strSubstring = str.substring(a5eVar.b.length());
                if (strSubstring.length() == 0) {
                    numValueOf = null;
                    break;
                }
                int length = strSubstring.length();
                int i2 = 0;
                while (true) {
                    if (i >= length) {
                        numValueOf = Integer.valueOf(i2);
                        break;
                    }
                    int iCharAt = strSubstring.charAt(i) - '0';
                    if (iCharAt < 0 || iCharAt >= 10) {
                        numValueOf = null;
                        break;
                    }
                    i2 = (i2 * 10) + iCharAt;
                    i++;
                }
                if (numValueOf != null) {
                    return new b5e(a5eVar, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
