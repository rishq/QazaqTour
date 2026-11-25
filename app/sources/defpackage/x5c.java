package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x5c {
    public static volatile x5c b;
    public static final x5c c = new x5c();
    public final Map a = Collections.EMPTY_MAP;

    public static x5c a() {
        x5c x5cVar;
        x5c x5cVar2 = b;
        if (x5cVar2 != null) {
            return x5cVar2;
        }
        synchronized (x5c.class) {
            try {
                x5cVar = b;
                if (x5cVar == null) {
                    Class cls = t5c.a;
                    x5c x5cVar3 = null;
                    if (cls != null) {
                        try {
                            x5cVar3 = (x5c) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    x5cVar = x5cVar3 != null ? x5cVar3 : c;
                    b = x5cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return x5cVar;
    }
}
