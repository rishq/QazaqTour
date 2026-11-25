package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pbr {
    public final int a;

    public pbr(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pbr) {
            return this.a == ((pbr) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
