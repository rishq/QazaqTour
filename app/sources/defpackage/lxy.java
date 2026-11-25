package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class lxy {
    public final oxy a;
    public final String b;
    public final ns5 c;
    public final String d;

    public lxy(oxy oxyVar, ns5 ns5Var, String str, String str2) {
        this.a = oxyVar;
        this.c = ns5Var;
        this.b = str2;
        this.d = str;
    }

    public static lxy c(oxy oxyVar, String str, String str2) {
        return new lxy(oxyVar, null, str2, str);
    }

    public boolean a(lxy lxyVar) {
        return true;
    }

    public final int b() {
        ns5 ns5Var = this.c;
        if (ns5Var != null) {
            return ((ecw) ns5Var).b;
        }
        return -1;
    }

    public final ns5 d() {
        ns5 ns5Var = this.c;
        if (ns5Var != null) {
            return ns5Var;
        }
        gww.k(this, "tried to get origin from token that doesn't have one: ");
        return null;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof lxy)) {
            return false;
        }
        lxy lxyVar = (lxy) obj;
        return a(lxyVar) && this.a == lxyVar.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        String str = this.b;
        return str != null ? str : this.a.name();
    }
}
