package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ujh extends ojh {
    public final long a;

    public ujh(long j) {
        this.a = j;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return new l610(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ujh) && this.a == ((ujh) obj).a;
    }

    public final int hashCode() {
        k610 k610Var = l610.c;
        return Long.hashCode(this.a);
    }
}
