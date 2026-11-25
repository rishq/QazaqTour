package defpackage;

import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class pr5 {
    public static volatile e2 a;

    static {
        ecw ecwVar = qr5.a;
        Properties properties = System.getProperties();
        Properties properties2 = new Properties();
        synchronized (properties) {
            try {
                for (Map.Entry entry : properties.entrySet()) {
                    if (!entry.getKey().toString().startsWith("java.version.")) {
                        properties2.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        lp3 lp3VarU = new lp3((et5) null, (String) null, true, (y1e) null, (ClassLoader) null).u("system properties");
        t0b t0bVar = yop.d;
        a = new uop(properties2, lp3VarU).g();
    }
}
