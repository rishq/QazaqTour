package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yto {
    public final int a;

    public yto(int i) {
        this.a = i;
    }

    public final int a(int i) {
        if (this instanceof yto) {
            return this.a + i;
        }
        k530.a();
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yto) && this.a == ((yto) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "Starting(startingPageItemCountIndex=", ")");
    }
}
