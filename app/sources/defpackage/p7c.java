package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p7c {
    public static void a(String str) {
        String strZ = s39.z("Facebook_Connect_Failed");
        HashMap map = new HashMap();
        String strK = fbu.k("login_type", map, "FACEBOOK", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("failure_type"), str);
        uq50.e0(new s39(strK, map2));
    }

    public static void b(String str, String str2) {
        String strZ = s39.z("Facebook_Connect_Failed");
        HashMap map = new HashMap();
        String strK = fbu.k("login_type", map, "FACEBOOK", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("failure_type"), str);
        uq50.e0(new s39(strK, map2).V("error_text", str2));
    }
}
