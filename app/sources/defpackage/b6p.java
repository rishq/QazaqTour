package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b6p implements d6p {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b6p) && q6p.b(10106838L, 10106838L) && v30.b(10257664L, 10257664L);
    }

    public final int hashCode() {
        return Long.hashCode(10257664L) + (((Long.hashCode(10106838L) * 31) + 197280205) * 31);
    }

    public final String toString() {
        return u.k("StartParkDownloadObserver(parkId=", q6p.d(10106838L), ", name=Yosemite National Park, trailId=", v30.d(10257664L), ")");
    }
}
