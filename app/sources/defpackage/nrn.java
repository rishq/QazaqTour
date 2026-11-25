package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nrn implements qrn {
    public final int a;
    public final int b;
    public final Throwable c;

    public nrn(int i, int i2, Throwable th) {
        this.a = i;
        this.b = i2;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nrn)) {
            return false;
        }
        nrn nrnVar = (nrn) obj;
        return this.a == nrnVar.a && this.b == nrnVar.b && this.c.equals(nrnVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "Error(numRemaining=", ", numDeleted=", ", throwable=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
