package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cj8 implements mj8 {
    public final String a;
    public final String b;

    public cj8(String str) {
        this.a = str;
        this.b = str;
    }

    @Override // defpackage.mj8
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cj8) && this.a.equals(((cj8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Always(value=", this.a, ")");
    }
}
