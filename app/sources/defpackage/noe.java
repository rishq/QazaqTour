package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.common.GoogleApiAvailability;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class noe {
    public final Context a;
    public final s9 b;
    public final g0r c;
    public final moe d;
    public final s0o e;

    public noe(Context context, s9 s9Var, g0r g0rVar, moe moeVar, s0o s0oVar) {
        s9Var.getClass();
        g0rVar.getClass();
        moeVar.getClass();
        s0oVar.getClass();
        this.a = context;
        this.b = s9Var;
        this.c = g0rVar;
        this.d = moeVar;
        this.e = s0oVar;
    }

    public static void e(File file, StringBuilder sb) {
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory()) {
                    sb.append("Files in: " + file.getAbsolutePath() + "\n");
                    File[] fileArrListFiles = file.listFiles();
                    long length = 0;
                    if (fileArrListFiles != null) {
                        for (File file2 : w52.v(fileArrListFiles)) {
                            if (file2.isDirectory()) {
                                e(file2, sb);
                            } else {
                                sb.append("File: " + file2.getAbsolutePath() + " - " + file2.length() + "\n");
                                length += file2.length();
                            }
                        }
                    }
                    sb.append("Total size in " + file.getAbsolutePath() + " - " + length + "\n");
                }
            } catch (Exception e) {
                y.b("GetDeviceInformation", "Error logging file sizes", e);
            }
        }
    }

    public final void a(StringBuilder sb) throws PackageManager.NameNotFoundException {
        sb.append("Device: " + Build.DEVICE + "\n");
        sb.append("Manufacturer: " + Build.MANUFACTURER + "\n");
        sb.append("Model: " + Build.MODEL + "\n");
        sb.append("OS SDK: " + Build.VERSION.SDK_INT + "\n");
        try {
            sb.append("JVM Version: " + System.getProperty("java.vm.version"));
        } catch (Exception e) {
            sb.append("JVM Version: unknown: " + e.getMessage() + "\n");
        }
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        googleApiAvailability.getClass();
        Context context = this.a;
        sb.append(fbu.e(GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE, googleApiAvailability.isGooglePlayServicesAvailable(context), "Google play API version: ", " availability status: ", "\n"));
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager != null) {
            sb.append("Power saving mode: " + powerManager.isPowerSaveMode() + "\n");
            sb.append("Ignoring Battery Optimization: " + powerManager.isIgnoringBatteryOptimizations(context.getPackageName()) + "\n");
            sb.append("Device idle mode: " + powerManager.isDeviceIdleMode() + "\n");
        }
        Object systemService2 = context.getSystemService("location");
        systemService2.getClass();
        LocationManager locationManager = (LocationManager) systemService2;
        List<String> allProviders = locationManager.getAllProviders();
        allProviders.getClass();
        for (String str : allProviders) {
            sb.append("Provider " + str + ": " + locationManager.isProviderEnabled(str) + "\n");
        }
        try {
            s93 s93VarJ0 = khg.j0(context);
            if (s93VarJ0 != null) {
                sb.append("Battery charging: " + s93VarJ0.b() + "\n");
                sb.append("Battery level: " + s93VarJ0.a() + "\n");
            }
        } catch (Exception e2) {
            sb.append("Battery status: unknown: " + e2.getMessage() + "\n");
        }
        PackageManager packageManager = context.getPackageManager();
        boolean z = false;
        if (packageManager != null) {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                sb.append(jwo.j(packageInfo.versionCode, "Application version: ", packageInfo.versionName, " (", ")\n"));
            } else {
                sb.append("No package info available\n");
            }
        } else {
            sb.append("PackageManager is NULL\n");
        }
        Object systemService3 = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService3 instanceof ConnectivityManager ? (ConnectivityManager) systemService3 : null;
        if (connectivityManager != null) {
            sb.append("Network Connectivity: " + this.e.isConnected() + "\n");
            sb.append("Wifi Connectivity: " + p0n.f(connectivityManager) + "\n");
        } else {
            sb.append("ConnectivityManager is NULL\n");
        }
        boolean z2 = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
        boolean z3 = context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0) {
            z = true;
        }
        StringBuilder sbE = phd.e("has READ_EXTERNAL permission: ", z2, "; has WRITE_EXTERNAL permission: ", z3, ", has READ_MEDIA_IMAGES permission: ");
        sbE.append(z);
        y.e("GetDeviceInformation", sbE.toString());
    }

    public final String b() {
        Context context = this.a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null) {
                return "(" + Build.VERSION.SDK_INT + ")";
            }
            return packageInfo.versionName + "(" + Build.VERSION.SDK_INT + ")";
        } catch (Exception e) {
            return d6e.B("(exception : ", e.getMessage(), ")");
        }
    }

    public final String c(boolean z, boolean z2) {
        File file;
        Context context = this.a;
        g0r g0rVar = this.c;
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("Free Memory: " + Runtime.getRuntime().freeMemory() + "\n");
            sb.append("Starting Process: " + Process.myPid() + "\n");
            sb.append("Process: " + Process.myPid() + "\n");
            if (z) {
                a(sb);
            }
            Object systemService = context.getSystemService(ggz.ACTIVITY);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                sb.append("Memory Class: " + activityManager.getMemoryClass() + "\n");
                sb.append("Large Memory Class: " + activityManager.getLargeMemoryClass() + "\n");
            }
            new vz(sb, (byte) 10).invoke(this.b.a.k);
            sb.append("Metric: " + g0rVar.e() + "\n");
            sb.append("Tracking Mode: " + g0rVar.b() + "\n");
            Resources resources = g0rVar.b;
            String string = resources.getString(R.string.preference_key_download_preferred_network);
            string.getClass();
            String string2 = g0rVar.a.getString(string, resources.getString(R.string.download_over_default_value));
            string2.getClass();
            sb.append("Map Download Network: " + string2 + "\n");
            sb.append("Display speed: " + g0rVar.a() + "\n");
            q0e q0eVar = ((v78) this.d).e;
            if (q0eVar != null) {
                sb.append("DataManager Database is present.\n");
                sb.append("WAL: " + q0eVar.m() + "\n");
                sb.append("InTransaction: " + q0eVar.X0() + "\n");
                if (q0eVar.isOpen()) {
                    sb.append("Database is open.\n");
                } else {
                    sb.append("DataManager Database is NOT OPEN.\n");
                }
            } else {
                sb.append("DataManager Database is NULL.\n");
            }
        } catch (Exception e) {
            y.b("GetDeviceInformation", "Unable to log environmental variables", e);
        }
        if (z2) {
            sb.append("\n\nInternal Files:\n");
            File filesDir = context.getFilesDir();
            File parentFile = filesDir != null ? filesDir.getParentFile() : null;
            while (true) {
                File file2 = parentFile;
                file = filesDir;
                filesDir = file2;
                if (filesDir == null || !filesDir.canRead()) {
                    break;
                }
                parentFile = filesDir.getParentFile();
            }
            e(file, sb);
            sb.append("\nExternal Files:\n");
            e(context.getExternalFilesDir(null), sb);
        }
        return sb.toString();
    }
}
