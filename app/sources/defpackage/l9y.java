package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9y {
    public static final t9 b = new t9("tapAnywherePendingMapRowIds", (byte) 3);
    public final ozq a;

    public l9y(ozq ozqVar, byte b2) {
        ozqVar.getClass();
        switch (b2) {
            case 1:
                this.a = ozqVar;
                break;
            default:
                this.a = ozqVar;
                break;
        }
    }

    public Set a() {
        ozq ozqVar = this.a;
        t9 t9Var = b;
        Object objB = y9a.b;
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ojj ojjVar = ojj.a;
            objB = t8hVar.b(new a52(ojjVar, (byte) 0), (String) ozqVar.a(t9Var, t8hVar.c(new a52(ojjVar, (byte) 0), objB), kzqVar));
        } catch (Exception unused) {
        }
        return CollectionsKt.Q0((Iterable) objB);
    }

    public void b(LinkedHashSet linkedHashSet) {
        ozq ozqVar = this.a;
        t9 t9Var = b;
        List listM0 = CollectionsKt.M0(linkedHashSet);
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ozqVar.f(t9Var, t8hVar.c(new a52(ojj.a, (byte) 0), listM0), kzqVar);
        } catch (Exception unused) {
        }
    }
}
