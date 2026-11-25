package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s670 extends sy30 {
    public final j0f d;
    public final HashMap e;

    public s670(j0f j0fVar) {
        super("require");
        this.e = new HashMap();
        this.d = j0fVar;
    }

    @Override // defpackage.sy30
    public final b140 a(gi40 gi40Var, List list) {
        b140 b140Var;
        y450.e(1, "require", list);
        String strD = ((g620) gi40Var.d).p(gi40Var, (b140) list.get(0)).d();
        HashMap map = this.e;
        if (map.containsKey(strD)) {
            return (b140) map.get(strD);
        }
        HashMap map2 = this.d.a;
        if (map2.containsKey(strD)) {
            try {
                b140Var = (b140) ((Callable) map2.get(strD)).call();
            } catch (Exception unused) {
                k530.f(rr4.l("Failed to create API implementation: ", strD));
                return null;
            }
        } else {
            b140Var = b140.p1;
        }
        if (b140Var instanceof sy30) {
            map.put(strD, (sy30) b140Var);
        }
        return b140Var;
    }
}
