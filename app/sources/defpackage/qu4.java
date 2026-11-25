package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qu4 {
    public final boolean a;
    public final boolean b;

    public /* synthetic */ qu4(int i) {
        this((i & 1) == 0, (i & 2) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu4)) {
            return false;
        }
        qu4 qu4Var = (qu4) obj;
        return this.a == qu4Var.a && this.b == qu4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("ShownModals(wasInviteInfoShown=", this.a, ", wasPrivateContentsShown=", this.b, ")");
    }

    public qu4(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
