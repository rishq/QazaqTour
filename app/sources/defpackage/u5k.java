package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u5k {
    private final long id;
    private final long mapLocalId;
    private final long trailAttributeId;

    public u5k(long j, long j2, long j3) {
        this.id = j;
        this.mapLocalId = j2;
        this.trailAttributeId = j3;
    }

    public static /* synthetic */ u5k copy$default(u5k u5kVar, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = u5kVar.id;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = u5kVar.mapLocalId;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = u5kVar.trailAttributeId;
        }
        return u5kVar.copy(j4, j5, j3);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.mapLocalId;
    }

    public final long component3() {
        return this.trailAttributeId;
    }

    public final u5k copy(long j, long j2, long j3) {
        return new u5k(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5k)) {
            return false;
        }
        u5k u5kVar = (u5k) obj;
        return this.id == u5kVar.id && this.mapLocalId == u5kVar.mapLocalId && this.trailAttributeId == u5kVar.trailAttributeId;
    }

    public final long getId() {
        return this.id;
    }

    public final long getMapLocalId() {
        return this.mapLocalId;
    }

    public final long getTrailAttributeId() {
        return this.trailAttributeId;
    }

    public int hashCode() {
        return Long.hashCode(this.trailAttributeId) + u.b(Long.hashCode(this.id) * 31, 31, this.mapLocalId);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.mapLocalId;
        long j3 = this.trailAttributeId;
        StringBuilder sbP = fbu.p(j, "MapObstacle(id=", ", mapLocalId=");
        sbP.append(j2);
        return hza.c(j3, ", trailAttributeId=", ")", sbP);
    }
}
