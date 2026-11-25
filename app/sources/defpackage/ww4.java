package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ww4 {
    public final vw4 a;
    public final String b;

    public ww4(vw4 vw4Var, String str) {
        this.a = vw4Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww4)) {
            return false;
        }
        ww4 ww4Var = (ww4) obj;
        return this.a == ww4Var.a && cq10.m392equalsimpl0(this.b, ww4Var.b);
    }

    public final int hashCode() {
        return cq10.m393hashCodeimpl(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CollaboratorLink(type=" + this.a + ", url=" + cq10.m394toStringimpl(this.b) + ")";
    }
}
