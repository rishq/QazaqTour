package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzazw;
import com.google.android.gms.internal.ads.zzbqr;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.internal.ads.zzgmm;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.logging.Logger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mh9 implements Callable {
    public final /* synthetic */ byte b;
    public final Object c;

    public mh9(View view) {
        this.b = (byte) 3;
        this.c = new WeakReference(view);
    }

    private final Object a() {
        Bundle bundle;
        gz30 gz30Var;
        do60 do60Var;
        int i;
        nd40 nd40Var = (nd40) this.c;
        ua3 ua3Var = nd40Var.e;
        synchronized (ua3Var.a) {
            try {
                if (ua3Var.b == 3) {
                    return null;
                }
                boolean z = true;
                boolean z2 = ua3Var.b == 1;
                if (TextUtils.isEmpty(null)) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle.putString("accountName", null);
                    tq40.b(ua3Var.B.longValue(), bundle, ua3Var.c, ua3Var.d);
                }
                do60 do60Var2 = do60.REASON_UNSPECIFIED;
                synchronized (ua3Var.a) {
                    gz30Var = ua3Var.i;
                }
                ua3 ua3Var2 = nd40Var.e;
                if (gz30Var == null) {
                    ua3Var2.m(0);
                    do60 do60Var3 = do60.SERVICE_RESET_TO_NULL;
                    db3 db3Var = cw40.j;
                    ua3Var2.l(db3Var, do60Var3);
                    nd40Var.e(db3Var);
                    return null;
                }
                String packageName = ua3Var2.g.getPackageName();
                int i2 = 3;
                int i3 = 25;
                while (true) {
                    if (i3 < 3) {
                        i3 = 0;
                        break;
                    }
                    if (bundle == null) {
                        try {
                            yx30 yx30Var = (yx30) gz30Var;
                            Parcel parcelC2 = yx30Var.C2();
                            parcelC2.writeInt(i3);
                            parcelC2.writeString(packageName);
                            parcelC2.writeString("subs");
                            Parcel parcelU2 = yx30Var.U2(1, parcelC2);
                            i2 = parcelU2.readInt();
                            parcelU2.recycle();
                        } catch (Exception e) {
                            tq40.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                            boolean z3 = e instanceof DeadObjectException;
                            if (z3) {
                                do60Var = do60.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
                            } else if (e instanceof RemoteException) {
                                do60Var = do60.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
                            } else {
                                do60Var = e instanceof SecurityException ? do60.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : do60.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                            }
                            String strA = do60Var.equals(do60.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? nu40.a(e) : null;
                            nd40Var.e.m(0);
                            nd40Var.d(z3 ? cw40.j : cw40.h, do60Var, strA, z2);
                            nd40Var.e(z3 ? cw40.j : cw40.h);
                            return null;
                        }
                    } else {
                        yx30 yx30Var2 = (yx30) gz30Var;
                        Parcel parcelC3 = yx30Var2.C2();
                        parcelC3.writeInt(i3);
                        parcelC3.writeString(packageName);
                        parcelC3.writeString("subs");
                        u140.c(parcelC3, bundle);
                        Parcel parcelU3 = yx30Var2.U2(10, parcelC3);
                        i2 = parcelU3.readInt();
                        parcelU3.recycle();
                    }
                    if (i2 == 0) {
                        tq40.g("BillingClient", "highestLevelSupportedForSubs: " + i3);
                        break;
                    }
                    i3--;
                }
                ua3Var2.k = i3 >= 3;
                if (i3 < 3) {
                    do60Var2 = do60.SUBSCRIPTIONS_NOT_SUPPORTED;
                    tq40.g("BillingClient", "In-app billing API does not support subscription on this device.");
                }
                for (int i4 = 25; i4 >= 3; i4--) {
                    if (bundle == null) {
                        yx30 yx30Var3 = (yx30) gz30Var;
                        Parcel parcelC4 = yx30Var3.C2();
                        parcelC4.writeInt(i4);
                        parcelC4.writeString(packageName);
                        parcelC4.writeString("inapp");
                        Parcel parcelU4 = yx30Var3.U2(1, parcelC4);
                        i = parcelU4.readInt();
                        parcelU4.recycle();
                    } else {
                        yx30 yx30Var4 = (yx30) gz30Var;
                        Parcel parcelC5 = yx30Var4.C2();
                        parcelC5.writeInt(i4);
                        parcelC5.writeString(packageName);
                        parcelC5.writeString("inapp");
                        u140.c(parcelC5, bundle);
                        Parcel parcelU5 = yx30Var4.U2(10, parcelC5);
                        i = parcelU5.readInt();
                        parcelU5.recycle();
                    }
                    i2 = i;
                    if (i2 == 0) {
                        ua3Var2.l = i4;
                        tq40.g("BillingClient", "mHighestLevelSupportedForInApp: " + i4);
                        break;
                    }
                }
                int i5 = ua3Var2.l;
                ua3Var2.l = i5;
                ua3Var2.x = i5 >= 26;
                ua3Var2.w = i5 >= 24;
                ua3Var2.v = i5 >= 21;
                ua3Var2.u = i5 >= 20;
                ua3Var2.t = i5 >= 19;
                ua3Var2.s = i5 >= 18;
                ua3Var2.r = i5 >= 17;
                ua3Var2.q = i5 >= 16;
                ua3Var2.p = i5 >= 15;
                ua3Var2.o = i5 >= 14;
                ua3Var2.n = i5 >= 9;
                if (i5 < 6) {
                    z = false;
                }
                ua3Var2.m = z;
                if (i5 < 3) {
                    do60Var2 = do60.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                    tq40.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                }
                if (i2 == 0) {
                    synchronized (ua3Var2.a) {
                        try {
                            if (ua3Var2.b != 3) {
                                ua3Var2.m(2);
                                d9b d9bVar = ua3Var2.f != null ? ua3Var2.f : null;
                                if (d9bVar != null) {
                                    d9bVar.u(ua3Var2.v);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    ua3Var2.m(0);
                }
                if (i2 != 0) {
                    db3 db3Var2 = cw40.b;
                    nd40Var.d(db3Var2, do60Var2, null, z2);
                    nd40Var.e(db3Var2);
                    return null;
                }
                try {
                    Long lC = nd40Var.c(z2);
                    if (z2) {
                        mn60 mn60VarZ = wn60.z();
                        mn60VarZ.d(6);
                        er60 er60VarX = ir60.x();
                        er60VarX.c(false);
                        er60VarX.d();
                        if (lC != null) {
                            long jLongValue = lC.longValue();
                            er60VarX.b();
                            ir60.v((ir60) er60VarX.c, jLongValue);
                        }
                        ua3 ua3Var3 = nd40Var.e;
                        mn60VarZ.c(er60VarX);
                        ua3Var3.k((wn60) mn60VarZ.a());
                    } else {
                        mq60 mq60VarV = qq60.v();
                        yn60 yn60VarY = ho60.y();
                        yn60VarY.e(0);
                        mq60VarV.b();
                        qq60.t((qq60) mq60VarV.c, (ho60) yn60VarY.a());
                        if (lC != null) {
                            long jLongValue2 = lC.longValue();
                            mq60VarV.b();
                            qq60.u((qq60) mq60VarV.c, jLongValue2);
                        }
                        nd40Var.e.h.S((qq60) mq60VarV.a());
                    }
                } catch (Throwable th2) {
                    tq40.i("BillingClient", "Unable to log.", th2);
                }
                nd40Var.e(cw40.i);
                return null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private final Object b() {
        byte[] byteArray;
        d760 d760VarA;
        fk50 fk50Var = (fk50) this.c;
        qa40 qa40Var = xa40.G6;
        wa40 wa40Var = qb40.d.c;
        byte b = 0;
        String strEncodeToString = null;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            dq50 dq50Var = fk50Var.b;
            if (fk50Var.c != 2) {
                String strQ = p2j.Q(dq50Var.d);
                if (((Boolean) wa40Var.a(xa40.H6)).booleanValue() ? Arrays.asList(((String) wa40Var.a(xa40.I6)).split(",")).contains(p2j.P(strQ)) : Objects.equals(strQ, "requester_type_2")) {
                    try {
                        db60 db60Var = db60.b;
                        synchronized (db60Var) {
                            if (!db60Var.a.containsKey("AES128_GCM")) {
                                throw new GeneralSecurityException("Name AES128_GCM does not exist");
                            }
                            d760VarA = (d760) db60Var.a.get("AES128_GCM");
                        }
                        if (d760VarA == null) {
                            try {
                                d760VarA = hf50.a(((we60) ((tb60) fb60.b.d(null)).d).c());
                            } catch (GeneralSecurityException e) {
                                throw new zzgmm("Parsing parameters failed in getProto(). You probably want to call some Tink register function for null", e);
                            }
                        }
                        xd50 xd50VarF = xd50.f(d760VarA);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bf60 bf60Var = (bf60) xd50VarF.c;
                            try {
                                int iA = bf60Var.a(null);
                                Logger logger = hh60.b;
                                if (iA > 4096) {
                                    iA = 4096;
                                }
                                gh60 gh60Var = new gh60(byteArrayOutputStream, iA);
                                bf60Var.t(gh60Var);
                                if (gh60Var.f > 0) {
                                    gh60Var.v();
                                }
                                byteArrayOutputStream.close();
                                byteArray = byteArrayOutputStream.toByteArray();
                                strEncodeToString = Base64.encodeToString(byteArray, 11);
                            } catch (Throwable th) {
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                            throw new GeneralSecurityException("Serialize keyset failed");
                        }
                    } catch (GeneralSecurityException e2) {
                        zvz.N("Failed to generate key".concat(e2.toString()));
                        g470.A.g.h("CryptoUtils.generateKey", e2);
                        byteArray = new byte[0];
                    }
                }
            }
        }
        return new gk50(strEncodeToString, b);
    }

    private final Object c() {
        boolean z;
        int i;
        int streamMaxVolume;
        AudioManager audioManager = (AudioManager) ((mk50) this.c).c.getSystemService(ContentType.Audio.TYPE);
        g470 g470Var = g470.A;
        float fA = g470Var.h.a();
        kr30 kr30Var = g470Var.h;
        synchronized (kr30Var) {
            z = kr30Var.a;
        }
        if (audioManager == null) {
            return new xk50(-1, false, false, -1, -1, -1, -1, -1, fA, z, true);
        }
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int streamVolume = audioManager.getStreamVolume(3);
        if (((Boolean) qb40.d.c.a(xa40.Ea)).booleanValue()) {
            int streamMinVolume = audioManager.getStreamMinVolume(3);
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
            i = streamMinVolume;
        } else {
            i = -1;
            streamMaxVolume = -1;
        }
        return new xk50(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, i, streamMaxVolume, audioManager.getRingerMode(), audioManager.getStreamVolume(2), fA, z, false);
    }

    private final Object d() throws Throwable {
        Throwable th;
        String str;
        String str2;
        boolean z;
        ck50 ck50Var = (ck50) this.c;
        ec50 ec50Var = (ec50) ck50Var.c;
        synchronized (ec50Var) {
            try {
                qa40 qa40Var = xa40.C8;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    try {
                        if (ec50Var.g()) {
                            long j = ec50Var.q;
                            g470.A.getClass();
                            if (j < System.currentTimeMillis() / 1000) {
                                ec50Var.o = "{}";
                                ec50Var.q = Long.MAX_VALUE;
                                str = "";
                            } else if (!ec50Var.o.equals("{}")) {
                                str = ec50Var.o;
                            }
                        }
                        str = "";
                    } catch (Throwable th2) {
                        th = th2;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            th = th3;
                        }
                    }
                } else {
                    str = "";
                }
                synchronized (ec50Var) {
                    str2 = str;
                    z = ec50Var.s;
                }
                boolean zG = g470.A.m.g();
                ec50 ec50Var2 = (ec50) ck50Var.c;
                return new tl50(str2, z, zG, ec50Var2.p != null, ec50Var2.w < ((Long) qb40Var.c.a(xa40.X8)).longValue());
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0381  */
    /* JADX WARN: Code duplicated, block: B:15:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0060 A[Catch: IOException -> 0x0047, TryCatch #9 {IOException -> 0x0047, blocks: (B:5:0x0014, B:7:0x002e, B:9:0x0040, B:13:0x004c, B:18:0x0072, B:19:0x0095, B:28:0x00a4, B:30:0x00b6, B:32:0x00cc, B:34:0x00d5, B:39:0x00f7, B:41:0x0115, B:42:0x0135, B:51:0x014c, B:59:0x0166, B:57:0x0162, B:48:0x0148, B:37:0x00e7, B:26:0x00a2, B:16:0x0060, B:52:0x014d, B:53:0x015b, B:21:0x0099, B:22:0x009d, B:43:0x0136, B:44:0x0144), top: B:346:0x0014, inners: #0, #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0072 A[Catch: IOException -> 0x0047, PHI: r5
  0x0072: PHI (r5v33 qb40) = (r5v16 qb40), (r5v34 qb40) binds: [B:17:0x0070, B:14:0x005c] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {IOException -> 0x0047, blocks: (B:5:0x0014, B:7:0x002e, B:9:0x0040, B:13:0x004c, B:18:0x0072, B:19:0x0095, B:28:0x00a4, B:30:0x00b6, B:32:0x00cc, B:34:0x00d5, B:39:0x00f7, B:41:0x0115, B:42:0x0135, B:51:0x014c, B:59:0x0166, B:57:0x0162, B:48:0x0148, B:37:0x00e7, B:26:0x00a2, B:16:0x0060, B:52:0x014d, B:53:0x015b, B:21:0x0099, B:22:0x009d, B:43:0x0136, B:44:0x0144), top: B:346:0x0014, inners: #0, #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
    /* JADX WARN: Code duplicated, block: B:328:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7 A[Catch: IOException -> 0x0047, TryCatch #9 {IOException -> 0x0047, blocks: (B:5:0x0014, B:7:0x002e, B:9:0x0040, B:13:0x004c, B:18:0x0072, B:19:0x0095, B:28:0x00a4, B:30:0x00b6, B:32:0x00cc, B:34:0x00d5, B:39:0x00f7, B:41:0x0115, B:42:0x0135, B:51:0x014c, B:59:0x0166, B:57:0x0162, B:48:0x0148, B:37:0x00e7, B:26:0x00a2, B:16:0x0060, B:52:0x014d, B:53:0x015b, B:21:0x0099, B:22:0x009d, B:43:0x0136, B:44:0x0144), top: B:346:0x0014, inners: #0, #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f7 A[Catch: IOException -> 0x0047, TryCatch #9 {IOException -> 0x0047, blocks: (B:5:0x0014, B:7:0x002e, B:9:0x0040, B:13:0x004c, B:18:0x0072, B:19:0x0095, B:28:0x00a4, B:30:0x00b6, B:32:0x00cc, B:34:0x00d5, B:39:0x00f7, B:41:0x0115, B:42:0x0135, B:51:0x014c, B:59:0x0166, B:57:0x0162, B:48:0x0148, B:37:0x00e7, B:26:0x00a2, B:16:0x0060, B:52:0x014d, B:53:0x015b, B:21:0x0099, B:22:0x009d, B:43:0x0136, B:44:0x0144), top: B:346:0x0014, inners: #0, #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0115 A[Catch: IOException -> 0x0047, TryCatch #9 {IOException -> 0x0047, blocks: (B:5:0x0014, B:7:0x002e, B:9:0x0040, B:13:0x004c, B:18:0x0072, B:19:0x0095, B:28:0x00a4, B:30:0x00b6, B:32:0x00cc, B:34:0x00d5, B:39:0x00f7, B:41:0x0115, B:42:0x0135, B:51:0x014c, B:59:0x0166, B:57:0x0162, B:48:0x0148, B:37:0x00e7, B:26:0x00a2, B:16:0x0060, B:52:0x014d, B:53:0x015b, B:21:0x0099, B:22:0x009d, B:43:0x0136, B:44:0x0144), top: B:346:0x0014, inners: #0, #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j;
        int intExtra;
        boolean zIsCharging;
        int intExtra2;
        JSONObject jSONObject;
        edj edjVarA;
        qa40 qa40Var;
        qb40 qb40Var;
        edj edjVar;
        boolean z;
        boolean z2;
        nx50 nx50VarG;
        kx50 kx50VarO;
        boolean z3;
        byte b = 2;
        Object objOnLoadInBackground = null;
        Boolean boolValueOf = null;
        Bundle bundle = null;
        boolean z4 = true;
        boolean z5 = true;
        z = true;
        z = true;
        z = true;
        boolean z6 = true;
        byte b2 = 0;
        switch (this.b) {
            case 0:
                synchronized (((xh9) this.c)) {
                    try {
                        xh9 xh9Var = (xh9) this.c;
                        if (xh9Var.j != null) {
                            xh9Var.w();
                            if (((xh9) this.c).h()) {
                                ((xh9) this.c).q();
                                ((xh9) this.c).l = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                ((Runnable) this.c).run();
                return null;
            case 2:
                z72 z72Var = (z72) this.c;
                z72Var.e.set(true);
                try {
                    Process.setThreadPriority(10);
                    objOnLoadInBackground = z72Var.g.onLoadInBackground();
                    Binder.flushPendingCommands();
                    z72Var.a(objOnLoadInBackground);
                    return objOnLoadInBackground;
                } catch (Throwable th2) {
                    try {
                        z72Var.d.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        z72Var.a(objOnLoadInBackground);
                        throw th3;
                    }
                }
            case 3:
                View view = (View) ((WeakReference) this.c).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return "";
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                view.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                strEncodeToString.getClass();
                return strEncodeToString;
            case 4:
                Context context = (Context) this.c;
                try {
                    return nv50.b(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            case 5:
                return a();
            case 6:
                return ((e9y) this.c).getViewSignals();
            case 7:
                Context context2 = ((lp40) this.c).e;
                int i = rm40.a;
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext != null) {
                    context2 = applicationContext;
                }
                ArrayList arrayList = new ArrayList();
                try {
                    PackageInfo packageInfoC = va30.a(context2).c(4096, context2.getApplicationInfo().packageName);
                    if (packageInfoC.requestedPermissions != null && packageInfoC.requestedPermissionsFlags != null) {
                        while (true) {
                            String[] strArr = packageInfoC.requestedPermissions;
                            if (b2 < strArr.length) {
                                if ((packageInfoC.requestedPermissionsFlags[b2] & 2) != 0) {
                                    arrayList.add(strArr[b2]);
                                }
                                b2++;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                return arrayList;
            case 8:
                je50 je50Var = ((FirebaseAnalytics) this.c).a;
                je50Var.getClass();
                t750 t750Var = new t750();
                je50Var.g(new so50(je50Var, t750Var, b2));
                return t750Var.d2(120000L);
            case 9:
                zr40 zr40Var = (zr40) this.c;
                return Boolean.valueOf(zr40Var.e.r(zr40Var.f, zr40Var.g, zr40Var));
            case 10:
                qs40 qs40Var = (qs40) this.c;
                sb60 sb60Var = g470.A.i;
                zzazw zzazwVar = qs40Var.n;
                synchronized (sb60Var.e) {
                    try {
                        j = -2;
                        if (((b740) sb60Var.h) != null) {
                            if (((z640) sb60Var.f).b()) {
                                try {
                                    b740 b740Var = (b740) sb60Var.h;
                                    Parcel parcelL0 = b740Var.l0();
                                    m540.c(parcelL0, zzazwVar);
                                    Parcel parcelI1 = b740Var.i1(3, parcelL0);
                                    long j2 = parcelI1.readLong();
                                    parcelI1.recycle();
                                    j = j2;
                                } catch (RemoteException e) {
                                    zvz.U("Unable to call into cache service.", e);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return Long.valueOf(j);
            case 11:
                CookieManager cookieManager = (CookieManager) this.c;
                return cookieManager == null ? "" : cookieManager.getCookie((String) qb40.d.c.a(xa40.P0));
            case 12:
                return ((qe50) this.c).getWritableDatabase();
            case 13:
                return ((cf50) this.c).getWritableDatabase();
            case 14:
                ak50 ak50Var = (ak50) this.c;
                ArrayList arrayList2 = new ArrayList();
                View view2 = (ViewGroup) ak50Var.e;
                while (view2 != null) {
                    Object parent = view2.getParent();
                    if (parent != null) {
                        int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view2) : -1;
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(LinkHeader.Parameters.Type, parent.getClass().getName());
                        bundle2.putInt("index_of_child", iIndexOfChild);
                        arrayList2.add(bundle2);
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                    return new bk50((Context) ak50Var.c, ((dq50) ak50Var.b).e, arrayList2, b2);
                }
                return new bk50((Context) ak50Var.c, ((dq50) ak50Var.b).e, arrayList2, b2);
            case 15:
                return b();
            case 16:
                ak50 ak50Var2 = (ak50) this.c;
                List<String> listAsList = Arrays.asList(((String) qb40.d.c.a(xa40.q1)).split(";"));
                Bundle bundle3 = new Bundle();
                for (String str : listAsList) {
                    try {
                        oq50 oq50VarB = ((o950) ak50Var2.c).b(str, new JSONObject());
                        oq50VarB.a();
                        boolean z7 = ((pb50) ak50Var2.b).b;
                        Bundle bundle4 = new Bundle();
                        if (!((Boolean) qb40.d.c.a(xa40.lb)).booleanValue() || z7) {
                            try {
                                zzbqr zzbqrVarO = oq50VarB.a.o();
                                if (zzbqrVarO != null) {
                                    try {
                                        bundle4.putString("sdk_version", zzbqrVarO.toString());
                                    } catch (zzfaw unused3) {
                                    }
                                }
                            } catch (Throwable th5) {
                                throw new zzfaw(th5);
                            }
                        }
                        try {
                            zzbqr zzbqrVarM = oq50VarB.a.m();
                            if (zzbqrVarM != null) {
                                try {
                                    bundle4.putString("adapter_version", zzbqrVarM.toString());
                                } catch (zzfaw unused4) {
                                }
                            }
                            bundle3.putBundle(str, bundle4);
                        } catch (Throwable th6) {
                            throw new zzfaw(th6);
                        }
                    } catch (zzfaw unused5) {
                    }
                }
                kk50 kk50Var = new kk50(bundle3, (byte) 0);
                if (((Boolean) qb40.d.c.a(xa40.lb)).booleanValue()) {
                    ((lk50) ak50Var2.e).b = kk50Var;
                }
                return kk50Var;
            case 17:
                ContentResolver contentResolver = (ContentResolver) this.c;
                return new pk50(Settings.Secure.getString(contentResolver, "advertising_id"), Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1, b2);
            case 18:
                hk50 hk50Var = (hk50) this.c;
                return new pk50(((dq50) hk50Var.c).j, ((np40) hk50Var.d).g, b);
            case 19:
                return vk50.b((VersionInfoParcel) ((ck50) this.c).c);
            case 20:
                return c();
            case 21:
                mk50 mk50Var = (mk50) this.c;
                double intExtra3 = -1.0d;
                if (((Boolean) qb40.d.c.a(xa40.Fb)).booleanValue()) {
                    BatteryManager batteryManager = (BatteryManager) mk50Var.c.getSystemService("batterymanager");
                    intExtra3 = batteryManager != null ? ((double) batteryManager.getIntProperty(4)) / 100.0d : -1.0d;
                    if (batteryManager != null) {
                        zIsCharging = batteryManager.isCharging();
                    } else {
                        Intent intentA = mk50Var.a();
                        if (intentA == null || ((intExtra2 = intentA.getIntExtra("status", -1)) != 2 && intExtra2 != 5)) {
                            z6 = false;
                        }
                    }
                    return new al50(intExtra3, zIsCharging);
                }
                Intent intentA2 = mk50Var.a();
                if (intentA2 == null || ((intExtra = intentA2.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
                    z6 = false;
                }
                if (intentA2 != null) {
                    intExtra3 = ((double) intentA2.getIntExtra("level", -1)) / ((double) intentA2.getIntExtra("scale", -1));
                }
                zIsCharging = z6;
                return new al50(intExtra3, zIsCharging);
            case 22:
                ak50 ak50Var3 = (ak50) this.c;
                s950 s950Var = (s950) ak50Var3.c;
                String str2 = ((dq50) ak50Var3.b).f;
                String str3 = (String) ak50Var3.e;
                s950Var.getClass();
                qa40 qa40Var2 = xa40.V3;
                wa40 wa40Var = qb40.d.c;
                if (!((Boolean) wa40Var.a(qa40Var2)).booleanValue() || str2 == null || str3 == null) {
                    jSONObject = null;
                } else {
                    if (!s950Var.d) {
                        s950Var.a();
                        if (((Boolean) wa40Var.a(xa40.W3)).booleanValue() && !s950Var.f.getAndSet(true)) {
                            g470.A.g.d().c.add(new p950(s950Var, (byte) 1));
                        }
                    }
                    Map map = (Map) s950Var.a.get(str3);
                    if (map == null) {
                        jSONObject = null;
                    } else {
                        jSONObject = (JSONObject) map.get(str2);
                        if (jSONObject == null) {
                            String strA = t950.a(s950Var.e, str2, str3);
                            if (strA != null) {
                                jSONObject = (JSONObject) map.get(strA);
                            } else {
                                jSONObject = null;
                            }
                        }
                    }
                }
                return new gl50(jSONObject, ((Boolean) wa40Var.a(xa40.X3)).booleanValue() ? s950Var.b : null, b2);
            case 23:
                Context context3 = ((mk50) this.c).c;
                m170 m170Var = g470.A.c;
                qa40 qa40Var3 = xa40.J5;
                wa40 wa40Var2 = qb40.d.c;
                String string = !((Boolean) wa40Var2.a(qa40Var3)).booleanValue() ? "" : context3.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
                String string2 = ((Boolean) wa40Var2.a(xa40.L5)).booleanValue() ? context3.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
                if (((Boolean) wa40Var2.a(xa40.K5)).booleanValue()) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context3);
                    Bundle bundle5 = new Bundle();
                    if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                        bundle5.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
                    }
                    String[] strArr2 = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
                    for (int i2 = 0; i2 < 4; i2++) {
                        String str4 = strArr2[i2];
                        if (defaultSharedPreferences.contains(str4)) {
                            bundle5.putString(str4, defaultSharedPreferences.getString(str4, null));
                        }
                    }
                    bundle = bundle5;
                }
                return new bk50(string, string2, bundle, z4 ? (byte) 1 : (byte) 0);
            case 24:
                mk50 mk50Var2 = (mk50) this.c;
                m170 m170Var2 = g470.A.c;
                Object systemService = mk50Var2.c.getSystemService("display");
                return new ql50(systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null, b2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new yj50("requester_type_2".equals(p2j.Q(((dq50) ((ck50) this.c).c).d)), (byte) 2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ak50 ak50Var4 = (ak50) this.c;
                Set set = (Set) ak50Var4.b;
                ViewGroup viewGroup = (ViewGroup) ak50Var4.e;
                qa40 qa40Var4 = xa40.B5;
                qb40 qb40Var2 = qb40.d;
                if (((Boolean) qb40Var2.c.a(qa40Var4)).booleanValue() && viewGroup != null && set.contains("banner")) {
                    return new rl50(Boolean.valueOf(viewGroup.isHardwareAccelerated()), (byte) 0);
                }
                if (((Boolean) qb40Var2.c.a(xa40.C5)).booleanValue() && set.contains("native")) {
                    Context context4 = (Context) ak50Var4.c;
                    if (context4 instanceof Activity) {
                        Activity activity = (Activity) context4;
                        Window window = activity.getWindow();
                        if (window == null || (window.getAttributes().flags & 16777216) == 0) {
                            try {
                                if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) == 0) {
                                    z5 = false;
                                }
                                boolValueOf = Boolean.valueOf(z5);
                                break;
                            } catch (PackageManager.NameNotFoundException unused6) {
                            }
                        } else {
                            boolValueOf = Boolean.TRUE;
                        }
                        return new rl50(boolValueOf, (byte) 0);
                    }
                }
                return new rl50(null, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return d();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ak50 ak50Var5 = (ak50) this.c;
                return new bk50((dq50) ak50Var5.b, (PackageInfo) ak50Var5.c, (mp60) ak50Var5.e, b);
            default:
                ak50 ak50Var6 = (ak50) this.c;
                try {
                    Context context5 = (Context) ak50Var6.c;
                    boolean zA = ((dq50) ak50Var6.b).a();
                    edj edjVar2 = new edj((byte) 11);
                    edj edjVar3 = new edj((byte) 11);
                    if (zA) {
                        if (!((Boolean) qb40.d.c.a(xa40.a3)).booleanValue()) {
                            return new bm50(true);
                        }
                    }
                    if (zA) {
                        if (zA) {
                            qa40Var = xa40.Y2;
                            qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                mx50 mx50VarF = mx50.f(context5);
                                long jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                boolean zK = g470.A.g.d().k();
                                mx50VarF.getClass();
                                synchronized (mx50.class) {
                                    edjVarA = mx50VarF.a(null, jLongValue, null, zK);
                                }
                            }
                        }
                        edjVarA = edjVar2;
                    } else {
                        qa40 qa40Var5 = xa40.W2;
                        qb40Var = qb40.d;
                        if (((Boolean) qb40Var.c.a(qa40Var5)).booleanValue()) {
                            mx50 mx50VarF2 = mx50.f(context5);
                            long jLongValue2 = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                            boolean zK2 = g470.A.g.d().k();
                            mx50VarF2.getClass();
                            synchronized (mx50.class) {
                                edjVarA = mx50VarF2.a(null, jLongValue2, null, zK2);
                            }
                        } else {
                            if (zA) {
                                qa40Var = xa40.Y2;
                                qb40Var = qb40.d;
                                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                    mx50 mx50VarF3 = mx50.f(context5);
                                    long jLongValue3 = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                    boolean zK3 = g470.A.g.d().k();
                                    mx50VarF3.getClass();
                                    synchronized (mx50.class) {
                                        break;
                                    }
                                    edjVarA = mx50VarF3.a(null, jLongValue3, null, zK3);
                                }
                            }
                            edjVarA = edjVar2;
                        }
                    }
                    qa40 qa40Var6 = xa40.e3;
                    qb40 qb40Var3 = qb40.d;
                    if (((Boolean) qb40Var3.c.a(qa40Var6)).booleanValue()) {
                        if (((VersionInfoParcel) ak50Var6.e).d < ((Integer) qb40Var3.c.a(xa40.d3)).intValue()) {
                            nx50.g(context5).h();
                        }
                    }
                    if (!zA) {
                        if (((Boolean) qb40Var3.c.a(xa40.X2)).booleanValue()) {
                            nx50VarG = nx50.g(context5);
                            kx50VarO = kx50.O(context5);
                            if (((VersionInfoParcel) ak50Var6.e).d >= ((Integer) qb40Var3.c.a(xa40.d3)).intValue()) {
                                edjVar3 = nx50VarG.f(((Long) qb40Var3.c.a(xa40.i3)).longValue(), g470.A.g.d().k());
                                synchronized (kx50.class) {
                                    z3 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_publisher_option", true);
                                }
                            } else {
                                z3 = true;
                            }
                            synchronized (kx50.class) {
                                z = z3;
                                edjVar = edjVar3;
                                z2 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_user_option", true);
                            }
                        } else {
                            if (zA) {
                                if (((Boolean) qb40Var3.c.a(xa40.Z2)).booleanValue()) {
                                    nx50VarG = nx50.g(context5);
                                    kx50VarO = kx50.O(context5);
                                    if (((VersionInfoParcel) ak50Var6.e).d >= ((Integer) qb40Var3.c.a(xa40.d3)).intValue()) {
                                        edjVar3 = nx50VarG.f(((Long) qb40Var3.c.a(xa40.i3)).longValue(), g470.A.g.d().k());
                                        synchronized (kx50.class) {
                                            z3 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_publisher_option", true);
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                    synchronized (kx50.class) {
                                        break;
                                    }
                                    z = z3;
                                    edjVar = edjVar3;
                                    z2 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_user_option", true);
                                }
                            }
                            edjVar = edjVar3;
                            z = true;
                            z2 = true;
                        }
                        break;
                    } else {
                        if (zA) {
                            if (((Boolean) qb40Var3.c.a(xa40.Z2)).booleanValue()) {
                                nx50VarG = nx50.g(context5);
                                kx50VarO = kx50.O(context5);
                                if (((VersionInfoParcel) ak50Var6.e).d >= ((Integer) qb40Var3.c.a(xa40.d3)).intValue()) {
                                    edjVar3 = nx50VarG.f(((Long) qb40Var3.c.a(xa40.i3)).longValue(), g470.A.g.d().k());
                                    synchronized (kx50.class) {
                                        z3 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_publisher_option", true);
                                    }
                                } else {
                                    z3 = true;
                                }
                                synchronized (kx50.class) {
                                    z = z3;
                                    edjVar = edjVar3;
                                    z2 = ((SharedPreferences) ((f000) kx50VarO.c).d).getBoolean("paidv2_user_option", true);
                                }
                            }
                        }
                        edjVar = edjVar3;
                        z = true;
                        z2 = true;
                    }
                    return new bm50(edjVarA, edjVar, z, z2, zA);
                } catch (IOException e2) {
                    g470.A.g.h("PerAppIdSignal", e2);
                    return new bm50(((dq50) ak50Var6.b).a());
                }
        }
    }

    public /* synthetic */ mh9(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
