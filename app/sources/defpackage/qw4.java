package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qw4 {
    public final ex4 a;
    public final boolean b;
    public final wu5 c;
    public final boolean d;
    public final boolean e;

    public qw4(ex4 ex4Var, boolean z, wu5 wu5Var, boolean z2, boolean z3) {
        this.a = ex4Var;
        this.b = z;
        this.c = wu5Var;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw4)) {
            return false;
        }
        qw4 qw4Var = (qw4) obj;
        return this.a.equals(qw4Var.a) && this.b == qw4Var.b && this.c.equals(qw4Var.c) && this.d == qw4Var.d && this.e == qw4Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b((this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollaboratorDrawerUiModel(collaborator=");
        sb.append(this.a);
        sb.append(", isOwner=");
        sb.append(this.b);
        sb.append(", connectButtonState=");
        sb.append(this.c);
        sb.append(", connectionLoading=");
        sb.append(this.d);
        sb.append(", isActionable=");
        return u.m(")", sb, this.e);
    }
}
