package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p7o {
    public final ozq a;

    public p7o(ozq ozqVar) {
        ozqVar.getClass();
        this.a = ozqVar;
    }

    public final List a() {
        ozq ozqVar = this.a;
        q7o q7oVar = q7o.d;
        Object objB = y9a.b;
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            kam kamVar = lam.Companion;
            objB = t8hVar.b(new a52(kamVar.serializer(), (byte) 0), (String) ozqVar.a(q7oVar, t8hVar.c(new a52(kamVar.serializer(), (byte) 0), objB), kzqVar));
        } catch (Exception unused) {
        }
        return (List) objB;
    }

    public final Map b() {
        ozq ozqVar = this.a;
        v7o v7oVar = v7o.d;
        Object objB = aaa.b;
        objB.getClass();
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ojj ojjVar = ojj.a;
            objB = t8hVar.b(new ydi(ojjVar, ojjVar), (String) ozqVar.a(v7oVar, t8hVar.c(new ydi(ojjVar, ojjVar), objB), kzqVar));
        } catch (Exception unused) {
        }
        return (Map) objB;
    }

    public final void c(ArrayList arrayList) {
        ozq ozqVar = this.a;
        q7o q7oVar = q7o.d;
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ozqVar.f(q7oVar, t8hVar.c(new a52(lam.Companion.serializer(), (byte) 0), arrayList), kzqVar);
        } catch (Exception unused) {
        }
    }

    public final void d(long j, double d, double d2) {
        t7o t7oVar = new t7o(j);
        String strValueOf = String.valueOf(d);
        ozq ozqVar = this.a;
        ozqVar.f(t7oVar, strValueOf, kzq.Apply);
        ozqVar.f(new u7o(j), String.valueOf(d2), kzq.Apply);
    }
}
