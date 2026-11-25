package defpackage;

import android.location.Location;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ov3 {
    public final Location a = new Location("Calculate2DimensionalGeodeticDistanceAndroid-from");
    public final Location b = new Location("Calculate2DimensionalGeodeticDistanceAndroid-to");

    public final double a(vie vieVar, vie vieVar2) {
        vieVar.getClass();
        vieVar2.getClass();
        double d = vieVar.b;
        Location location = this.a;
        location.setLatitude(d);
        location.setLongitude(vieVar.c);
        double d2 = vieVar2.b;
        Location location2 = this.b;
        location2.setLatitude(d2);
        location2.setLongitude(vieVar2.c);
        return location.distanceTo(location2);
    }
}
