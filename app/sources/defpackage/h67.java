package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h67 implements i67 {
    public final tyt a;
    public final tfg b;
    public final ArrayList c;

    public h67(tyt tytVar, tfg tfgVar, ArrayList arrayList) {
        this.a = tytVar;
        this.b = tfgVar;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h67)) {
            return false;
        }
        h67 h67Var = (h67) obj;
        return this.a.equals(h67Var.a) && this.b.equals(h67Var.b) && this.c.equals(h67Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoutingPreferencesApplied(updatedRouteData=");
        sb.append(this.a);
        sb.append(", updatedRouteHandles=");
        sb.append(this.b);
        sb.append(", toastContent=");
        return jwo.k(")", sb, this.c);
    }
}
