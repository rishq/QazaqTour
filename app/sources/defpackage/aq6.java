package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aq6 {
    public final Context a;
    public final c78 b;
    public final s39 c;
    public final long d;
    public k930 e;
    public k930 f;
    public boolean g;
    public xp6 h;
    public final x9g i;
    public final lxc j;
    public final uc0 k;
    public final uc0 l;
    public final up6 m;
    public final cq6 n;
    public final c6j o;
    public final ko40 p;

    public aq6(a3d a3dVar, x9g x9gVar, cq6 cq6Var, c78 c78Var, uc0 uc0Var, uc0 uc0Var2, lxc lxcVar, up6 up6Var, c6j c6jVar, ko40 ko40Var) {
        this.b = c78Var;
        a3dVar.a();
        this.a = a3dVar.a;
        this.i = x9gVar;
        this.n = cq6Var;
        this.k = uc0Var;
        this.l = uc0Var2;
        this.j = lxcVar;
        this.m = up6Var;
        this.o = c6jVar;
        this.p = ko40Var;
        this.d = System.currentTimeMillis();
        this.c = new s39((byte) 16);
    }

    public final void a(dr5 dr5Var) {
        ko40.f();
        ko40.f();
        this.e.h();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.k.b(new zp6(this));
                this.h.h();
                if (!dr5Var.g().b.a) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.h.d(dr5Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.h.i(((hey) ((AtomicReference) dr5Var.h).get()).a);
                c();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
                c();
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    public final void b(dr5 dr5Var) {
        Future<?> futureSubmit = ((jr6) this.p.c).a().submit(new s41(this, dr5Var, (byte) 29));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final void c() {
        ko40.f();
        try {
            k930 k930Var = this.e;
            lxc lxcVar = (lxc) k930Var.d;
            if (new File((File) lxcVar.c, (String) k930Var.c).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public final void d(Boolean bool) {
        Boolean boolO;
        c78 c78Var = this.b;
        synchronized (c78Var) {
            if (bool != null) {
                try {
                    c78Var.c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bool != null) {
                boolO = bool;
            } else {
                a3d a3dVar = (a3d) c78Var.e;
                a3dVar.a();
                boolO = c78Var.o(a3dVar.a);
            }
            c78Var.i = boolO;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) c78Var.d).edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (c78Var.f) {
                try {
                    boolean zP = c78Var.p();
                    boolean z = c78Var.b;
                    if (zP) {
                        if (!z) {
                            ((hey) c78Var.g).d(null);
                            c78Var.b = true;
                        }
                    } else if (z) {
                        c78Var.g = new hey();
                        c78Var.b = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void e(String str, String str2) {
        ((jr6) this.p.c).b(new er5(this, str, str2, (byte) 1));
    }
}
