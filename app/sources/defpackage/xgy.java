package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xgy implements ygy {
    public final ArrayList a;
    public final rux b;

    public xgy(ArrayList arrayList, rux ruxVar) {
        this.a = arrayList;
        this.b = ruxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgy)) {
            return false;
        }
        xgy xgyVar = (xgy) obj;
        return this.a.equals(xgyVar.a) && this.b.equals(xgyVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(segments=" + this.a + ", surfaceTypeViewState=" + this.b + ")";
    }
}
