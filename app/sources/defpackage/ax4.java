package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ax4 {
    public final ArrayList a;
    public final cx4 b;

    public ax4(ArrayList arrayList, cx4 cx4Var) {
        this.a = arrayList;
        this.b = cx4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax4)) {
            return false;
        }
        ax4 ax4Var = (ax4) obj;
        return this.a.equals(ax4Var.a) && this.b.equals(ax4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CollaboratorPage(collaborators=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
