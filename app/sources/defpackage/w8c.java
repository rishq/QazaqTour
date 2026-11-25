package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.Profile;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w8c implements Callable {
    public final /* synthetic */ byte b;

    public /* synthetic */ w8c(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: all -> 0x00df, NameNotFoundException -> 0x00f0, TryCatch #5 {NameNotFoundException -> 0x00f0, all -> 0x00df, blocks: (B:37:0x00a0, B:42:0x00ba, B:44:0x00c4, B:46:0x00d4, B:49:0x00e1, B:51:0x00e9, B:40:0x00b6), top: B:78:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4 A[Catch: all -> 0x00df, NameNotFoundException -> 0x00f0, TryCatch #5 {NameNotFoundException -> 0x00f0, all -> 0x00df, blocks: (B:37:0x00a0, B:42:0x00ba, B:44:0x00c4, B:46:0x00d4, B:49:0x00e1, B:51:0x00e9, B:40:0x00b6), top: B:78:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 A[Catch: all -> 0x00df, NameNotFoundException -> 0x00f0, TRY_LEAVE, TryCatch #5 {NameNotFoundException -> 0x00f0, all -> 0x00df, blocks: (B:37:0x00a0, B:42:0x00ba, B:44:0x00c4, B:46:0x00d4, B:49:0x00e1, B:51:0x00e9, B:40:0x00b6), top: B:78:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        AccessToken accessTokenQ;
        Profile profile;
        Context contextA;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ao1 ao1Var;
        Bundle bundle2;
        ao1 ao1Var2;
        String string;
        switch (this.b) {
            case 0:
                Context context = y8c.h;
                if (context != null) {
                    return context.getCacheDir();
                }
                Intrinsics.l("applicationContext");
                throw null;
            case 1:
                y8c y8cVar = y8c.a;
                g7 g7VarI = g7.g.I();
                SharedPreferences sharedPreferences = ((z6) g7VarI.c).a;
                if (sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") && (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Date date = AccessToken.m;
                        accessTokenQ = hzg.q(jSONObject);
                    } catch (JSONException unused) {
                        accessTokenQ = null;
                    }
                    break;
                } else {
                    accessTokenQ = null;
                }
                if (accessTokenQ != null) {
                    g7VarI.u(accessTokenQ, false);
                }
                rt60 rt60VarL = rt60.k.l();
                String string2 = ((z6) rt60VarL.c).a.getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string2 != null) {
                    try {
                        profile = new Profile(new JSONObject(string2));
                    } catch (JSONException unused2) {
                        profile = null;
                    }
                    break;
                } else {
                    profile = null;
                }
                if (profile != null) {
                    rt60VarL.H(profile, false);
                }
                Date date2 = AccessToken.m;
                if (hzg.A()) {
                    Parcelable.Creator<Profile> creator = Profile.CREATOR;
                    if (rzi.M() == null) {
                        rzi.I();
                    }
                }
                Context contextA2 = y8c.a();
                String str = y8c.d;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                if (!s620.b()) {
                    if (!qp6.a.contains(s620.class)) {
                        try {
                            contextA = y8c.a();
                            applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                            if (applicationInfo == null) {
                                bundle = null;
                            } else {
                                bundle = applicationInfo.metaData;
                            }
                            if (bundle != null && applicationInfo.metaData.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                                ao1Var = new ao1(contextA, (String) null);
                                bundle2 = new Bundle();
                                if (!bb20.Y()) {
                                    bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    Log.w("s620", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                }
                                if (s620.b()) {
                                    ao1Var.d(bundle2, "fb_auto_applink");
                                }
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException unused3) {
                        } catch (Throwable th) {
                            qp6.a(s620.class, th);
                        }
                    }
                    Context applicationContext = y8c.a().getApplicationContext();
                    applicationContext.getClass();
                    ao1Var2 = new ao1(applicationContext, (String) null);
                    if (!qp6.a.contains(ao1Var2)) {
                        try {
                            an1 an1Var = fn1.a;
                            fn1.c(ajd.EXPLICIT);
                        } catch (Throwable th2) {
                            qp6.a(ao1Var2, th2);
                        }
                    }
                    break;
                } else {
                    ao1 ao1Var3 = new ao1(contextA2, str);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = ao1.b();
                    if (scheduledThreadPoolExecutorB != null) {
                        scheduledThreadPoolExecutorB.execute(new z21(contextA2, ao1Var3, (byte) 1));
                        if (!qp6.a.contains(s620.class)) {
                            contextA = y8c.a();
                            applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                            if (applicationInfo == null) {
                                bundle = null;
                            } else {
                                bundle = applicationInfo.metaData;
                            }
                            if (bundle != null) {
                                ao1Var = new ao1(contextA, (String) null);
                                bundle2 = new Bundle();
                                if (!bb20.Y()) {
                                    bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    Log.w("s620", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                }
                                if (s620.b()) {
                                    ao1Var.d(bundle2, "fb_auto_applink");
                                }
                            }
                        }
                        Context applicationContext2 = y8c.a().getApplicationContext();
                        applicationContext2.getClass();
                        ao1Var2 = new ao1(applicationContext2, (String) null);
                        if (!qp6.a.contains(ao1Var2)) {
                            an1 an1Var2 = fn1.a;
                            fn1.c(ajd.EXPLICIT);
                        }
                    } else {
                        k530.f("Required value was null.");
                    }
                    break;
                }
                return null;
            default:
                return Unit.a;
        }
    }
}
