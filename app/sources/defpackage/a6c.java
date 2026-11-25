package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a6c {
    public static volatile a6c b;
    public static final a6c c = new a6c();
    public final Map a = Collections.EMPTY_MAP;

    public static a6c a() {
        a6c a6cVar;
        snr snrVar = snr.c;
        a6c a6cVar2 = b;
        if (a6cVar2 != null) {
            return a6cVar2;
        }
        synchronized (a6c.class) {
            try {
                a6cVar = b;
                if (a6cVar == null) {
                    Class cls = v5c.a;
                    a6c a6cVar3 = null;
                    if (cls != null) {
                        try {
                            a6cVar3 = (a6c) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    a6cVar = a6cVar3 != null ? a6cVar3 : c;
                    b = a6cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a6cVar;
    }
}
