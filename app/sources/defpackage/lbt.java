package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lbt<T> {
    public final kbt a;
    public final Object b;
    public final pbt c;

    public lbt(kbt kbtVar, Object obj, pbt pbtVar) {
        this.a = kbtVar;
        this.b = obj;
        this.c = pbtVar;
    }

    public static lbt a(Object obj) {
        ArrayList arrayList = new ArrayList(20);
        aor aorVar = aor.HTTP_1_1;
        aorVar.getClass();
        m6t m6tVar = new m6t();
        m6tVar.h("http://localhost/");
        return b(obj, new kbt(m6tVar.b(), aorVar, "OK", 200, null, new vkf((String[]) arrayList.toArray(new String[0])), null, null, null, null, 0L, 0L, null));
    }

    public static lbt b(Object obj, kbt kbtVar) {
        if (kbtVar.b()) {
            return new lbt(kbtVar, obj, null);
        }
        k530.l("rawResponse must be successful response");
        return null;
    }

    public final String toString() {
        return this.a.toString();
    }
}
