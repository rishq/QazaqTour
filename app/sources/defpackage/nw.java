package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.a;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class nw {
    public gf3 a;
    public kp50 b;
    public boolean c;
    public final Object d = new Object();
    public o740 e;
    public final Context f;
    public final long g;

    public nw(Context context, long j, boolean z) {
        Context applicationContext;
        cn1.x(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f = context;
        this.c = false;
        this.g = j;
    }

    public static mw a(Context context) {
        nw nwVar = new nw(context, -1L, true);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            nwVar.d(false);
            mw mwVarF = nwVar.f();
            e(mwVarF, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            nwVar.c();
            return mwVarF;
        } catch (Throwable th) {
            try {
                e(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                nwVar.c();
                throw th2;
            }
        }
    }

    public static boolean b(Context context) {
        boolean z;
        nw nwVar = new nw(context, -1L, false);
        try {
            nwVar.d(false);
            cn1.w("Calling this from your main thread can lead to deadlock");
            synchronized (nwVar) {
                try {
                    if (!nwVar.c) {
                        synchronized (nwVar.d) {
                            o740 o740Var = nwVar.e;
                            if (o740Var == null || !o740Var.e) {
                                throw new IOException("AdvertisingIdClient is not connected.");
                            }
                        }
                        try {
                            nwVar.d(false);
                            if (!nwVar.c) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                        }
                    }
                    cn1.x(nwVar.a);
                    cn1.x(nwVar.b);
                    try {
                        g350 g350Var = (g350) nwVar.b;
                        g350Var.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel parcelG0 = g350Var.g0(6, parcelObtain);
                        int i = mq40.a;
                        z = parcelG0.readInt() != 0;
                        parcelG0.recycle();
                    } catch (RemoteException e2) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            nwVar.g();
            nwVar.c();
            return z;
        } catch (Throwable th2) {
            nwVar.c();
            throw th2;
        }
    }

    public static void e(mw mwVar, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (mwVar != null) {
                map.put("limit_ad_tracking", true != mwVar.b ? "0" : "1");
                String str = mwVar.a;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new ec9(map, (byte) 3).start();
        }
    }

    public final void c() {
        cn1.w("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f == null || this.a == null) {
                    return;
                }
                try {
                    if (this.c) {
                        d36.b().c(this.f, this.a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.c = false;
                this.b = null;
                this.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(boolean z) {
        cn1.w("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.c) {
                    c();
                }
                Context context = this.f;
                try {
                    context.getPackageManager().getPackageInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 0);
                    int iIsGooglePlayServicesAvailable = a.getInstance().isGooglePlayServicesAvailable(context, 12451000);
                    if (iIsGooglePlayServicesAvailable != 0 && iIsGooglePlayServicesAvailable != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    gf3 gf3Var = new gf3();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!d36.b().a(context, intent, gf3Var, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.a = gf3Var;
                        try {
                            IBinder iBinderA = gf3Var.a();
                            int i = jf50.b;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.b = iInterfaceQueryLocalInterface instanceof kp50 ? (kp50) iInterfaceQueryLocalInterface : new g350(iBinderA);
                            this.c = true;
                            if (z) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final mw f() {
        mw mwVar;
        cn1.w("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.c) {
                    synchronized (this.d) {
                        o740 o740Var = this.e;
                        if (o740Var == null || !o740Var.e) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                cn1.x(this.a);
                cn1.x(this.b);
                try {
                    g350 g350Var = (g350) this.b;
                    g350Var.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    Parcel parcelG0 = g350Var.g0(1, parcelObtain);
                    String string = parcelG0.readString();
                    parcelG0.recycle();
                    g350 g350Var2 = (g350) this.b;
                    g350Var2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = mq40.a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelG1 = g350Var2.g0(2, parcelObtain2);
                    boolean z = parcelG1.readInt() != 0;
                    parcelG1.recycle();
                    mwVar = new mw(string, z);
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return mwVar;
    }

    public final void finalize() throws Throwable {
        c();
        super.finalize();
    }

    public final void g() {
        synchronized (this.d) {
            o740 o740Var = this.e;
            if (o740Var != null) {
                o740Var.d.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new o740(this, j);
            }
        }
    }
}
