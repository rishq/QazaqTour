package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b5f {
    public final int a;

    public b5f(int i) {
        this.a = i;
        if (i > 0) {
            return;
        }
        jmg.a("Provided count should be larger than zero");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b5f) {
            return this.a == ((b5f) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
