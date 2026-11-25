package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c910 {
    public final String a;
    public final a910 b;
    public final sfy c;
    public final Map d;

    public c910(String str, a910 a910Var, sfy sfyVar, Map map) {
        a910Var.getClass();
        this.a = str;
        this.b = a910Var;
        this.c = sfyVar;
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c910) {
            c910 c910Var = (c910) obj;
            if (this.a.equals(c910Var.a) && this.b == c910Var.b && this.c == c910Var.c && this.d.equals(c910Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "UiLoadTrace(activityName=" + this.a + ", traceCompleteTrigger=" + this.b + ", root=" + this.c + ", children=" + this.d + ")";
    }
}
