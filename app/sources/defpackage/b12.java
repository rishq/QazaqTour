package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b12 implements e12 {
    public final int a;

    public b12(int i) {
        this.a = i;
    }

    @Override // defpackage.e12
    public final String a() {
        return fbu.f(this.a, "InProgress-");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b12) && this.a == ((b12) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "InProgress(progress=", ")");
    }
}
