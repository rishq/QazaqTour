package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class acy implements fhm {
    public final i9y b;

    public acy(i9y i9yVar) {
        i9yVar.getClass();
        this.b = i9yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof acy) && this.b == ((acy) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DistancePromptAction(action=" + this.b + ")";
    }
}
