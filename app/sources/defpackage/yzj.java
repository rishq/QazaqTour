package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yzj {
    public static int a(int i, Object obj, Object obj2) {
        vzj vzjVar = (vzj) obj;
        jzj jzjVar = (jzj) obj2;
        int iD = 0;
        if (vzjVar.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : vzjVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            jzjVar.getClass();
            int iH = ls4.h(i);
            int iA = jzj.a(jzjVar.a, key, value);
            iD = coi.d(iA, iA, iH, iD);
        }
        return iD;
    }

    public static vzj b(Object obj, Object obj2) {
        vzj vzjVarC = (vzj) obj;
        vzj vzjVar = (vzj) obj2;
        if (!vzjVar.isEmpty()) {
            if (!vzjVarC.b) {
                vzjVarC = vzjVarC.c();
            }
            vzjVarC.b();
            if (!vzjVar.isEmpty()) {
                vzjVarC.putAll(vzjVar);
            }
        }
        return vzjVarC;
    }
}
