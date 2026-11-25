package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mgc implements ngc {
    public final lgc a;

    public mgc(lgc lgcVar) {
        lgcVar.getClass();
        this.a = lgcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mgc) && this.a == ((mgc) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Amplitude(evaluationMode=" + this.a + ")";
    }
}
