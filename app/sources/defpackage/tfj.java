package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface tfj {
    static void b(tfj tfjVar, String str, String str2, Set set, int i) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        if ((i & 8) != 0) {
            set = jaa.b;
        }
        tfjVar.l(str, str2, aaaVar, set);
    }

    static void c(tfj tfjVar, String str, String str2, Set set, int i) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        if ((i & 8) != 0) {
            set = jaa.b;
        }
        tfjVar.d(str, str2, aaaVar, set);
    }

    static void h(tfj tfjVar, String str, String str2, Throwable th, Map map, Set set, int i) {
        if ((i & 4) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 8) != 0) {
            map = aaa.b;
            map.getClass();
        }
        Map map2 = map;
        if ((i & 16) != 0) {
            set = jaa.b;
        }
        tfjVar.f(str, str2, th2, map2, set);
    }

    static void i(tfj tfjVar, String str, String str2, Set set, int i) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        if ((i & 8) != 0) {
            set = jaa.b;
        }
        tfjVar.a(str, str2, aaaVar, set);
    }

    static void j(tfj tfjVar, qfj qfjVar, String str, String str2, Throwable th, Map map, Set set, int i) {
        if ((i & 8) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 16) != 0) {
            map = aaa.b;
            map.getClass();
        }
        Map map2 = map;
        if ((i & 32) != 0) {
            set = jaa.b;
        }
        tfjVar.m(qfjVar, str, str2, th2, map2, set);
    }

    static void k(tfj tfjVar, String str, String str2, Throwable th, Map map, Set set, int i) {
        if ((i & 4) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 8) != 0) {
            map = aaa.b;
            map.getClass();
        }
        Map map2 = map;
        if ((i & 16) != 0) {
            set = jaa.b;
        }
        tfjVar.e(str, str2, th2, map2, set);
    }

    void a(String str, String str2, Map map, Set set);

    void d(String str, String str2, Map map, Set set);

    void e(String str, String str2, Throwable th, Map map, Set set);

    void f(String str, String str2, Throwable th, Map map, Set set);

    void g(String str, String str2, Set set);

    void l(String str, String str2, Map map, Set set);

    default void m(qfj qfjVar, String str, String str2, Throwable th, Map map, Set set) {
        qfjVar.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        set.getClass();
        switch (rfj.a[qfjVar.ordinal()]) {
            case 1:
                d(str, str2, map, set);
                break;
            case 2:
                a(str, str2, map, set);
                break;
            case 3:
                g(str, str2, set);
                break;
            case 4:
                l(str, str2, map, set);
                break;
            case 5:
                f(str, str2, th, map, set);
                break;
            case 6:
                e(str, str2, th, map, set);
                break;
            default:
                k530.a();
                break;
        }
    }
}
