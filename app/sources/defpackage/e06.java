package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e06 {
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ e06(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public void a(long j, Integer num, wdi wdiVar) {
        Object value;
        ue3 ue3Var;
        i710 i710Var = (i710) this.b;
        wdiVar.getClass();
        int i = d06.a[wdiVar.ordinal()];
        if (i == 1) {
            i710Var.a(j);
        } else if (i == 2) {
            tfj.i(i710Var.e.a(), "UgcFilterService", d6e.j(j, "Removing user ", " from blocklist"), null, 12);
            e6x e6xVar = i710Var.h;
            do {
                value = e6xVar.getValue();
                ue3Var = (ue3) value;
                ue3Var.getClass();
            } while (!e6xVar.k(value, new ue3(new HashSet(nuv.e(new h0t(j), ue3Var.a)))));
            i710Var.k.mo44trySendJP2dKIU(new h0t(j));
        }
        zz5 zz5Var = (zz5) this.c;
        Object obj = ((wvh) this.a).get();
        obj.getClass();
        zz5Var.a(new xz5(wdiVar, (oe0) obj, num, null, j, null, 32));
    }
}
