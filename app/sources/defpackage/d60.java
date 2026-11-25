package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d60 {
    public final i9p a;
    public final ArrayList b;

    public d60(i9p i9pVar, ArrayList arrayList) {
        this.a = i9pVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d60)) {
            return false;
        }
        d60 d60Var = (d60) obj;
        return this.a.equals(d60Var.a) && this.b.equals(d60Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "QazaqTourParkDownloadWithTrailIds(parkDownload=" + this.a + ", trailIds=" + this.b + ")";
    }
}
