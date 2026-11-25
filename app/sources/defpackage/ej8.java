package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ej8 implements mj8, vrp {
    public final String a;
    public final String b;

    public ej8(String str) {
        this.a = str;
        this.b = d6e.B("<", str, ">");
    }

    @Override // defpackage.mj8
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ej8) && this.a.equals(((ej8) obj).a);
    }

    @Override // defpackage.vrp
    public final String getKey() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("AnyString(key=", this.a, ")");
    }
}
