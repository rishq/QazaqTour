package defpackage;

import java.io.Closeable;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p740 implements Closeable {
    public static final p740 c = new p740();
    public final /* synthetic */ byte b = 0;

    public /* synthetic */ p740() {
    }

    public static HashMap c(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            String str = entry.getValue().get(0);
            if ("Content-Encoding".equalsIgnoreCase(key)) {
                map.put("Content-Encoding", str);
            } else {
                map.put(key, str);
            }
        }
        return map;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.b;
    }

    public p740(vo5 vo5Var) {
    }

    private final void a() {
    }

    private final void b() {
    }
}
