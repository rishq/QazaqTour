package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class on5 implements rn5 {
    public final apy a;
    public final apy b;
    public final x8g c;

    public on5(apy apyVar, apy apyVar2, x8g x8gVar) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = x8gVar;
    }

    @Override // defpackage.rn5
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.rn5
    public final x8g b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on5)) {
            return false;
        }
        on5 on5Var = (on5) obj;
        return this.a.equals(on5Var.a) && this.b.equals(on5Var.b) && this.c.equals(on5Var.c);
    }

    @Override // defpackage.rn5
    public final cpy getText() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + cy3.b(this.a.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        return "ConditionCardItem(text=" + this.a + ", reason=" + this.b + ", iconSource=" + this.c + ")";
    }
}
