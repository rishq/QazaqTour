package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Ljr9;", "T", "Lw7l;", "Lkr9;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class jr9<T> extends w7l {
    public final d21 c;
    public final w5l d;
    public final lbo e;

    public jr9(d21 d21Var, w5l w5lVar, lbo lboVar) {
        this.c = d21Var;
        this.d = w5lVar;
        this.e = lboVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jr9) {
            jr9 jr9Var = (jr9) obj;
            if (this.c == jr9Var.c && this.d == jr9Var.d && this.e == jr9Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        kr9 kr9Var = new kr9();
        kr9Var.p = this.c;
        kr9Var.q = this.d;
        kr9Var.r = this.e;
        return kr9Var;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        kr9 kr9Var = (kr9) n7lVar;
        kr9Var.p = this.c;
        kr9Var.q = this.d;
        kr9Var.r = this.e;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
