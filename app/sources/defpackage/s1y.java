package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s1y {
    public final long a;
    public final i1y b;
    public final int c;

    public s1y(long j, i1y i1yVar, int i) {
        i1yVar.getClass();
        this.a = j;
        this.b = i1yVar;
        this.c = i;
    }

    public String a() {
        return rr4.l("sync:", this.b.getTaskName());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1y)) {
            return false;
        }
        s1y s1yVar = (s1y) obj;
        return this.a == s1yVar.a && this.b == s1yVar.b && this.c == s1yVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Impl(syncId=" + this.a + ", taskName=" + this.b + ", attempts=" + this.c + ")";
    }
}
