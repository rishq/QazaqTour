package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class spc extends xpc {
    public final long b;
    public final String c;

    public spc(long j, String str) {
        super(j);
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof spc)) {
            return false;
        }
        spc spcVar = (spc) obj;
        return this.b == spcVar.b && this.c.equals(spcVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "SubheaderModel(id=", ", subheaderText=", this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
