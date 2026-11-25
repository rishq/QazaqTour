package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tl10 implements xm10 {
    public final sl10 a;

    public tl10(sl10 sl10Var) {
        sl10Var.getClass();
        this.a = sl10Var;
    }

    @Override // defpackage.xm10
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tl10) && this.a == ((tl10) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.b(this.a.hashCode() * 31, 31, false);
    }

    public final String toString() {
        return "Inline(alignment=" + this.a + ", useShortPadding=false, useDefaultSpacer=false)";
    }
}
