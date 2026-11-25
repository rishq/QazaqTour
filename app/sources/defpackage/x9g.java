package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x9g {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final pq8 a;
    public final Context b;
    public final String c;
    public final n3d d;
    public final c78 e;
    public pt2 f;

    public x9g(Context context, String str, n3d n3dVar, c78 c78Var) {
        if (context == null) {
            k530.l("appContext must not be null");
            throw null;
        }
        if (str == null) {
            k530.l("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = n3dVar;
        this.e = c78Var;
        this.a = new pq8((byte) 1);
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final i3d b(boolean z) {
        String str;
        ko40.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        n3d n3dVar = this.d;
        String str2 = null;
        if (z) {
            try {
                str = ((rt2) Tasks.a(((m3d) n3dVar).d(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.a(((m3d) n3dVar).c(), 10000L, timeUnit);
        } catch (Exception e2) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e2);
        }
        return new i3d(str2, str);
    }

    public final synchronized pt2 c() {
        String str;
        pt2 pt2Var = this.f;
        if (pt2Var != null && (pt2Var.b != null || !this.e.p())) {
            return this.f;
        }
        hct hctVar = hct.l;
        hctVar.C("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        hctVar.C("Cached Firebase Installation ID: " + string);
        if (this.e.p()) {
            i3d i3dVarB = b(false);
            hctVar.C("Fetched Firebase Installation ID: " + i3dVarB.a);
            if (i3dVarB.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                i3dVarB = new i3d(str, null);
            }
            if (Objects.equals(i3dVarB.a, string)) {
                this.f = new pt2(sharedPreferences.getString("crashlytics.installation.id", null), i3dVarB.a, i3dVarB.b);
            } else {
                this.f = new pt2(a(sharedPreferences, i3dVarB.a), i3dVarB.a, i3dVarB.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new pt2(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f = new pt2(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        hctVar.C("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        pq8 pq8Var = this.a;
        Context context = this.b;
        synchronized (pq8Var) {
            try {
                String str2 = pq8Var.b;
                if (str2 == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    str2 = installerPackageName;
                    pq8Var.b = str2;
                }
                str = "".equals(str2) ? null : pq8Var.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
