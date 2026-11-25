package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z2p extends ut3 {
    public final Method c;
    public final int d;

    public z2p(Method method, int i) {
        this.c = method;
        this.d = i;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        vkf vkfVar = (vkf) obj;
        if (vkfVar == null) {
            throw vbh.Z(this.c, this.d, "Headers parameter must not be null.", new Object[0]);
        }
        lb1 lb1Var = v6tVar.f;
        lb1Var.getClass();
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            lb1Var.f(vkfVar.k(i), vkfVar.p(i));
        }
    }
}
