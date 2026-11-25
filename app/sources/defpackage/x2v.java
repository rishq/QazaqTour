package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x2v {
    public final bpy a;
    public final bpy b;
    public final bpy c;

    public x2v(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2v)) {
            return false;
        }
        x2v x2vVar = (x2v) obj;
        return this.a.equals(x2vVar.a) && this.b.equals(x2vVar.b) && this.c.equals(x2vVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.illustration_denali_tent) + d6e.a(this.c.a, d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31), 31);
    }

    public final String toString() {
        return "SearchErrorViewState(titleText=" + this.a + ", bodyText=" + this.b + ", ctaText=" + this.c + ", imageResourceId=" + R.drawable.illustration_denali_tent + ")";
    }
}
