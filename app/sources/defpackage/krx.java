package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class krx implements mrx {
    public final vqx a;
    public final arx b;

    public krx(vqx vqxVar, arx arxVar) {
        this.a = vqxVar;
        this.b = arxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof krx)) {
            return false;
        }
        krx krxVar = (krx) obj;
        return this.a.equals(krxVar.a) && this.b.equals(krxVar.b);
    }

    @Override // defpackage.mrx
    public final String getKey() {
        return "stats_and_streak";
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StatsAndStreak(stats=" + this.a + ", streak=" + this.b + ")";
    }
}
