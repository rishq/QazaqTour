package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class luv {
    public static ptv a(Set set) {
        set.getClass();
        ptv ptvVar = (ptv) set;
        bqj bqjVar = ptvVar.b;
        bqjVar.b();
        return bqjVar.j > 0 ? ptvVar : ptv.d;
    }

    public static Set b(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }
}
