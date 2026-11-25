package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ev10 {
    public final int a;
    public final ArrayList b;
    public final String c;

    public ev10(int i, String str, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev10)) {
            return false;
        }
        ev10 ev10Var = (ev10) obj;
        return this.a == ev10Var.a && this.b.equals(ev10Var.b) && this.c.equals(ev10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserDetailsMutualConnectionsModel(mutualConnectionsCount=");
        sb.append(this.a);
        sb.append(", mutualConnections=");
        sb.append(this.b);
        sb.append(", description=");
        return u.p(sb, this.c, ")");
    }
}
