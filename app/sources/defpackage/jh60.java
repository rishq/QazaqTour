package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jh60 {
    public static volatile jh60 b;
    public static final jh60 c = new jh60();
    public final Map a = Collections.EMPTY_MAP;

    public static jh60 a() {
        si60 si60Var = si60.c;
        return c;
    }

    public static jh60 b() {
        jh60 jh60Var = b;
        if (jh60Var != null) {
            return jh60Var;
        }
        synchronized (jh60.class) {
            try {
                jh60 jh60Var2 = b;
                if (jh60Var2 != null) {
                    return jh60Var2;
                }
                si60 si60Var = si60.c;
                jh60 jh60VarC = nh60.C();
                b = jh60VarC;
                return jh60VarC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
