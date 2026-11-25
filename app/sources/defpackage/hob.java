package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hob implements tob {
    public final int b;

    public /* synthetic */ hob(int i) {
        this.b = i;
    }

    public static final /* synthetic */ hob a(int i) {
        return new hob(i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hob) {
            return this.b == ((hob) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return d6e.h(this.b, "NumberOfResultsLimit(value=", ")");
    }
}
