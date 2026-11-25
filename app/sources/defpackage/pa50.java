package defpackage;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pa50 {
    public final sa50 a;
    public final pp40 b;
    public final HashMap c;

    public pa50(sa50 sa50Var, pp40 pp40Var) {
        this.a = sa50Var;
        sa50Var.getClass();
        this.c = new HashMap(sa50Var.a);
        this.b = pp40Var;
    }

    public final f000 a() {
        f000 f000Var = new f000(this);
        ((ConcurrentHashMap) f000Var.c).putAll(this.c);
        return f000Var;
    }

    public final void b() {
        if (((Boolean) qb40.d.c.a(xa40.kb)).booleanValue()) {
            f000 f000VarA = a();
            f000VarA.B("action", "pecr");
            f000VarA.Q();
        }
    }
}
