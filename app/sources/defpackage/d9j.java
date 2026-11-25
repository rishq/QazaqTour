package defpackage;

import android.graphics.Color;
import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d9j {
    public LocationPuck a;
    public boolean b;
    public boolean c;
    public int d;
    public float e;
    public boolean f;
    public int g;
    public int h;
    public String i;
    public String j;
    public boolean k;
    public opr l;
    public String m;

    public d9j(LocationPuck locationPuck) {
        locationPuck.getClass();
        this.a = locationPuck;
        this.d = Color.parseColor("#4A90E2");
        this.e = 10.0f;
        this.g = Color.parseColor("#4d89cff0");
        this.h = Color.parseColor("#4d89cff0");
        this.l = opr.HEADING;
    }

    public final LocationComponentSettings a() {
        return new LocationComponentSettings(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.a);
    }
}
