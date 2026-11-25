package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f3p extends ut3 {
    public final Method c;
    public final int d;

    public f3p(Method method, int i) {
        this.c = method;
        this.d = i;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        if (obj != null) {
            v6tVar.c = obj.toString();
        } else {
            throw vbh.Z(this.c, this.d, "@Url parameter is null.", new Object[0]);
        }
    }
}
