package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lcw {
    public static final a Companion = new a(null);
    private static final lcw EMPTY = new lcw(0.0d, 0.0d);
    private final double latitude;
    private final double longitude;

    public lcw(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }

    public static /* synthetic */ lcw copy$default(lcw lcwVar, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = lcwVar.latitude;
        }
        if ((i & 2) != 0) {
            d2 = lcwVar.longitude;
        }
        return lcwVar.copy(d, d2);
    }

    public final double component1() {
        return this.latitude;
    }

    public final double component2() {
        return this.longitude;
    }

    public final lcw copy(double d, double d2) {
        return new lcw(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lcw)) {
            return false;
        }
        lcw lcwVar = (lcw) obj;
        return Double.compare(this.latitude, lcwVar.latitude) == 0 && Double.compare(this.longitude, lcwVar.longitude) == 0;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return Double.hashCode(this.longitude) + (Double.hashCode(this.latitude) * 31);
    }

    public String toString() {
        return d6e.f(this.longitude, ")", rr4.t("SimpleLocation(latitude=", this.latitude, ", longitude="));
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final lcw getEMPTY() {
            return lcw.EMPTY;
        }

        private a() {
        }
    }
}
