package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jm10 implements xm10 {
    public final cpy a;
    public final cpy b;
    public final cpy c;

    public jm10() {
        bpy bpyVar = new bpy(R.string.upgrade_sheet_fun_fact_header_updated);
        bpy bpyVar2 = new bpy(R.string.upgrade_sheet_compose_fun_fact_big_text);
        bpy bpyVar3 = new bpy(R.string.upgrade_sheet_fun_fact_3x_description);
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm10)) {
            return false;
        }
        jm10 jm10Var = (jm10) obj;
        return this.a.equals(jm10Var.a) && this.b.equals(jm10Var.b) && this.c.equals(jm10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FunFact(header=" + this.a + ", bigText=" + this.b + ", descriptionText=" + this.c + ")";
    }
}
