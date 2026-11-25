package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nhm {
    public static final nhm a = new nhm();
    public static final LinkedHashMap b;

    static {
        String str;
        wra entries = khm.getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : entries) {
            khm khmVar = (khm) obj;
            khmVar.getClass();
            int i = mhm.a[khmVar.ordinal()];
            if (i == 1) {
                str = "spotty-service";
            } else if (i == 2) {
                str = "wrong-turn";
            } else if (i == 3) {
                str = "trail-conditions";
            } else if (i == 4) {
                str = "nav-free";
            } else {
                k530.a();
                str = null;
            }
            linkedHashMap.put(str, obj);
        }
        b = linkedHashMap;
    }
}
