package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mnb {
    public final qbw a;
    public final double b;
    public final double c;

    public mnb(Location location, qbw qbwVar) {
        this.a = qbwVar;
        if (location == null || location == daj.n) {
            this.b = 0.0d;
            this.c = 0.0d;
        } else {
            this.b = location.getLatitude();
            this.c = location.getLongitude();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[RETURN] */
    public final boolean equals(Object obj) {
        mnb mnbVar = obj instanceof mnb ? (mnb) obj : null;
        if (mnbVar != null) {
            qbw qbwVar = mnbVar.a;
            qbw qbwVar2 = this.a;
            if (qbwVar2 == null && qbwVar == null) {
                double d = mnbVar.b;
                double d2 = mnbVar.c;
                Location location = new Location("");
                location.setLatitude(this.b);
                location.setLongitude(this.c);
                Location location2 = new Location("");
                location2.setLatitude(d);
                location2.setLongitude(d2);
                if (location.distanceTo(location2) < 5000.0d) {
                    return true;
                }
            } else {
                if ((qbwVar2 != null) == (qbwVar != null) && qbwVar2 == qbwVar) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        qbw qbwVar = this.a;
        return Double.hashCode(this.c) + jg3.a(this.b, (qbwVar != null ? qbwVar.hashCode() : 0) * 961, 31);
    }
}
