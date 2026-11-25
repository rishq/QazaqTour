package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class csi extends hsi {
    public final boolean b;

    public csi(boolean z) {
        super(new usi(z ? cd0.ActiveRecording : cd0.BeforeRecording, uk0.Settings));
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof csi) && this.b == ((csi) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        return rr4.n("LiveShareLinkShared(isRecording=", ", isFromCta=false)", this.b);
    }
}
