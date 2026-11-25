package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l1e {
    public final xoy a;
    public final xoy b;
    public final voy c;

    public l1e(xoy xoyVar, xoy xoyVar2, voy voyVar) {
        this.a = xoyVar;
        this.b = xoyVar2;
        this.c = voyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1e)) {
            return false;
        }
        l1e l1eVar = (l1e) obj;
        return this.a.equals(l1eVar.a) && this.b.equals(l1eVar.b) && this.c.equals(l1eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "UpsellTimelineCopy(startText=" + this.a + ", reminderText=" + this.b + ", endText=" + this.c + ")";
    }
}
