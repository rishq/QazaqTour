package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class el1 extends o7 {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ il1 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el1(il1 il1Var, Context context) {
        super(il1Var);
        this.d = il1Var;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public final int E() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return al1.a((PowerManager) obj) ? 2 : 1;
            default:
                mxt mxtVar = (mxt) obj;
                jox joxVar = (jox) mxtVar.d;
                LocationManager locationManager = (LocationManager) mxtVar.c;
                if (joxVar.b <= System.currentTimeMillis()) {
                    Context context = (Context) mxtVar.b;
                    Location lastKnownLocation2 = null;
                    if (b3j.t(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (b3j.t(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        k210 k210Var = k210.d;
                        if (k210Var == null) {
                            k210Var = new k210();
                            k210.d = k210Var;
                        }
                        k210 k210Var2 = k210Var;
                        k210Var2.a(jCurrentTimeMillis - CoreConstants.MILLIS_IN_ONE_DAY, location.getLatitude(), location.getLongitude());
                        k210Var2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = k210Var2.c;
                        long j2 = k210Var2.b;
                        long j3 = k210Var2.a;
                        k210Var2.a(CoreConstants.MILLIS_IN_ONE_DAY + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = k210Var2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        joxVar.a = z;
                        joxVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = joxVar.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.o7
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.o7
    public final void v() {
        byte b = this.c;
        il1 il1Var = this.d;
        switch (b) {
            case 0:
                il1Var.o(true, true);
                break;
            default:
                il1Var.o(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el1(il1 il1Var, mxt mxtVar) {
        super(il1Var);
        this.d = il1Var;
        this.e = mxtVar;
    }
}
