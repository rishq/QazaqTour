package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cf6 {
    public final cpy a;
    public final String b;

    public cf6(cpy cpyVar, String str) {
        this.a = cpyVar;
        this.b = str;
    }

    public static cf6 a(cf6 cf6Var, String str) {
        cpy cpyVar = cf6Var.a;
        cf6Var.getClass();
        return new cf6(cpyVar, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf6)) {
            return false;
        }
        cf6 cf6Var = (cf6) obj;
        return this.a.equals(cf6Var.a) && this.b.equals(cf6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ContentListSearchBoxViewState(hint=" + this.a + ", searchText=" + this.b + ")";
    }
}
