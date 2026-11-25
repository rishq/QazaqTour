package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vho extends yho {
    public final ArrayList a;
    public final ArrayList b;
    public final int c;
    public final qlo d;

    public vho(ArrayList arrayList, ArrayList arrayList2, int i, qlo qloVar) {
        qloVar.getClass();
        this.a = arrayList;
        this.b = arrayList2;
        this.c = i;
        this.d = qloVar;
    }

    @Override // defpackage.yho
    public final qlo a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vho)) {
            return false;
        }
        vho vhoVar = (vho) obj;
        return this.a.equals(vhoVar.a) && this.b.equals(vhoVar.b) && this.c == vhoVar.c && this.d == vhoVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, jwo.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GradientLegendViewState(colorPoints=" + this.a + ", labelPoints=" + this.b + ", backgroundBrushColor=" + this.c + ", overlayType=" + this.d + ")";
    }
}
