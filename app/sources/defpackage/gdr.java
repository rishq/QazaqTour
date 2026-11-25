package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gdr {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final JSONObject a(String str) {
        str.getClass();
        return (JSONObject) a.get(str);
    }
}
