package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a3p extends ut3 {
    public final /* synthetic */ byte c = 1;
    public final Method d;
    public final int e;
    public final tl6 f;
    public final Object g;

    public a3p(Method method, int i, tl6 tl6Var, String str) {
        this.d = method;
        this.e = i;
        this.f = tl6Var;
        this.g = str;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        byte b = this.c;
        tl6 tl6Var = this.f;
        Object obj2 = this.g;
        Method method = this.d;
        int i = this.e;
        switch (b) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    t6t t6tVar = (t6t) tl6Var.Q(obj);
                    v6tVar.i.v((vkf) obj2, t6tVar);
                    return;
                } catch (IOException e) {
                    throw vbh.Z(method, i, d6e.n("Unable to convert ", " to RequestBody", obj), e);
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw vbh.Z(method, i, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vbh.Z(method, i, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vbh.Z(method, i, d6e.B("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    v6tVar.i.v(vbh.Y("Content-Disposition", d6e.B("form-data; name=\"", str, "\""), HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, (String) obj2), (t6t) tl6Var.Q(value));
                }
                return;
        }
    }

    public a3p(Method method, int i, vkf vkfVar, tl6 tl6Var) {
        this.d = method;
        this.e = i;
        this.g = vkfVar;
        this.f = tl6Var;
    }
}
