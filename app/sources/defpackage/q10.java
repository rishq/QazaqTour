package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class q10 implements a20 {
    public static final p10 Companion = new p10();
    public final int a;

    public /* synthetic */ q10(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            waj.j0(i, 1, o10.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q10) && this.a == ((q10) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "Days(value=", ")");
    }

    public q10(int i) {
        this.a = i;
    }
}
