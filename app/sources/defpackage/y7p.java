package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y7p {
    public final String a;
    public final int b;
    public final String c;
    public final pm9 d;
    public final gfp e;

    public y7p(String str, int i, String str2, pm9 pm9Var, gfp gfpVar) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = pm9Var;
        this.e = gfpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7p)) {
            return false;
        }
        y7p y7pVar = (y7p) obj;
        return this.a.equals(y7pVar.a) && this.b == y7pVar.b && this.c.equals(y7pVar.c) && this.d.equals(y7pVar.d) && this.e.equals(y7pVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + fbu.a(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "ParkDetailsHeaderViewState(name=", this.a, ", trailCount=", ", location=");
        sbS.append(this.c);
        sbS.append(", downloadIndicatorViewState=");
        sbS.append(this.d);
        sbS.append(", parkMiniCardViewState=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
