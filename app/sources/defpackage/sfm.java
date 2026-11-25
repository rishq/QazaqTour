package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sfm extends vfm {
    public final boolean b;

    public sfm(boolean z) {
        super(z);
        this.b = z;
    }

    @Override // defpackage.vfm
    public final boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sfm) && this.b == ((sfm) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("Off(isRecording=", ")", this.b);
    }
}
