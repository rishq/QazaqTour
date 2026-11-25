package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n6t {
    public final n5g a;
    public final String b;
    public final vkf c;
    public final t6t d;
    public final Map e;
    public at3 f;

    public n6t(n5g n5gVar, String str, vkf vkfVar, t6t t6tVar, Map map) {
        n5gVar.getClass();
        str.getClass();
        this.a = n5gVar;
        this.b = str;
        this.c = vkfVar;
        this.d = t6tVar;
        this.e = map;
    }

    public final at3 a() {
        at3 at3Var = this.f;
        if (at3Var != null) {
            return at3Var;
        }
        at3 at3Var2 = at3.n;
        at3 at3VarS = isg.S(this.c);
        this.f = at3VarS;
        return at3VarS;
    }

    public final m6t b() {
        m6t m6tVar = new m6t();
        m6tVar.e = new LinkedHashMap();
        m6tVar.a = this.a;
        m6tVar.b = this.b;
        m6tVar.d = this.d;
        Map map = this.e;
        m6tVar.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        m6tVar.c = this.c.l();
        return m6tVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        vkf vkfVar = this.c;
        if (vkfVar.size() != 0) {
            sb.append(", headers=[");
            Iterator it = vkfVar.iterator();
            int i = 0;
            while (true) {
                s3 s3Var = (s3) it;
                if (!s3Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = s3Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                Pair pair = (Pair) next;
                String str = (String) pair.b;
                String str2 = (String) pair.c;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(CoreConstants.COLON_CHAR);
                sb.append(str2);
                i = i2;
            }
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
