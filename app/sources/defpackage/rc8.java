package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rc8 implements uc8 {
    public final long a;

    public rc8(long j) {
        this.a = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        ed8 ed8Var2;
        long j = this.a;
        ed8Var.g(j);
        Map map = (Map) new xb8(ed8Var).invoke(ed8Var.f.a.k);
        for (String str : nuv.h(ed8Var.o.keySet(), map.keySet())) {
            String str2 = (String) map.get(str);
            if (Intrinsics.f(ed8Var.o.get(str), str2)) {
                ed8Var2 = ed8Var;
            } else {
                ed8Var2 = ed8Var;
                ed8Var2.r(str, str2, dd8.SESSION, j);
            }
            ed8Var = ed8Var2;
        }
        ed8Var.o = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rc8) && this.a == ((rc8) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "RefreshSessionProperties(timestamp=", ")");
    }
}
