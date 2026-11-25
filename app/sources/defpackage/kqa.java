package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kqa {
    public final long a;
    public final lqa b;

    public kqa(long j, lqa lqaVar) {
        lqaVar.getClass();
        this.a = j;
        this.b = lqaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqa)) {
            return false;
        }
        kqa kqaVar = (kqa) obj;
        return this.a == kqaVar.a && this.b == kqaVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Metadata(createdAtMillis=" + this.a + ", status=" + this.b + ")";
    }
}
