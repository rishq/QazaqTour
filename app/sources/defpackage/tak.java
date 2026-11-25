package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tak extends rak {
    public final long b;
    public final ArrayList c;
    public final boolean d;

    public tak(long j, ArrayList arrayList, boolean z) {
        super("overylay.nearbytrails");
        this.b = j;
        this.c = arrayList;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tak)) {
            return false;
        }
        tak takVar = (tak) obj;
        return v30.b(this.b, takVar.b) && this.c.equals(takVar.c) && this.d == takVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jwo.c(this.c, (v30.c(this.b) - 412373819) * 31, 31);
    }

    public final String toString() {
        String strD = v30.d(this.b);
        StringBuilder sb = new StringBuilder("TrailMarkerSelection(source=overylay.nearbytrails, remoteId=");
        sb.append(strD);
        sb.append(", trails=");
        sb.append(this.c);
        sb.append(", scrollMap=");
        return u.m(")", sb, this.d);
    }
}
