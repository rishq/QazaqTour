package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x200 implements b300 {
    public final ne a;
    public final t60 b;
    public final utt c = utt.Activities;

    public x200(ne neVar, t60 t60Var) {
        this.a = neVar;
        this.b = t60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x200)) {
            return false;
        }
        x200 x200Var = (x200) obj;
        return this.a.equals(x200Var.a) && this.b.equals(x200Var.b);
    }

    @Override // defpackage.b300
    public final utt getTitle() {
        return this.c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Activities(header=" + this.a + ", trail=" + this.b + ")";
    }
}
