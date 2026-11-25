package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cgf {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;

    public cgf(int i, int i2, long j, String str, boolean z) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cgf) {
            cgf cgfVar = (cgf) obj;
            if (this.a == cgfVar.a && this.b.equals(cgfVar.b) && this.c == cgfVar.c && this.d == cgfVar.d && this.e == cgfVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + d6e.a(this.d, d6e.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SelectableGuidesLocationViewState(id=", aef.a(this.a), ", displayName=", this.b, ", parkCount=");
        h18.o(this.c, this.d, ", guideCount=", ", isSelected=", sbW);
        return u.m(")", sbW, this.e);
    }
}
