package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tjt {
    public final apy a;
    public final rjt b;

    public tjt(apy apyVar, rjt rjtVar) {
        this.a = apyVar;
        this.b = rjtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tjt)) {
            return false;
        }
        tjt tjtVar = (tjt) obj;
        return this.a.equals(tjtVar.a) && this.b.equals(tjtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "ReviewGptSummaryViewState(summary=" + this.a + ", bubbleStack=" + this.b + ")";
    }
}
