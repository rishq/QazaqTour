package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i2j {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final e1p d;

    public i2j(boolean z, boolean z2, boolean z3, e1p e1pVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = e1pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2j)) {
            return false;
        }
        i2j i2jVar = (i2j) obj;
        return this.a == i2jVar.a && this.b == i2jVar.b && this.c == i2jVar.c && this.d.equals(i2jVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("LoadingAndErrorState(isAppendLoading=", this.a, ", isPrependLoading=", this.b, ", isFirstPageLoading=");
        sbE.append(this.c);
        sbE.append(", errorStatus=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }
}
