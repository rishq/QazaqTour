package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mm10 implements pm10 {
    public final i1r a;

    public mm10(i1r i1rVar) {
        i1rVar.getClass();
        this.a = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mm10) && this.a == ((mm10) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PremiumContainerBadge(badge=" + this.a + ")";
    }
}
