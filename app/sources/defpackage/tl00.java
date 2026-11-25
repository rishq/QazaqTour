package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tl00 {
    public final int a;
    public final ul00 b;
    public final ArrayList c;

    public tl00(int i, ul00 ul00Var, ArrayList arrayList) {
        this.a = i;
        this.b = ul00Var;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tl00)) {
            return false;
        }
        tl00 tl00Var = (tl00) obj;
        return this.a == tl00Var.a && this.b.equals(tl00Var.b) && this.c.equals(tl00Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Monthly(totalActivities=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", months=");
        return jwo.k(")", sb, this.c);
    }
}
