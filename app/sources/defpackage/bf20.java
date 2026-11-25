package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bf20 {
    public static final a Companion = new a(null);
    private static final bf20 NONE = new bf20(b40.NONE, false, false, false, null, 0, 62, null);
    private final boolean isVerified;
    private final b40 map;
    private final int percentVerified;
    private final boolean shouldBeFollowed;
    private final boolean shouldBeVerified;
    private final List<c> verifierSegments;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {
        private final double elevation;
        private final double latitude;
        private final double longitude;

        public b(double d, double d2, double d3) {
            this.latitude = d;
            this.longitude = d2;
            this.elevation = d3;
        }

        public static /* synthetic */ b copy$default(b bVar, double d, double d2, double d3, int i, Object obj) {
            if ((i & 1) != 0) {
                d = bVar.latitude;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                d2 = bVar.longitude;
            }
            double d5 = d2;
            if ((i & 4) != 0) {
                d3 = bVar.elevation;
            }
            return bVar.copy(d4, d5, d3);
        }

        public final double component1() {
            return this.latitude;
        }

        public final double component2() {
            return this.longitude;
        }

        public final double component3() {
            return this.elevation;
        }

        public final b copy(double d, double d2, double d3) {
            return new b(d, d2, d3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Double.compare(this.latitude, bVar.latitude) == 0 && Double.compare(this.longitude, bVar.longitude) == 0 && Double.compare(this.elevation, bVar.elevation) == 0;
        }

        public final double getElevation() {
            return this.elevation;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return Double.hashCode(this.elevation) + jg3.a(this.longitude, Double.hashCode(this.latitude) * 31, 31);
        }

        public String toString() {
            double d = this.latitude;
            double d2 = this.longitude;
            double d3 = this.elevation;
            StringBuilder sbT = rr4.t("VerifiedPoint(latitude=", d, ", longitude=");
            sbT.append(d2);
            return coi.l(sbT, ", elevation=", d3, ")");
        }
    }

    public bf20(b40 b40Var, boolean z, boolean z2, boolean z3, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(b40Var, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? y9a.b : list, (i2 & 32) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ bf20 copy$default(bf20 bf20Var, b40 b40Var, boolean z, boolean z2, boolean z3, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            b40Var = bf20Var.map;
        }
        if ((i2 & 2) != 0) {
            z = bf20Var.shouldBeVerified;
        }
        if ((i2 & 4) != 0) {
            z2 = bf20Var.shouldBeFollowed;
        }
        if ((i2 & 8) != 0) {
            z3 = bf20Var.isVerified;
        }
        if ((i2 & 16) != 0) {
            list = bf20Var.verifierSegments;
        }
        if ((i2 & 32) != 0) {
            i = bf20Var.percentVerified;
        }
        List list2 = list;
        int i3 = i;
        return bf20Var.copy(b40Var, z, z2, z3, list2, i3);
    }

    public final b40 component1() {
        return this.map;
    }

    public final boolean component2() {
        return this.shouldBeVerified;
    }

    public final boolean component3() {
        return this.shouldBeFollowed;
    }

    public final boolean component4() {
        return this.isVerified;
    }

    public final List<c> component5() {
        return this.verifierSegments;
    }

    public final int component6() {
        return this.percentVerified;
    }

    public final bf20 copy(b40 b40Var, boolean z, boolean z2, boolean z3, List<c> list, int i) {
        b40Var.getClass();
        list.getClass();
        return new bf20(b40Var, z, z2, z3, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf20)) {
            return false;
        }
        bf20 bf20Var = (bf20) obj;
        return Intrinsics.f(this.map, bf20Var.map) && this.shouldBeVerified == bf20Var.shouldBeVerified && this.shouldBeFollowed == bf20Var.shouldBeFollowed && this.isVerified == bf20Var.isVerified && Intrinsics.f(this.verifierSegments, bf20Var.verifierSegments) && this.percentVerified == bf20Var.percentVerified;
    }

    public final b40 getMap() {
        return this.map;
    }

    public final int getPercentVerified() {
        return this.percentVerified;
    }

    public final boolean getShouldBeFollowed() {
        return this.shouldBeFollowed;
    }

    public final boolean getShouldBeVerified() {
        return this.shouldBeVerified;
    }

    public final List<c> getVerifierSegments() {
        return this.verifierSegments;
    }

    public int hashCode() {
        return Integer.hashCode(this.percentVerified) + fbu.b(jg3.b(jg3.b(jg3.b(this.map.hashCode() * 31, 31, this.shouldBeVerified), 31, this.shouldBeFollowed), 31, this.isVerified), 31, this.verifierSegments);
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    public String toString() {
        b40 b40Var = this.map;
        boolean z = this.shouldBeVerified;
        boolean z2 = this.shouldBeFollowed;
        boolean z3 = this.isVerified;
        List<c> list = this.verifierSegments;
        int i = this.percentVerified;
        StringBuilder sb = new StringBuilder("VerifiedMap(map=");
        sb.append(b40Var);
        sb.append(", shouldBeVerified=");
        sb.append(z);
        sb.append(", shouldBeFollowed=");
        cy3.r(", isVerified=", ", verifierSegments=", sb, z2, z3);
        sb.append(list);
        sb.append(", percentVerified=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final bf20 getNONE() {
            return bf20.NONE;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class c {
        private final List<d> subSegments;

        public /* synthetic */ c(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cVar.subSegments;
            }
            return cVar.copy(list);
        }

        public final List<d> component1() {
            return this.subSegments;
        }

        public final c copy(List<d> list) {
            list.getClass();
            return new c(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.f(this.subSegments, ((c) obj).subSegments);
        }

        public final List<d> getSubSegments() {
            return this.subSegments;
        }

        public int hashCode() {
            return this.subSegments.hashCode();
        }

        public String toString() {
            return yjx.j("VerifiedSegment(subSegments=", ")", this.subSegments);
        }

        public c(List<d> list) {
            list.getClass();
            this.subSegments = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d {
        private final long id;
        private final boolean isVerified;
        private final List<b> points;

        public d(long j, boolean z, List<b> list) {
            list.getClass();
            this.id = j;
            this.isVerified = z;
            this.points = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d copy$default(d dVar, long j, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dVar.id;
            }
            if ((i & 2) != 0) {
                z = dVar.isVerified;
            }
            if ((i & 4) != 0) {
                list = dVar.points;
            }
            return dVar.copy(j, z, list);
        }

        public final long component1() {
            return this.id;
        }

        public final boolean component2() {
            return this.isVerified;
        }

        public final List<b> component3() {
            return this.points;
        }

        public final d copy(long j, boolean z, List<b> list) {
            list.getClass();
            return new d(j, z, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.id == dVar.id && this.isVerified == dVar.isVerified && Intrinsics.f(this.points, dVar.points);
        }

        public final long getId() {
            return this.id;
        }

        public final List<b> getPoints() {
            return this.points;
        }

        public int hashCode() {
            return this.points.hashCode() + jg3.b(Long.hashCode(this.id) * 31, 31, this.isVerified);
        }

        public final boolean isVerified() {
            return this.isVerified;
        }

        public String toString() {
            long j = this.id;
            boolean z = this.isVerified;
            List<b> list = this.points;
            StringBuilder sbV = rr4.v("VerifiedSubSegment(id=", j, ", isVerified=", z);
            sbV.append(", points=");
            sbV.append(list);
            sbV.append(")");
            return sbV.toString();
        }

        public /* synthetic */ d(long j, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, z, (i & 4) != 0 ? new ArrayList() : list);
        }
    }

    public bf20(b40 b40Var, boolean z, boolean z2, boolean z3, List<c> list, int i) {
        b40Var.getClass();
        list.getClass();
        this.map = b40Var;
        this.shouldBeVerified = z;
        this.shouldBeFollowed = z2;
        this.isVerified = z3;
        this.verifierSegments = list;
        this.percentVerified = i;
    }
}
