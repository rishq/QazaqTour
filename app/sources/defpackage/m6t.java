package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m6t {
    public n5g a;
    public t6t d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public lb1 c = new lb1((byte) 4);

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.c.d(str, str2);
    }

    public final n6t b() {
        Map mapUnmodifiableMap;
        n5g n5gVar = this.a;
        if (n5gVar == null) {
            k530.f("url == null");
            return null;
        }
        String str = this.b;
        vkf vkfVarK = this.c.k();
        t6t t6tVar = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = ua20.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = aaa.b;
            mapUnmodifiableMap.getClass();
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new n6t(n5gVar, str, vkfVarK, t6tVar, mapUnmodifiableMap);
    }

    public final void c(at3 at3Var) {
        at3Var.getClass();
        String string = at3Var.toString();
        if (string.length() == 0) {
            this.c.o("Cache-Control");
        } else {
            e("Cache-Control", string);
        }
    }

    public final void d() {
        f("GET", null);
    }

    public final void e(String str, String str2) {
        str.getClass();
        str2.getClass();
        lb1 lb1Var = this.c;
        lb1Var.getClass();
        vbh.l(str);
        vbh.n(str2, str);
        lb1Var.o(str);
        lb1Var.f(str, str2);
    }

    public final void f(String str, t6t t6tVar) {
        str.getClass();
        if (str.length() <= 0) {
            k530.l("method.isEmpty() == true");
            return;
        }
        if (t6tVar == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                wg3.l(d6e.B("method ", str, " must have a request body."));
                return;
            }
        } else if (!o41.P(str)) {
            wg3.l(d6e.B("method ", str, " must not have a request body."));
            return;
        }
        this.b = str;
        this.d = t6tVar;
    }

    public final void g(Class cls, Object obj) {
        cls.getClass();
        LinkedHashMap linkedHashMap = this.e;
        if (obj == null) {
            linkedHashMap.remove(cls);
            return;
        }
        if (linkedHashMap.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = this.e;
        Object objCast = cls.cast(obj);
        objCast.getClass();
        linkedHashMap2.put(cls, objCast);
    }

    public final void h(String str) {
        str.getClass();
        if (c.t(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (c.t(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        m5g m5gVar = new m5g();
        m5gVar.f(null, str);
        this.a = m5gVar.c();
    }
}
