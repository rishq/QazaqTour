package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a0w extends k0w {
    public final oyk a;

    public a0w(oyk oykVar) {
        this.a = oykVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0w) && this.a == ((a0w) obj).a;
    }

    public final int hashCode() {
        oyk oykVar = this.a;
        if (oykVar == null) {
            return 0;
        }
        return oykVar.hashCode();
    }

    public final String toString() {
        return "FlyoverComplete(currentRecapPage=" + this.a + ")";
    }
}
