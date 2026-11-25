package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n1j {
    public final k89 a;
    public final ArrayList b;

    public n1j(k89 k89Var, ArrayList arrayList) {
        this.a = k89Var;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1j)) {
            return false;
        }
        n1j n1jVar = (n1j) obj;
        return this.a.equals(n1jVar.a) && this.b.equals(n1jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoadedListItems(detailedList=" + this.a + ", listItems=" + this.b + ")";
    }
}
