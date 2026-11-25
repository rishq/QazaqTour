package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mzl extends f0m {
    public final spm b;

    public mzl(spm spmVar) {
        spmVar.getClass();
        this.b = spmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mzl) && this.b == ((mzl) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "StartConditionsFailed(failureReason=" + this.b + ")";
    }
}
