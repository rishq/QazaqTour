package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oot implements qot {
    public final sot a;
    public final tot b;

    public oot(sot sotVar, tot totVar) {
        sotVar.getClass();
        totVar.getClass();
        this.a = sotVar;
        this.b = totVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oot)) {
            return false;
        }
        oot ootVar = (oot) obj;
        return this.a == ootVar.a && this.b == ootVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CtaEvent(action=" + this.a + ", type=" + this.b + ")";
    }
}
