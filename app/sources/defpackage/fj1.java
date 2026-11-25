package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fj1 {
    public final Function1 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public fj1(Function1 function1) {
        this.a = function1;
    }

    public static ttg a(String str, String str2, String str3) {
        str.getClass();
        Map linkedHashMap = new LinkedHashMap();
        if ((2 & 4) != 0) {
            linkedHashMap = new ConcurrentHashMap();
        }
        return new ttg(str, str2, str3, sjk.m(linkedHashMap));
    }

    public final Object b(ttg ttgVar) {
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(ttgVar);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.a.invoke(ttgVar);
        concurrentHashMap.put(ttgVar, objInvoke);
        return objInvoke;
    }
}
