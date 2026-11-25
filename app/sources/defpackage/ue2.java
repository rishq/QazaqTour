package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ue2 extends nf2 {
    public final boolean b;
    public final String c;
    public final String d;

    public ue2(String str, String str2, boolean z) {
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue2)) {
            return false;
        }
        ue2 ue2Var = (ue2) obj;
        return this.b == ue2Var.b && this.c.equals(ue2Var.c) && this.d.equals(ue2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(Boolean.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadRegisterUser(gdprCheckboxValue=");
        sb.append(this.b);
        sb.append(", firstName=");
        sb.append(this.c);
        sb.append(", lastName=");
        return u.p(sb, this.d, ")");
    }
}
