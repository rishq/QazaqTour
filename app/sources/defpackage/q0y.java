package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q0y extends s0y {
    public final String c;

    public q0y(String str) {
        this.c = str;
    }

    @Override // defpackage.s0y
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0y) && this.c.equals(((q0y) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("Unrecognized(wireValue=", this.c, ")");
    }
}
