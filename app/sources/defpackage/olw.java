package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class olw {
    public final mnw a;

    public olw(mnw mnwVar) {
        this.a = mnwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof olw) && this.a == ((olw) obj).a;
    }

    public final int hashCode() {
        mnw mnwVar = this.a;
        if (mnwVar == null) {
            return 0;
        }
        return mnwVar.hashCode();
    }

    public final String toString() {
        return "SmartDownloadParams(smartTriggerAction=" + this.a + ")";
    }

    public /* synthetic */ olw() {
        this(null);
    }
}
