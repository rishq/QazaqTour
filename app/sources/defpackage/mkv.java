package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mkv implements nkv {
    public final long a;
    public final long b;

    public mkv(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.nkv
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkv)) {
            return false;
        }
        mkv mkvVar = (mkv) obj;
        return r30.b(this.a, mkvVar.a) && v30.b(this.b, mkvVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("VerifiedTrail(mapId=", r30.c(this.a), ", trailId=", v30.d(this.b), ")");
    }
}
