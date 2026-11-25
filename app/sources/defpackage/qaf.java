package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qaf extends taf {
    public final zbf a;
    public final int b;
    public final long c;
    public final int d;

    public qaf(int i, int i2, long j, zbf zbfVar) {
        zbfVar.getClass();
        this.a = zbfVar;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qaf)) {
            return false;
        }
        qaf qafVar = (qaf) obj;
        return this.a == qafVar.a && this.b == qafVar.b && this.c == qafVar.c && this.d == qafVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + u.b(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "Recommendations(sectionType=" + this.a + ", sectionIndex=" + this.b + ", currentRecommendedGuideId=" + this.c + ", currentRecommendedGuideIndex=" + this.d + ")";
    }
}
