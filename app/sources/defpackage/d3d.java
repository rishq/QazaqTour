package defpackage;

import android.util.Log;
import defpackage.av2;
import defpackage.mr6;
import defpackage.rr4;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d3d implements bq6 {
    public final mr6 a;
    public final boolean b;
    public String c;

    public d3d(mr6 mr6Var, boolean z) {
        this.a = mr6Var;
        this.b = z;
    }

    @Override // defpackage.bq6
    public final eml a(String str) {
        return new ykg((Object) this.a.b(str), (byte) 23);
    }

    @Override // defpackage.bq6
    public final boolean b() {
        String str = this.c;
        return str != null && d(str);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.firebase.crashlytics.ndk.b] */
    @Override // defpackage.bq6
    public final synchronized void c(final String str, final long j, final av2 av2Var) throws Throwable {
        try {
            try {
                this.c = str;
                ?? r0 = new Object() { // from class: com.google.firebase.crashlytics.ndk.b
                    public final void a() throws Throwable {
                        long j2 = j;
                        av2 av2Var2 = av2Var;
                        String str2 = str;
                        String strL = rr4.l("Initializing native session: ", str2);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strL, null);
                        }
                        mr6 mr6Var = this.a.a;
                        try {
                            if (((JniNativeApi) mr6Var.b).b(mr6Var.a.getAssets(), mr6Var.c.m(str2).getCanonicalPath())) {
                                mr6Var.d(j2, str2);
                                mr6Var.e(str2, av2Var2.a);
                                mr6Var.h(str2, av2Var2.b);
                                mr6Var.f(str2, av2Var2.c);
                                return;
                            }
                        } catch (IOException e) {
                            Log.e("FirebaseCrashlytics", "Error initializing Crashlytics NDK", e);
                        }
                        Log.w("FirebaseCrashlytics", "Failed to initialize Crashlytics NDK for session " + str2, null);
                    }
                };
                if (this.b) {
                    r0.a();
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // defpackage.bq6
    public final boolean d(String str) {
        k930 k930Var = this.a.b(str).a;
        if (k930Var == null) {
            return false;
        }
        File file = (File) k930Var.c;
        return (file != null && file.exists()) || ((fq6) k930Var.d) != null;
    }
}
