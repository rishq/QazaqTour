package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wzs {
    public final long a;
    public final vgt b;

    public wzs(long j, vgt vgtVar) {
        this.a = j;
        this.b = vgtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wzs) {
            wzs wzsVar = (wzs) obj;
            if (this.a == wzsVar.a && this.b.equals(wzsVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RemoteReview(remoteId=" + bot.b(this.a) + ", data=" + this.b + ")";
    }
}
