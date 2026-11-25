package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w2p extends ut3 {
    public final Method c;
    public final int d;
    public final tl6 e;

    public w2p(Method method, int i, tl6 tl6Var) {
        this.c = method;
        this.d = i;
        this.e = tl6Var;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        int i = this.d;
        Method method = this.c;
        if (obj == null) {
            throw vbh.Z(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            v6tVar.k = (t6t) this.e.Q(obj);
        } catch (IOException e) {
            throw vbh.a0(method, e, i, d6e.n("Unable to convert ", " to RequestBody", obj), new Object[0]);
        }
    }
}
