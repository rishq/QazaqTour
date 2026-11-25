package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qkq {
    public final ikq a;
    public final long b;
    public final long c;

    public qkq(ikq ikqVar, long j) {
        ikqVar.getClass();
        this.a = ikqVar;
        this.b = j;
        this.c = j + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkq)) {
            return false;
        }
        qkq qkqVar = (qkq) obj;
        return this.a == qkqVar.a && this.b == qkqVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TopicWithPage(topic=" + this.a + ", pageIndex=" + this.b + ")";
    }
}
