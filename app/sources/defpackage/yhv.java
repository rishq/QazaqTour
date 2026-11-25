package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class yhv {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static final void a(log logVar, whv whvVar) {
        v52 v52VarB = logVar.b();
        int iA = rjk.a(jz4.q(10, whvVar));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = whvVar.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((liv) entry.getKey()).a, entry.getValue());
        }
        v52VarB.c(linkedHashMap, "properties");
    }

    public static final o7l b(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new no4(function1));
    }

    public static final o7l c(o7l o7lVar, boolean z, Function1 function1) {
        return o7lVar.d(new pp1(function1, z));
    }
}
