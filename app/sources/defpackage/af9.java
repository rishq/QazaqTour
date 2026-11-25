package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class af9 {
    public final we9 a;
    public final we9 b;
    public final we9 c;
    public final we9 d;

    public af9(we9 we9Var, we9 we9Var2, we9 we9Var3, we9 we9Var4) {
        this.a = we9Var;
        this.b = we9Var2;
        this.c = we9Var3;
        this.d = we9Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af9)) {
            return false;
        }
        af9 af9Var = (af9) obj;
        return this.a.equals(af9Var.a) && this.b.equals(af9Var.b) && this.c.equals(af9Var.c) && this.d.equals(af9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DifficultyBreakdown(easyDifficulty=" + this.a + ", moderateDifficulty=" + this.b + ", hardDifficulty=" + this.c + ", strenuousDifficulty=" + this.d + ")";
    }
}
