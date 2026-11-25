package defpackage;

import android.os.Bundle;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lc0 implements ic0 {
    public static volatile lc0 c;
    public final s0f a;
    public final ConcurrentHashMap b;

    public lc0(s0f s0fVar) {
        cn1.x(s0fVar);
        this.a = s0fVar;
        this.b = new ConcurrentHashMap();
    }

    public final void a(String str, String str2, Bundle bundle) {
        if (u740.d(str) && u740.a(bundle, str2) && u740.c(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            je50 je50Var = (je50) this.a.c;
            je50Var.g(new as50(je50Var, str, str2, bundle, true));
        }
    }

    public final hct b(String str, s39 s39Var) {
        Object m330Var;
        if (u740.d(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                s0f s0fVar = this.a;
                if (zEquals) {
                    m330Var = new m330(s0fVar, s39Var);
                } else if ("clx".equals(str)) {
                    fe20 fe20Var = new fe20();
                    fe20Var.c = s39Var;
                    s0fVar.y(new pp50(fe20Var));
                    m330Var = fe20Var;
                } else {
                    m330Var = null;
                }
                if (m330Var != null) {
                    concurrentHashMap.put(str, m330Var);
                    return new hct((byte) 22);
                }
            }
        }
        return null;
    }
}
