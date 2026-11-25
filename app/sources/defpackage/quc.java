package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class quc implements ruc {
    public final String a;
    public final isb b;
    public final xh00 c;

    public quc(String str, isb isbVar, xh00 xh00Var) {
        xh00Var.getClass();
        this.a = str;
        this.b = isbVar;
        this.c = xh00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof quc)) {
            return false;
        }
        quc qucVar = (quc) obj;
        return this.a.equals(qucVar.a) && this.b.equals(qucVar.b) && this.c == qucVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Success(title=" + this.a + ", trail=" + this.b + ", recommendedType=" + this.c + ")";
    }
}
