package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dn5 extends yg8 {
    public final Function1 d;
    public final ConcurrentHashMap e = new ConcurrentHashMap();

    public dn5(Function1 function1) {
        this.d = function1;
    }

    public final Object j0(Class cls) {
        cls.getClass();
        ConcurrentHashMap concurrentHashMap = this.e;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.d.invoke(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }
}
