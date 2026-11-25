package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y5c {
    public static volatile y5c b;
    public static final y5c c = new y5c();
    public final Map a = Collections.EMPTY_MAP;

    public static y5c a() {
        y5c y5cVar;
        y5c y5cVar2 = b;
        if (y5cVar2 != null) {
            return y5cVar2;
        }
        synchronized (y5c.class) {
            try {
                y5cVar = b;
                if (y5cVar == null) {
                    Class cls = u5c.a;
                    y5c y5cVar3 = null;
                    if (cls != null) {
                        try {
                            y5cVar3 = (y5c) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    y5cVar = y5cVar3 != null ? y5cVar3 : c;
                    b = y5cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y5cVar;
    }
}
