package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ch.qos.logback.classic.Level;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.common.a;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbkw;
import com.google.android.gms.internal.ads.zzbqr;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wearable.internal.zzgp;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m650 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public m650(ec2 ec2Var, xp40 xp40Var, ec2 ec2Var2) {
        this.b = (byte) 11;
        this.c = xp40Var;
        this.d = ec2Var;
    }

    private final void a() {
        zzbqr zzbqrVar;
        is50 is50Var = (is50) this.c;
        fs50 fs50Var = (fs50) this.d;
        synchronized (is50.l) {
            try {
                if (!is50Var.i) {
                    is50Var.i = true;
                    if (is50.a()) {
                        try {
                            m170 m170Var = g470.A.c;
                            is50Var.e = m170.F(is50Var.b);
                        } catch (RemoteException | RuntimeException e) {
                            g470.A.g.h("CuiMonitor.gettingAppIdFromManifest", e);
                        }
                        is50Var.f = a.getInstance().getApkVersion(is50Var.b);
                        qa40 qa40Var = xa40.t8;
                        qb40 qb40Var = qb40.d;
                        int iIntValue = ((Integer) qb40Var.c.a(qa40Var)).intValue();
                        if (((Boolean) qb40Var.c.a(xa40.yb)).booleanValue()) {
                            long j = iIntValue;
                            qp40.d.scheduleWithFixedDelay(is50Var, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j2 = iIntValue;
                            qp40.d.scheduleAtFixedRate(is50Var, j2, j2, TimeUnit.MILLISECONDS);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (is50.a() && fs50Var != null) {
            synchronized (is50.k) {
                try {
                    int iZ = ((ps50) is50Var.d.c).z();
                    qa40 qa40Var2 = xa40.u8;
                    qb40 qb40Var2 = qb40.d;
                    if (iZ >= ((Integer) qb40Var2.c.a(qa40Var2)).intValue()) {
                        return;
                    }
                    js50 js50VarZ = ls50.z();
                    int i = fs50Var.m;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzd = i - 2;
                    boolean z = fs50Var.b;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzk = z;
                    long j3 = fs50Var.a;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzl = j3;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzp = 1;
                    String str = is50Var.c.b;
                    js50VarZ.d();
                    ls50.N((ls50) js50VarZ.c, str);
                    String str2 = is50Var.e;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzx = str2;
                    String str3 = Build.VERSION.RELEASE;
                    js50VarZ.d();
                    ls50.K((ls50) js50VarZ.c);
                    int i2 = Build.VERSION.SDK_INT;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzA = i2;
                    int i3 = fs50Var.o;
                    js50VarZ.d();
                    ls50.V((ls50) js50VarZ.c, i3);
                    int i4 = fs50Var.c;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzG = i4;
                    long j4 = is50Var.f;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzH = j4;
                    byte b = fs50Var.n;
                    js50VarZ.d();
                    ls50.T((ls50) js50VarZ.c, b);
                    String str4 = fs50Var.d;
                    js50VarZ.d();
                    ls50.C((ls50) js50VarZ.c, str4);
                    String str5 = fs50Var.e;
                    js50VarZ.d();
                    ls50.F((ls50) js50VarZ.c, str5);
                    String str6 = fs50Var.f;
                    js50VarZ.d();
                    ls50.H((ls50) js50VarZ.c, str6);
                    m950 m950VarA = is50Var.g.a(fs50Var.f);
                    String string = (m950VarA == null || (zzbqrVar = m950VarA.b) == null) ? "" : zzbqrVar.toString();
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzX = string;
                    String str7 = fs50Var.g;
                    js50VarZ.d();
                    ls50.L((ls50) js50VarZ.c, str7);
                    ks50 ks50Var = fs50Var.h;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzai = ks50Var.zza();
                    String str8 = fs50Var.k;
                    js50VarZ.d();
                    ls50.D((ls50) js50VarZ.c, str8);
                    String str9 = fs50Var.i;
                    js50VarZ.d();
                    ls50.S((ls50) js50VarZ.c, str9);
                    String str10 = fs50Var.j;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzaa = str10;
                    long j5 = fs50Var.l;
                    js50VarZ.d();
                    ((ls50) js50VarZ.c).zzm = j5;
                    if (((Boolean) qb40Var2.c.a(xa40.y8)).booleanValue()) {
                        Collection collection = is50Var.h;
                        js50VarZ.d();
                        ls50.A((ls50) js50VarZ.c, (AbstractCollection) collection);
                    }
                    ms50 ms50Var = is50Var.d;
                    ns50 ns50VarZ = os50.z();
                    ns50VarZ.d();
                    os50.A((os50) ns50VarZ.c, (ls50) js50VarZ.c());
                    ms50Var.d();
                    ps50.B((ps50) ms50Var.c, (os50) ns50VarZ.c());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0320  */
    /* JADX WARN: Code duplicated, block: B:117:0x0336  */
    /* JADX WARN: Code duplicated, block: B:118:0x0337 A[Catch: NotFoundException -> 0x033c, TRY_LEAVE, TryCatch #6 {NotFoundException -> 0x033c, blocks: (B:115:0x0322, B:118:0x0337), top: B:340:0x0322 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x034b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0351  */
    /* JADX WARN: Code duplicated, block: B:126:0x035d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0367  */
    /* JADX WARN: Code duplicated, block: B:132:0x037a  */
    /* JADX WARN: Code duplicated, block: B:134:0x037e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0385  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x0425  */
    /* JADX WARN: Code duplicated, block: B:149:0x0433  */
    /* JADX WARN: Code duplicated, block: B:150:0x045f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0499  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:159:0x04c5 A[PHI: r36
  0x04c5: PHI (r36v2 qy60) = (r36v0 qy60), (r36v3 qy60) binds: [B:157:0x04ab, B:155:0x0496] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x04d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:175:0x0505 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x053c  */
    /* JADX WARN: Code duplicated, block: B:188:0x053f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0547  */
    /* JADX WARN: Code duplicated, block: B:192:0x0570  */
    /* JADX WARN: Code duplicated, block: B:195:0x0582  */
    /* JADX WARN: Code duplicated, block: B:198:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:199:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:201:0x05b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:207:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:220:0x0618 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x0653  */
    /* JADX WARN: Code duplicated, block: B:231:0x0655  */
    /* JADX WARN: Code duplicated, block: B:233:0x065b  */
    /* JADX WARN: Code duplicated, block: B:235:0x067a  */
    /* JADX WARN: Code duplicated, block: B:239:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:242:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:247:0x06df  */
    /* JADX WARN: Code duplicated, block: B:249:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:251:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:254:0x0704  */
    /* JADX WARN: Code duplicated, block: B:257:0x0718  */
    /* JADX WARN: Code duplicated, block: B:261:0x0724  */
    /* JADX WARN: Code duplicated, block: B:264:0x0734  */
    /* JADX WARN: Code duplicated, block: B:266:0x074a  */
    /* JADX WARN: Code duplicated, block: B:267:0x074e  */
    /* JADX WARN: Code duplicated, block: B:269:0x075e  */
    /* JADX WARN: Code duplicated, block: B:272:0x076e  */
    /* JADX WARN: Code duplicated, block: B:273:0x0774  */
    /* JADX WARN: Code duplicated, block: B:275:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:277:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:278:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:281:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:283:0x0816  */
    /* JADX WARN: Code duplicated, block: B:287:0x0859  */
    /* JADX WARN: Code duplicated, block: B:296:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:298:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:300:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:301:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:303:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:310:0x08da  */
    /* JADX WARN: Code duplicated, block: B:314:0x091f  */
    /* JADX WARN: Code duplicated, block: B:316:0x092d  */
    /* JADX WARN: Code duplicated, block: B:340:0x0322 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0603 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[LOOP:0: B:213:0x05f3->B:348:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0189 A[Catch: NameNotFoundException -> 0x01a8, TryCatch #1 {NameNotFoundException -> 0x01a8, blocks: (B:35:0x017e, B:37:0x0189, B:39:0x0195), top: B:330:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0195 A[Catch: NameNotFoundException -> 0x01a8, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x01a8, blocks: (B:35:0x017e, B:37:0x0189, B:39:0x0195), top: B:330:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x019a  */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x03c6, please report this as an issue */
    private final void b() {
        uj60 uj60Var;
        dn60 dn60Var;
        Context context;
        String string;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str;
        Integer numValueOf;
        String[] stringArray;
        List listAsList;
        vd60 vd60Var;
        String strB2;
        Context context2;
        long j;
        uq60 uq60Var;
        uj60 uj60Var2;
        rc2 rc2Var;
        kk60 kk60Var;
        zp60 zp60VarE2;
        gq60 gq60VarB2;
        gq60 gq60VarB3;
        gq60 gq60Var;
        qy60 qy60Var;
        zp60 zp60Var;
        ln60 ln60Var;
        gq60 gq60VarB4;
        gq60 gq60VarB5;
        Bundle bundle;
        Boolean boolA;
        boolean z;
        uq60 uq60Var2;
        Bundle bundle2;
        i540 i540VarB;
        Iterator it;
        Boolean boolD2;
        boolean zBooleanValue;
        vp40 vp40Var;
        qy60 qy60Var2;
        String strC2;
        String string2;
        String str2;
        rc2 rc2Var2;
        ln60 ln60Var2;
        Boolean boolValueOf;
        boolean zF;
        SharedPreferences sharedPreferences;
        boolean zContains;
        Boolean boolD3;
        e960 e960VarO;
        e960 e960VarO2;
        Bundle bundle3;
        Iterator it2;
        String string3;
        String string4;
        ln60 ln60Var3 = (ln60) this.d;
        wu30 wu30Var = ln60Var3.h;
        uj60 uj60Var3 = ln60Var3.i;
        zzq zzqVar = (zzq) this.c;
        dn60 dn60Var2 = ln60Var3.k;
        AtomicInteger atomicInteger = ln60Var3.H;
        qc60 qc60Var = ln60Var3.j;
        ln60.e(dn60Var2);
        dn60Var2.S1();
        m640 m640Var = new m640(ln60Var3);
        ((ln60) m640Var.c).F++;
        m640Var.W1();
        ln60Var3.w = m640Var;
        long j2 = zzqVar.c;
        e960 e960Var = new e960(ln60Var3);
        e960Var.q = 0L;
        e960Var.r = null;
        e960Var.j = j2;
        e960Var.Z1();
        ln60Var3.x = e960Var;
        q860 q860Var = new q860(ln60Var3);
        q860Var.Z1();
        ln60Var3.u = q860Var;
        ou60 ou60Var = new ou60(ln60Var3);
        ou60Var.Z1();
        ln60Var3.v = ou60Var;
        qy60 qy60Var3 = ln60Var3.m;
        if (qy60Var3.d) {
            k530.f("Can't initialize twice");
            return;
        }
        qy60Var3.S1();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                qy60Var3.j().k.b("Utils falling back to Random for random id");
            }
        }
        qy60Var3.f.set(jNextLong);
        ((ln60) qy60Var3.c).H.incrementAndGet();
        qy60Var3.d = true;
        if (uj60Var3.d) {
            k530.f("Can't initialize twice");
            return;
        }
        SharedPreferences sharedPreferences2 = ((ln60) uj60Var3.c).b.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        uj60Var3.e = sharedPreferences2;
        boolean z2 = sharedPreferences2.getBoolean("has_been_opened", false);
        uj60Var3.u = z2;
        if (!z2) {
            SharedPreferences.Editor editorEdit = uj60Var3.e.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        long jMax = Math.max(0L, ((Long) se40.d.a(null)).longValue());
        n35 n35Var = new n35();
        n35Var.f = uj60Var3;
        cn1.u("health_monitor");
        cn1.p(jMax > 0);
        n35Var.d = "health_monitor:start";
        n35Var.e = "health_monitor:count";
        n35Var.b = "health_monitor:value";
        n35Var.c = jMax;
        uj60Var3.h = n35Var;
        ((ln60) uj60Var3.c).H.incrementAndGet();
        uj60Var3.d = true;
        e960 e960Var2 = ln60Var3.x;
        boolean z3 = e960Var2.d;
        ln60 ln60Var4 = (ln60) e960Var2.c;
        if (z3) {
            k530.f("Can't initialize twice");
            return;
        }
        Context context3 = ln60Var4.b;
        String str3 = ln60Var4.t;
        String str4 = ln60Var4.c;
        String packageName = context3.getPackageName();
        Context context4 = ln60Var4.b;
        PackageManager packageManager = context4.getPackageManager();
        String str5 = "";
        String installerPackageName = "unknown";
        String str6 = "Unknown";
        int i = Level.ALL_INT;
        if (packageManager == null) {
            dn60Var = dn60Var2;
            context = context4;
            uj60Var = uj60Var3;
            e960Var2.j().h.a(qc60.a2(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
        } else {
            uj60Var = uj60Var3;
            dn60Var = dn60Var2;
            context = context4;
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                e960Var2.j().h.a(qc60.a2(packageName), "Error retrieving app installer package name. appId");
            }
            String str7 = installerPackageName;
            try {
                if (str7 == null) {
                    str7 = "manual_install";
                } else {
                    if (a.GOOGLE_PLAY_STORE_PACKAGE.equals(str7)) {
                        installerPackageName = "";
                    }
                    packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                    if (packageInfo != null) {
                        applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        if (TextUtils.isEmpty(applicationLabel)) {
                            string = "Unknown";
                        } else {
                            string = applicationLabel.toString();
                        }
                        try {
                            str = packageInfo.versionName;
                            try {
                                i = packageInfo.versionCode;
                                str6 = str;
                            } catch (PackageManager.NameNotFoundException unused2) {
                                str6 = str;
                                e960Var2.j().h.c("Error retrieving package info. appId, appName", qc60.a2(packageName), string);
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                        }
                    }
                }
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    if (TextUtils.isEmpty(applicationLabel)) {
                        string = applicationLabel.toString();
                    } else {
                        string = "Unknown";
                    }
                    str = packageInfo.versionName;
                    i = packageInfo.versionCode;
                    str6 = str;
                }
            } catch (PackageManager.NameNotFoundException unused4) {
                string = "Unknown";
            }
            installerPackageName = str7;
        }
        String str8 = installerPackageName;
        String str9 = str6;
        int i2 = i;
        e960Var2.e = packageName;
        e960Var2.h = str8;
        e960Var2.f = str9;
        e960Var2.g = i2;
        e960Var2.i = 0L;
        boolean z4 = !TextUtils.isEmpty(str4) && "am".equals(ln60Var4.d);
        int i3 = ln60Var4.i();
        switch (i3) {
            case 0:
                e960Var2.j().p.b("App measurement collection enabled");
                break;
            case 1:
                e960Var2.j().n.b("App measurement deactivated via the manifest");
                break;
            case 2:
                e960Var2.j().p.b("App measurement deactivated via the init parameters");
                break;
            case 3:
                e960Var2.j().n.b("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                e960Var2.j().n.b("App measurement disabled via the manifest");
                break;
            case 5:
                e960Var2.j().p.b("App measurement disabled via the init parameters");
                break;
            case 6:
                e960Var2.j().m.b("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                e960Var2.j().n.b("App measurement disabled via the global data collection setting");
                break;
            case 8:
                e960Var2.j().n.b("App measurement disabled due to denied storage consent");
                break;
            default:
                e960Var2.j().n.b("App measurement disabled");
                e960Var2.j().i.b("Invalid scion state in identity");
                break;
        }
        boolean z5 = i3 == 0;
        e960Var2.n = "";
        e960Var2.o = "";
        if (z4) {
            e960Var2.o = str4;
        }
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("google_app_id", "string", !TextUtils.isEmpty(str3) ? str3 : ne20.u(context));
            if (identifier == 0) {
                string3 = null;
            } else {
                try {
                    string3 = resources.getString(identifier);
                } catch (Resources.NotFoundException unused5) {
                    string3 = null;
                }
            }
            if (!TextUtils.isEmpty(string3)) {
                str5 = string3;
            }
            e960Var2.n = str5;
            if (!TextUtils.isEmpty(string3)) {
                Resources resources2 = context.getResources();
                int identifier2 = resources2.getIdentifier("admob_app_id", "string", !TextUtils.isEmpty(str3) ? str3 : ne20.u(context));
                if (identifier2 == 0) {
                    string4 = null;
                } else {
                    try {
                        string4 = resources2.getString(identifier2);
                    } catch (Resources.NotFoundException unused6) {
                        string4 = null;
                    }
                }
                e960Var2.o = string4;
            }
            if (z5) {
                e960Var2.j().p.c("App measurement enabled for app package, google app id", e960Var2.e, TextUtils.isEmpty(e960Var2.n) ? e960Var2.o : e960Var2.n);
            }
        } catch (IllegalStateException e) {
            e960Var2.j().h.c("Fetching Google App Id failed with exception. appId", qc60.a2(packageName), e);
        }
        e960Var2.k = null;
        wu30 wu30Var2 = ln60Var4.h;
        wu30Var2.getClass();
        cn1.u("analytics.safelisted_events");
        Bundle bundleY1 = wu30Var2.Y1();
        if (bundleY1 != null) {
            if (bundleY1.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleY1.getInt("analytics.safelisted_events"));
            }
            if (numValueOf == null) {
                listAsList = null;
            } else {
                try {
                    stringArray = ((ln60) wu30Var2.c).b.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = null;
                    } else {
                        listAsList = Arrays.asList(stringArray);
                    }
                } catch (Resources.NotFoundException e2) {
                    wu30Var2.j().h.a(e2, "Failed to load string array from metadata: resource not found");
                }
            }
            if (listAsList == null) {
                e960Var2.k = listAsList;
            } else if (listAsList.isEmpty()) {
                e960Var2.j().m.b("Safelisted event list is empty. Ignoring");
            } else {
                it2 = listAsList.iterator();
                do {
                    if (it2.hasNext()) {
                        e960Var2.k = listAsList;
                    }
                } while (e960Var2.Q1().T2("safelisted event", (String) it2.next()));
            }
            if (packageManager != null) {
                e960Var2.m = psg.R(context) ? 1 : 0;
            } else {
                e960Var2.m = 0;
            }
            ln60Var4.H.incrementAndGet();
            e960Var2.d = true;
            ln60.e(qc60Var);
            vd60Var = qc60Var.n;
            vd60Var.a(106000L, "App measurement initialized, version");
            ln60.e(qc60Var);
            vd60Var.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
            strB2 = e960Var.b2();
            if (TextUtils.isEmpty(ln60Var3.c)) {
                if (qy60Var3.X2(strB2, wu30Var.e)) {
                    ln60.e(qc60Var);
                    vd60Var.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    ln60.e(qc60Var);
                    vd60Var.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strB2);
                }
            }
            ln60.e(qc60Var);
            qc60Var.o.b("Debug-level message logging enabled");
            if (ln60Var3.F != atomicInteger.get()) {
                ln60.e(qc60Var);
                qc60Var.h.c("Not all components initialized", Integer.valueOf(ln60Var3.F), Integer.valueOf(atomicInteger.get()));
            }
            ln60Var3.y = true;
            zzdw zzdwVar = (zzdw) zzqVar.h;
            context2 = ln60Var3.b;
            j = ln60Var3.I;
            uq60Var = ln60Var3.q;
            ln60.e(dn60Var);
            dn60Var.S1();
            pz60.a();
            if (wu30Var.e2(null, se40.H0)) {
                ln60.c(qy60Var3);
                qy60Var3.S1();
                if (qy60Var3.e3() == 1) {
                    ln60 ln60Var5 = (ln60) qy60Var3.c;
                    qy60Var3.S1();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    szr.J(ln60Var5.b, new fl1(ln60Var5, false, (byte) 14), intentFilter);
                    qy60Var3.j().o.b("Registered app receiver");
                }
            }
            ln60.c(uj60Var);
            uj60Var2 = uj60Var;
            rc2 rc2Var3 = uj60Var2.y;
            rc2Var = uj60Var2.j;
            kk60Var = uj60Var2.i;
            zp60VarE2 = uj60Var2.e2();
            int i4 = zp60VarE2.b;
            gq60VarB2 = wu30Var.b2("google_analytics_default_allow_ad_storage", false);
            gq60VarB3 = wu30Var.b2("google_analytics_default_allow_analytics_storage", false);
            gq60Var = gq60.UNINITIALIZED;
            if (gq60VarB2 == gq60Var || gq60VarB3 != gq60Var) {
                qy60Var = qy60Var3;
                if (zp60.h(-10, uj60Var2.c2().getInt("consent_source", 100))) {
                    EnumMap enumMap = new EnumMap(xp60.class);
                    enumMap.put(xp60.AD_STORAGE, gq60VarB2);
                    enumMap.put(xp60.ANALYTICS_STORAGE, gq60VarB3);
                    zp60Var = new zp60(enumMap, -10);
                }
                if (zp60Var != null) {
                    ln60.d(uq60Var);
                    uq60Var.n2(zp60Var, j, true);
                } else {
                    zp60Var = zp60VarE2;
                }
                ln60.d(uq60Var);
                ln60Var = (ln60) uq60Var.c;
                uq60Var.m2(zp60Var);
                uj60Var2.S1();
                int i5 = i540.c(uj60Var2.c2().getString("dma_consent_settings", null)).a;
                gq60VarB4 = wu30Var.b2("google_analytics_default_allow_ad_personalization_signals", true);
                if (gq60VarB4 != gq60Var) {
                    ln60.e(qc60Var);
                    qc60Var.p.a(gq60VarB4, "Default ad personalization consent from Manifest");
                }
                gq60VarB5 = wu30Var.b2("google_analytics_default_allow_ad_user_data", true);
                if (gq60VarB5 == gq60Var && zp60.h(-10, i5)) {
                    ln60.d(uq60Var);
                    EnumMap enumMap2 = new EnumMap(xp60.class);
                    enumMap2.put(xp60.AD_USER_DATA, gq60VarB5);
                    uq60Var.l2(new i540(enumMap2, -10, (Boolean) null, (String) null), true);
                } else {
                    if (!TextUtils.isEmpty(ln60Var3.o().c2()) || (i5 != 0 && i5 != 30)) {
                        if (TextUtils.isEmpty(ln60Var3.o().c2()) && zzdwVar != null && (bundle2 = zzdwVar.h) != null && zp60.h(30, i5)) {
                            i540VarB = i540.b(30, bundle2);
                            it = i540VarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                    ln60.d(uq60Var);
                                    uq60Var.l2(i540VarB, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(ln60Var3.o().c2()) && zzdwVar != null && (bundle = zzdwVar.h) != null && uj60Var2.p.p() == null && (boolA = i540.a(bundle)) != null) {
                            ln60.d(uq60Var);
                            String str10 = zzdwVar.f;
                            String string5 = boolA.toString();
                            ln60Var.o.getClass();
                            z = false;
                            uq60Var.j2(str10, "allow_personalized_ads", string5, false, System.currentTimeMillis());
                            uq60Var2 = uq60Var;
                        }
                        boolD2 = wu30Var.d2("google_analytics_tcf_data_enabled");
                        if (boolD2 == null) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = boolD2.booleanValue();
                        }
                        if (zBooleanValue) {
                            ln60.e(qc60Var);
                            qc60Var.o.b("TCF client enabled.");
                            ln60.d(uq60Var2);
                            uq60Var2.S1();
                            uq60Var2.j().o.b("Register tcfPrefChangeListener.");
                            if (uq60Var2.v == null) {
                                uq60Var2.w = new is60(uq60Var2, ln60Var, (byte) 1);
                                or60 or60Var = new or60();
                                or60Var.a = uq60Var2;
                                uq60Var2.v = or60Var;
                            }
                            uq60Var2.K1().b2().registerOnSharedPreferenceChangeListener(uq60Var2.v);
                            ln60.d(uq60Var2);
                            uq60Var2.u2();
                        }
                        if (kk60Var.a() == 0) {
                            ln60.e(qc60Var);
                            qc60Var.p.a(Long.valueOf(j), "Persisting first open");
                            kk60Var.b(j);
                        }
                        ln60.d(uq60Var2);
                        vp40Var = uq60Var2.s;
                        if (vp40Var.f() && vp40Var.h()) {
                            uj60 uj60Var4 = ((ln60) vp40Var.c).i;
                            ln60.c(uj60Var4);
                            uj60Var4.z.t(null);
                        }
                        if (ln60Var3.h()) {
                            qy60Var2 = qy60Var;
                            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                                e960VarO2 = ln60Var3.o();
                                e960VarO2.Y1();
                                if (TextUtils.isEmpty(e960VarO2.o)) {
                                    rc2Var2 = rc2Var;
                                    ln60Var2 = ln60Var3;
                                } else {
                                    ln60Var3.r();
                                    strC2 = ln60Var3.o().c2();
                                    uj60Var2.S1();
                                    string2 = uj60Var2.c2().getString("gmp_app_id", null);
                                    e960 e960VarO3 = ln60Var3.o();
                                    e960VarO3.Y1();
                                    str2 = e960VarO3.o;
                                    uj60Var2.S1();
                                    if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                                        ln60.e(qc60Var);
                                        qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                                        uj60Var2.S1();
                                        uj60Var2.S1();
                                        if (uj60Var2.c2().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit2 = uj60Var2.c2().edit();
                                        editorEdit2.clear();
                                        editorEdit2.apply();
                                        if (boolValueOf != null) {
                                            uj60Var2.S1();
                                            SharedPreferences.Editor editorEdit3 = uj60Var2.c2().edit();
                                            editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit3.apply();
                                        }
                                        ln60Var3.p().k0();
                                        ln60Var2 = ln60Var3;
                                        ln60Var2.v.h2();
                                        ln60Var2.v.g2();
                                        kk60Var.b(j);
                                        rc2Var2 = rc2Var;
                                        rc2Var2.t(null);
                                    } else {
                                        rc2Var2 = rc2Var;
                                        ln60Var2 = ln60Var3;
                                    }
                                    String strC3 = ln60Var2.o().c2();
                                    uj60Var2.S1();
                                    SharedPreferences.Editor editorEdit4 = uj60Var2.c2().edit();
                                    editorEdit4.putString("gmp_app_id", strC3);
                                    editorEdit4.apply();
                                    e960 e960VarO4 = ln60Var2.o();
                                    e960VarO4.Y1();
                                    String str11 = e960VarO4.o;
                                    uj60Var2.S1();
                                    SharedPreferences.Editor editorEdit5 = uj60Var2.c2().edit();
                                    editorEdit5.putString("admob_app_id", str11);
                                    editorEdit5.apply();
                                }
                            } else {
                                ln60Var3.r();
                                strC2 = ln60Var3.o().c2();
                                uj60Var2.S1();
                                string2 = uj60Var2.c2().getString("gmp_app_id", null);
                                e960 e960VarO5 = ln60Var3.o();
                                e960VarO5.Y1();
                                str2 = e960VarO5.o;
                                uj60Var2.S1();
                                if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                                    ln60.e(qc60Var);
                                    qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                                    uj60Var2.S1();
                                    uj60Var2.S1();
                                    if (uj60Var2.c2().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit6 = uj60Var2.c2().edit();
                                    editorEdit6.clear();
                                    editorEdit6.apply();
                                    if (boolValueOf != null) {
                                        uj60Var2.S1();
                                        SharedPreferences.Editor editorEdit7 = uj60Var2.c2().edit();
                                        editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit7.apply();
                                    }
                                    ln60Var3.p().k0();
                                    ln60Var2 = ln60Var3;
                                    ln60Var2.v.h2();
                                    ln60Var2.v.g2();
                                    kk60Var.b(j);
                                    rc2Var2 = rc2Var;
                                    rc2Var2.t(null);
                                } else {
                                    rc2Var2 = rc2Var;
                                    ln60Var2 = ln60Var3;
                                }
                                String strC4 = ln60Var2.o().c2();
                                uj60Var2.S1();
                                SharedPreferences.Editor editorEdit8 = uj60Var2.c2().edit();
                                editorEdit8.putString("gmp_app_id", strC4);
                                editorEdit8.apply();
                                e960 e960VarO6 = ln60Var2.o();
                                e960VarO6.Y1();
                                String str12 = e960VarO6.o;
                                uj60Var2.S1();
                                SharedPreferences.Editor editorEdit9 = uj60Var2.c2().edit();
                                editorEdit9.putString("admob_app_id", str12);
                                editorEdit9.apply();
                            }
                            if (!uj60Var2.e2().i(xp60.ANALYTICS_STORAGE)) {
                                rc2Var2.t(null);
                            }
                            ln60.d(uq60Var2);
                            uq60Var2.t(rc2Var2.p());
                            ln60.c(qy60Var2);
                            try {
                                ((ln60) qy60Var2.c).b.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            } catch (ClassNotFoundException unused7) {
                                if (!TextUtils.isEmpty(rc2Var3.p())) {
                                    ln60.e(qc60Var);
                                    qc60Var.k.b("Remote config removed with active feature rollouts");
                                    rc2Var3.t(null);
                                }
                            }
                            if (TextUtils.isEmpty(ln60Var2.o().c2())) {
                                e960VarO = ln60Var2.o();
                                e960VarO.Y1();
                                if (!TextUtils.isEmpty(e960VarO.o)) {
                                    zF = ln60Var2.f();
                                    sharedPreferences = uj60Var2.e;
                                    if (sharedPreferences == null) {
                                        zContains = z;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains && ((boolD3 = wu30Var.d2("firebase_analytics_collection_deactivated")) == null || !boolD3.booleanValue())) {
                                        uj60Var2.a2(!zF);
                                    }
                                    if (zF) {
                                        ln60.d(uq60Var2);
                                        uq60Var2.r2();
                                    }
                                    vv60 vv60Var = ln60Var2.l;
                                    ln60.d(vv60Var);
                                    vv60Var.g.j();
                                    ln60Var2.q().d2(new AtomicReference());
                                    ou60 ou60VarQ = ln60Var2.q();
                                    Bundle bundleD = uj60Var2.B.d();
                                    ou60VarQ.S1();
                                    ou60VarQ.Y1();
                                    ou60VarQ.c2(new cv60(ou60VarQ, ou60VarQ.n2(false), bundleD));
                                }
                            } else {
                                zF = ln60Var2.f();
                                sharedPreferences = uj60Var2.e;
                                if (sharedPreferences == null) {
                                    zContains = z;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    uj60Var2.a2(!zF);
                                }
                                if (zF) {
                                    ln60.d(uq60Var2);
                                    uq60Var2.r2();
                                }
                                vv60 vv60Var2 = ln60Var2.l;
                                ln60.d(vv60Var2);
                                vv60Var2.g.j();
                                ln60Var2.q().d2(new AtomicReference());
                                ou60 ou60VarQ2 = ln60Var2.q();
                                Bundle bundleD2 = uj60Var2.B.d();
                                ou60VarQ2.S1();
                                ou60VarQ2.Y1();
                                ou60VarQ2.c2(new cv60(ou60VarQ2, ou60VarQ2.n2(false), bundleD2));
                            }
                        } else if (ln60Var3.f()) {
                            ln60.c(qy60Var);
                            qy60Var2 = qy60Var;
                            if (!qy60Var2.Y2("android.permission.INTERNET")) {
                                ln60.e(qc60Var);
                                qc60Var.h.b("App is missing INTERNET permission");
                            }
                            if (!qy60Var2.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                                ln60.e(qc60Var);
                                qc60Var.h.b("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            if (!va30.a(context2).d() && !wu30Var.h2()) {
                                if (!qy60.D2(context2)) {
                                    ln60.e(qc60Var);
                                    qc60Var.h.b("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!qy60.N2(context2)) {
                                    ln60.e(qc60Var);
                                    qc60Var.h.b("AppMeasurementService not registered/enabled");
                                }
                            }
                            ln60.e(qc60Var);
                            qc60Var.h.b("Uploading is not possible. App measurement disabled");
                        } else {
                            qy60Var2 = qy60Var;
                        }
                        pz60.a();
                        if (wu30Var.e2(null, se40.H0)) {
                            ln60.c(qy60Var2);
                            qy60Var2.S1();
                            if (qy60Var2.e3() == 1) {
                                ln60.d(uq60Var2);
                                xn60 xn60Var = new xn60((byte) 0);
                                xn60Var.c = uq60Var2;
                                new Thread(xn60Var).start();
                            }
                        }
                        uj60Var2.r.c(true);
                    }
                    ln60.d(uq60Var);
                    uq60Var.l2(new i540((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
                uq60Var2 = uq60Var;
                z = false;
                boolD2 = wu30Var.d2("google_analytics_tcf_data_enabled");
                if (boolD2 == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolD2.booleanValue();
                }
                if (zBooleanValue) {
                    ln60.e(qc60Var);
                    qc60Var.o.b("TCF client enabled.");
                    ln60.d(uq60Var2);
                    uq60Var2.S1();
                    uq60Var2.j().o.b("Register tcfPrefChangeListener.");
                    if (uq60Var2.v == null) {
                        uq60Var2.w = new is60(uq60Var2, ln60Var, (byte) 1);
                        or60 or60Var2 = new or60();
                        or60Var2.a = uq60Var2;
                        uq60Var2.v = or60Var2;
                    }
                    uq60Var2.K1().b2().registerOnSharedPreferenceChangeListener(uq60Var2.v);
                    ln60.d(uq60Var2);
                    uq60Var2.u2();
                }
                if (kk60Var.a() == 0) {
                    ln60.e(qc60Var);
                    qc60Var.p.a(Long.valueOf(j), "Persisting first open");
                    kk60Var.b(j);
                }
                ln60.d(uq60Var2);
                vp40Var = uq60Var2.s;
                if (vp40Var.f()) {
                    uj60 uj60Var5 = ((ln60) vp40Var.c).i;
                    ln60.c(uj60Var5);
                    uj60Var5.z.t(null);
                }
                if (ln60Var3.h()) {
                    qy60Var2 = qy60Var;
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        e960VarO2 = ln60Var3.o();
                        e960VarO2.Y1();
                        if (TextUtils.isEmpty(e960VarO2.o)) {
                            ln60Var3.r();
                            strC2 = ln60Var3.o().c2();
                            uj60Var2.S1();
                            string2 = uj60Var2.c2().getString("gmp_app_id", null);
                            e960 e960VarO7 = ln60Var3.o();
                            e960VarO7.Y1();
                            str2 = e960VarO7.o;
                            uj60Var2.S1();
                            if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                                ln60.e(qc60Var);
                                qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                                uj60Var2.S1();
                                uj60Var2.S1();
                                if (uj60Var2.c2().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit10 = uj60Var2.c2().edit();
                                editorEdit10.clear();
                                editorEdit10.apply();
                                if (boolValueOf != null) {
                                    uj60Var2.S1();
                                    SharedPreferences.Editor editorEdit11 = uj60Var2.c2().edit();
                                    editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit11.apply();
                                }
                                ln60Var3.p().k0();
                                ln60Var2 = ln60Var3;
                                ln60Var2.v.h2();
                                ln60Var2.v.g2();
                                kk60Var.b(j);
                                rc2Var2 = rc2Var;
                                rc2Var2.t(null);
                            } else {
                                rc2Var2 = rc2Var;
                                ln60Var2 = ln60Var3;
                            }
                            String strC5 = ln60Var2.o().c2();
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit12 = uj60Var2.c2().edit();
                            editorEdit12.putString("gmp_app_id", strC5);
                            editorEdit12.apply();
                            e960 e960VarO8 = ln60Var2.o();
                            e960VarO8.Y1();
                            String str13 = e960VarO8.o;
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit13 = uj60Var2.c2().edit();
                            editorEdit13.putString("admob_app_id", str13);
                            editorEdit13.apply();
                        } else {
                            rc2Var2 = rc2Var;
                            ln60Var2 = ln60Var3;
                        }
                    } else {
                        ln60Var3.r();
                        strC2 = ln60Var3.o().c2();
                        uj60Var2.S1();
                        string2 = uj60Var2.c2().getString("gmp_app_id", null);
                        e960 e960VarO9 = ln60Var3.o();
                        e960VarO9.Y1();
                        str2 = e960VarO9.o;
                        uj60Var2.S1();
                        if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                            ln60.e(qc60Var);
                            qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                            uj60Var2.S1();
                            uj60Var2.S1();
                            if (uj60Var2.c2().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit14 = uj60Var2.c2().edit();
                            editorEdit14.clear();
                            editorEdit14.apply();
                            if (boolValueOf != null) {
                                uj60Var2.S1();
                                SharedPreferences.Editor editorEdit15 = uj60Var2.c2().edit();
                                editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit15.apply();
                            }
                            ln60Var3.p().k0();
                            ln60Var2 = ln60Var3;
                            ln60Var2.v.h2();
                            ln60Var2.v.g2();
                            kk60Var.b(j);
                            rc2Var2 = rc2Var;
                            rc2Var2.t(null);
                        } else {
                            rc2Var2 = rc2Var;
                            ln60Var2 = ln60Var3;
                        }
                        String strC6 = ln60Var2.o().c2();
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit16 = uj60Var2.c2().edit();
                        editorEdit16.putString("gmp_app_id", strC6);
                        editorEdit16.apply();
                        e960 e960VarO10 = ln60Var2.o();
                        e960VarO10.Y1();
                        String str14 = e960VarO10.o;
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit17 = uj60Var2.c2().edit();
                        editorEdit17.putString("admob_app_id", str14);
                        editorEdit17.apply();
                    }
                    if (!uj60Var2.e2().i(xp60.ANALYTICS_STORAGE)) {
                        rc2Var2.t(null);
                    }
                    ln60.d(uq60Var2);
                    uq60Var2.t(rc2Var2.p());
                    ln60.c(qy60Var2);
                    ((ln60) qy60Var2.c).b.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(ln60Var2.o().c2())) {
                        e960VarO = ln60Var2.o();
                        e960VarO.Y1();
                        if (!TextUtils.isEmpty(e960VarO.o)) {
                            zF = ln60Var2.f();
                            sharedPreferences = uj60Var2.e;
                            if (sharedPreferences == null) {
                                zContains = z;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                uj60Var2.a2(!zF);
                            }
                            if (zF) {
                                ln60.d(uq60Var2);
                                uq60Var2.r2();
                            }
                            vv60 vv60Var3 = ln60Var2.l;
                            ln60.d(vv60Var3);
                            vv60Var3.g.j();
                            ln60Var2.q().d2(new AtomicReference());
                            ou60 ou60VarQ3 = ln60Var2.q();
                            Bundle bundleD3 = uj60Var2.B.d();
                            ou60VarQ3.S1();
                            ou60VarQ3.Y1();
                            ou60VarQ3.c2(new cv60(ou60VarQ3, ou60VarQ3.n2(false), bundleD3));
                        }
                    } else {
                        zF = ln60Var2.f();
                        sharedPreferences = uj60Var2.e;
                        if (sharedPreferences == null) {
                            zContains = z;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            uj60Var2.a2(!zF);
                        }
                        if (zF) {
                            ln60.d(uq60Var2);
                            uq60Var2.r2();
                        }
                        vv60 vv60Var4 = ln60Var2.l;
                        ln60.d(vv60Var4);
                        vv60Var4.g.j();
                        ln60Var2.q().d2(new AtomicReference());
                        ou60 ou60VarQ4 = ln60Var2.q();
                        Bundle bundleD4 = uj60Var2.B.d();
                        ou60VarQ4.S1();
                        ou60VarQ4.Y1();
                        ou60VarQ4.c2(new cv60(ou60VarQ4, ou60VarQ4.n2(false), bundleD4));
                    }
                } else if (ln60Var3.f()) {
                    ln60.c(qy60Var);
                    qy60Var2 = qy60Var;
                    if (!qy60Var2.Y2("android.permission.INTERNET")) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("App is missing INTERNET permission");
                    }
                    if (!qy60Var2.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    if (!va30.a(context2).d()) {
                        if (!qy60.D2(context2)) {
                            ln60.e(qc60Var);
                            qc60Var.h.b("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!qy60.N2(context2)) {
                            ln60.e(qc60Var);
                            qc60Var.h.b("AppMeasurementService not registered/enabled");
                        }
                    }
                    ln60.e(qc60Var);
                    qc60Var.h.b("Uploading is not possible. App measurement disabled");
                } else {
                    qy60Var2 = qy60Var;
                }
                pz60.a();
                if (wu30Var.e2(null, se40.H0)) {
                    ln60.c(qy60Var2);
                    qy60Var2.S1();
                    if (qy60Var2.e3() == 1) {
                        ln60.d(uq60Var2);
                        xn60 xn60Var2 = new xn60((byte) 0);
                        xn60Var2.c = uq60Var2;
                        new Thread(xn60Var2).start();
                    }
                }
                uj60Var2.r.c(true);
            }
            qy60Var = qy60Var3;
            if (!TextUtils.isEmpty(ln60Var3.o().c2()) || (i4 != 0 && i4 != 30 && i4 != 10 && i4 != 30 && i4 != 30 && i4 != 40)) {
                if (TextUtils.isEmpty(ln60Var3.o().c2()) && zzdwVar != null && (bundle3 = zzdwVar.h) != null && zp60.h(30, uj60Var2.c2().getInt("consent_source", 100))) {
                    zp60Var = zp60.c(30, bundle3);
                    Iterator it3 = zp60Var.a.values().iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (((gq60) it3.next()) == gq60.UNINITIALIZED);
                }
                if (zp60Var != null) {
                    ln60.d(uq60Var);
                    uq60Var.n2(zp60Var, j, true);
                } else {
                    zp60Var = zp60VarE2;
                }
                ln60.d(uq60Var);
                ln60Var = (ln60) uq60Var.c;
                uq60Var.m2(zp60Var);
                uj60Var2.S1();
                int i6 = i540.c(uj60Var2.c2().getString("dma_consent_settings", null)).a;
                gq60VarB4 = wu30Var.b2("google_analytics_default_allow_ad_personalization_signals", true);
                if (gq60VarB4 != gq60Var) {
                    ln60.e(qc60Var);
                    qc60Var.p.a(gq60VarB4, "Default ad personalization consent from Manifest");
                }
                gq60VarB5 = wu30Var.b2("google_analytics_default_allow_ad_user_data", true);
                if (gq60VarB5 == gq60Var) {
                    if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                        if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                            i540VarB = i540.b(30, bundle2);
                            it = i540VarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                    ln60.d(uq60Var);
                                    uq60Var.l2(i540VarB, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                            uq60Var2 = uq60Var;
                            z = false;
                        } else {
                            uq60Var2 = uq60Var;
                            z = false;
                        }
                    } else {
                        if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                            i540VarB = i540.b(30, bundle2);
                            it = i540VarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                    ln60.d(uq60Var);
                                    uq60Var.l2(i540VarB, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                            uq60Var2 = uq60Var;
                            z = false;
                        } else {
                            uq60Var2 = uq60Var;
                            z = false;
                        }
                    }
                } else if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        i540VarB = i540.b(30, bundle2);
                        it = i540VarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                ln60.d(uq60Var);
                                uq60Var.l2(i540VarB, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        uq60Var2 = uq60Var;
                        z = false;
                    } else {
                        uq60Var2 = uq60Var;
                        z = false;
                    }
                } else {
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        i540VarB = i540.b(30, bundle2);
                        it = i540VarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                ln60.d(uq60Var);
                                uq60Var.l2(i540VarB, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        uq60Var2 = uq60Var;
                        z = false;
                    } else {
                        uq60Var2 = uq60Var;
                        z = false;
                    }
                }
                boolD2 = wu30Var.d2("google_analytics_tcf_data_enabled");
                if (boolD2 == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolD2.booleanValue();
                }
                if (zBooleanValue) {
                    ln60.e(qc60Var);
                    qc60Var.o.b("TCF client enabled.");
                    ln60.d(uq60Var2);
                    uq60Var2.S1();
                    uq60Var2.j().o.b("Register tcfPrefChangeListener.");
                    if (uq60Var2.v == null) {
                        uq60Var2.w = new is60(uq60Var2, ln60Var, (byte) 1);
                        or60 or60Var3 = new or60();
                        or60Var3.a = uq60Var2;
                        uq60Var2.v = or60Var3;
                    }
                    uq60Var2.K1().b2().registerOnSharedPreferenceChangeListener(uq60Var2.v);
                    ln60.d(uq60Var2);
                    uq60Var2.u2();
                }
                if (kk60Var.a() == 0) {
                    ln60.e(qc60Var);
                    qc60Var.p.a(Long.valueOf(j), "Persisting first open");
                    kk60Var.b(j);
                }
                ln60.d(uq60Var2);
                vp40Var = uq60Var2.s;
                if (vp40Var.f()) {
                    uj60 uj60Var6 = ((ln60) vp40Var.c).i;
                    ln60.c(uj60Var6);
                    uj60Var6.z.t(null);
                }
                if (ln60Var3.h()) {
                    qy60Var2 = qy60Var;
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        e960VarO2 = ln60Var3.o();
                        e960VarO2.Y1();
                        if (TextUtils.isEmpty(e960VarO2.o)) {
                            ln60Var3.r();
                            strC2 = ln60Var3.o().c2();
                            uj60Var2.S1();
                            string2 = uj60Var2.c2().getString("gmp_app_id", null);
                            e960 e960VarO11 = ln60Var3.o();
                            e960VarO11.Y1();
                            str2 = e960VarO11.o;
                            uj60Var2.S1();
                            if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                                ln60.e(qc60Var);
                                qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                                uj60Var2.S1();
                                uj60Var2.S1();
                                if (uj60Var2.c2().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit18 = uj60Var2.c2().edit();
                                editorEdit18.clear();
                                editorEdit18.apply();
                                if (boolValueOf != null) {
                                    uj60Var2.S1();
                                    SharedPreferences.Editor editorEdit19 = uj60Var2.c2().edit();
                                    editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit19.apply();
                                }
                                ln60Var3.p().k0();
                                ln60Var2 = ln60Var3;
                                ln60Var2.v.h2();
                                ln60Var2.v.g2();
                                kk60Var.b(j);
                                rc2Var2 = rc2Var;
                                rc2Var2.t(null);
                            } else {
                                rc2Var2 = rc2Var;
                                ln60Var2 = ln60Var3;
                            }
                            String strC7 = ln60Var2.o().c2();
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit110 = uj60Var2.c2().edit();
                            editorEdit110.putString("gmp_app_id", strC7);
                            editorEdit110.apply();
                            e960 e960VarO12 = ln60Var2.o();
                            e960VarO12.Y1();
                            String str15 = e960VarO12.o;
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit111 = uj60Var2.c2().edit();
                            editorEdit111.putString("admob_app_id", str15);
                            editorEdit111.apply();
                        } else {
                            rc2Var2 = rc2Var;
                            ln60Var2 = ln60Var3;
                        }
                    } else {
                        ln60Var3.r();
                        strC2 = ln60Var3.o().c2();
                        uj60Var2.S1();
                        string2 = uj60Var2.c2().getString("gmp_app_id", null);
                        e960 e960VarO13 = ln60Var3.o();
                        e960VarO13.Y1();
                        str2 = e960VarO13.o;
                        uj60Var2.S1();
                        if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                            ln60.e(qc60Var);
                            qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                            uj60Var2.S1();
                            uj60Var2.S1();
                            if (uj60Var2.c2().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit112 = uj60Var2.c2().edit();
                            editorEdit112.clear();
                            editorEdit112.apply();
                            if (boolValueOf != null) {
                                uj60Var2.S1();
                                SharedPreferences.Editor editorEdit113 = uj60Var2.c2().edit();
                                editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit113.apply();
                            }
                            ln60Var3.p().k0();
                            ln60Var2 = ln60Var3;
                            ln60Var2.v.h2();
                            ln60Var2.v.g2();
                            kk60Var.b(j);
                            rc2Var2 = rc2Var;
                            rc2Var2.t(null);
                        } else {
                            rc2Var2 = rc2Var;
                            ln60Var2 = ln60Var3;
                        }
                        String strC8 = ln60Var2.o().c2();
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit114 = uj60Var2.c2().edit();
                        editorEdit114.putString("gmp_app_id", strC8);
                        editorEdit114.apply();
                        e960 e960VarO14 = ln60Var2.o();
                        e960VarO14.Y1();
                        String str16 = e960VarO14.o;
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit115 = uj60Var2.c2().edit();
                        editorEdit115.putString("admob_app_id", str16);
                        editorEdit115.apply();
                    }
                    if (!uj60Var2.e2().i(xp60.ANALYTICS_STORAGE)) {
                        rc2Var2.t(null);
                    }
                    ln60.d(uq60Var2);
                    uq60Var2.t(rc2Var2.p());
                    ln60.c(qy60Var2);
                    ((ln60) qy60Var2.c).b.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(ln60Var2.o().c2())) {
                        e960VarO = ln60Var2.o();
                        e960VarO.Y1();
                        if (!TextUtils.isEmpty(e960VarO.o)) {
                            zF = ln60Var2.f();
                            sharedPreferences = uj60Var2.e;
                            if (sharedPreferences == null) {
                                zContains = z;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                uj60Var2.a2(!zF);
                            }
                            if (zF) {
                                ln60.d(uq60Var2);
                                uq60Var2.r2();
                            }
                            vv60 vv60Var5 = ln60Var2.l;
                            ln60.d(vv60Var5);
                            vv60Var5.g.j();
                            ln60Var2.q().d2(new AtomicReference());
                            ou60 ou60VarQ5 = ln60Var2.q();
                            Bundle bundleD5 = uj60Var2.B.d();
                            ou60VarQ5.S1();
                            ou60VarQ5.Y1();
                            ou60VarQ5.c2(new cv60(ou60VarQ5, ou60VarQ5.n2(false), bundleD5));
                        }
                    } else {
                        zF = ln60Var2.f();
                        sharedPreferences = uj60Var2.e;
                        if (sharedPreferences == null) {
                            zContains = z;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            uj60Var2.a2(!zF);
                        }
                        if (zF) {
                            ln60.d(uq60Var2);
                            uq60Var2.r2();
                        }
                        vv60 vv60Var6 = ln60Var2.l;
                        ln60.d(vv60Var6);
                        vv60Var6.g.j();
                        ln60Var2.q().d2(new AtomicReference());
                        ou60 ou60VarQ6 = ln60Var2.q();
                        Bundle bundleD6 = uj60Var2.B.d();
                        ou60VarQ6.S1();
                        ou60VarQ6.Y1();
                        ou60VarQ6.c2(new cv60(ou60VarQ6, ou60VarQ6.n2(false), bundleD6));
                    }
                } else if (ln60Var3.f()) {
                    ln60.c(qy60Var);
                    qy60Var2 = qy60Var;
                    if (!qy60Var2.Y2("android.permission.INTERNET")) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("App is missing INTERNET permission");
                    }
                    if (!qy60Var2.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    if (!va30.a(context2).d()) {
                        if (!qy60.D2(context2)) {
                            ln60.e(qc60Var);
                            qc60Var.h.b("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!qy60.N2(context2)) {
                            ln60.e(qc60Var);
                            qc60Var.h.b("AppMeasurementService not registered/enabled");
                        }
                    }
                    ln60.e(qc60Var);
                    qc60Var.h.b("Uploading is not possible. App measurement disabled");
                } else {
                    qy60Var2 = qy60Var;
                }
                pz60.a();
                if (wu30Var.e2(null, se40.H0)) {
                    ln60.c(qy60Var2);
                    qy60Var2.S1();
                    if (qy60Var2.e3() == 1) {
                        ln60.d(uq60Var2);
                        xn60 xn60Var3 = new xn60((byte) 0);
                        xn60Var3.c = uq60Var2;
                        new Thread(xn60Var3).start();
                    }
                }
                uj60Var2.r.c(true);
            }
            ln60.d(uq60Var);
            uq60Var.n2(new zp60(-10), j, false);
            zp60Var = null;
            if (zp60Var != null) {
                ln60.d(uq60Var);
                uq60Var.n2(zp60Var, j, true);
            } else {
                zp60Var = zp60VarE2;
            }
            ln60.d(uq60Var);
            ln60Var = (ln60) uq60Var.c;
            uq60Var.m2(zp60Var);
            uj60Var2.S1();
            int i7 = i540.c(uj60Var2.c2().getString("dma_consent_settings", null)).a;
            gq60VarB4 = wu30Var.b2("google_analytics_default_allow_ad_personalization_signals", true);
            if (gq60VarB4 != gq60Var) {
                ln60.e(qc60Var);
                qc60Var.p.a(gq60VarB4, "Default ad personalization consent from Manifest");
            }
            gq60VarB5 = wu30Var.b2("google_analytics_default_allow_ad_user_data", true);
            if (gq60VarB5 == gq60Var) {
                if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        i540VarB = i540.b(30, bundle2);
                        it = i540VarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                ln60.d(uq60Var);
                                uq60Var.l2(i540VarB, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        uq60Var2 = uq60Var;
                        z = false;
                    } else {
                        uq60Var2 = uq60Var;
                        z = false;
                    }
                } else {
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        i540VarB = i540.b(30, bundle2);
                        it = i540VarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                                ln60.d(uq60Var);
                                uq60Var.l2(i540VarB, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                        uq60Var2 = uq60Var;
                        z = false;
                    } else {
                        uq60Var2 = uq60Var;
                        z = false;
                    }
                }
            } else if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    i540VarB = i540.b(30, bundle2);
                    it = i540VarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                            ln60.d(uq60Var);
                            uq60Var.l2(i540VarB, true);
                        }
                    }
                }
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    uq60Var2 = uq60Var;
                    z = false;
                } else {
                    uq60Var2 = uq60Var;
                    z = false;
                }
            } else {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    i540VarB = i540.b(30, bundle2);
                    it = i540VarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                            ln60.d(uq60Var);
                            uq60Var.l2(i540VarB, true);
                        }
                    }
                }
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    uq60Var2 = uq60Var;
                    z = false;
                } else {
                    uq60Var2 = uq60Var;
                    z = false;
                }
            }
            boolD2 = wu30Var.d2("google_analytics_tcf_data_enabled");
            if (boolD2 == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = boolD2.booleanValue();
            }
            if (zBooleanValue) {
                ln60.e(qc60Var);
                qc60Var.o.b("TCF client enabled.");
                ln60.d(uq60Var2);
                uq60Var2.S1();
                uq60Var2.j().o.b("Register tcfPrefChangeListener.");
                if (uq60Var2.v == null) {
                    uq60Var2.w = new is60(uq60Var2, ln60Var, (byte) 1);
                    or60 or60Var4 = new or60();
                    or60Var4.a = uq60Var2;
                    uq60Var2.v = or60Var4;
                }
                uq60Var2.K1().b2().registerOnSharedPreferenceChangeListener(uq60Var2.v);
                ln60.d(uq60Var2);
                uq60Var2.u2();
            }
            if (kk60Var.a() == 0) {
                ln60.e(qc60Var);
                qc60Var.p.a(Long.valueOf(j), "Persisting first open");
                kk60Var.b(j);
            }
            ln60.d(uq60Var2);
            vp40Var = uq60Var2.s;
            if (vp40Var.f()) {
                uj60 uj60Var7 = ((ln60) vp40Var.c).i;
                ln60.c(uj60Var7);
                uj60Var7.z.t(null);
            }
            if (ln60Var3.h()) {
                qy60Var2 = qy60Var;
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    e960VarO2 = ln60Var3.o();
                    e960VarO2.Y1();
                    if (TextUtils.isEmpty(e960VarO2.o)) {
                        ln60Var3.r();
                        strC2 = ln60Var3.o().c2();
                        uj60Var2.S1();
                        string2 = uj60Var2.c2().getString("gmp_app_id", null);
                        e960 e960VarO15 = ln60Var3.o();
                        e960VarO15.Y1();
                        str2 = e960VarO15.o;
                        uj60Var2.S1();
                        if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                            ln60.e(qc60Var);
                            qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                            uj60Var2.S1();
                            uj60Var2.S1();
                            if (uj60Var2.c2().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit116 = uj60Var2.c2().edit();
                            editorEdit116.clear();
                            editorEdit116.apply();
                            if (boolValueOf != null) {
                                uj60Var2.S1();
                                SharedPreferences.Editor editorEdit117 = uj60Var2.c2().edit();
                                editorEdit117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit117.apply();
                            }
                            ln60Var3.p().k0();
                            ln60Var2 = ln60Var3;
                            ln60Var2.v.h2();
                            ln60Var2.v.g2();
                            kk60Var.b(j);
                            rc2Var2 = rc2Var;
                            rc2Var2.t(null);
                        } else {
                            rc2Var2 = rc2Var;
                            ln60Var2 = ln60Var3;
                        }
                        String strC9 = ln60Var2.o().c2();
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit118 = uj60Var2.c2().edit();
                        editorEdit118.putString("gmp_app_id", strC9);
                        editorEdit118.apply();
                        e960 e960VarO16 = ln60Var2.o();
                        e960VarO16.Y1();
                        String str17 = e960VarO16.o;
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit119 = uj60Var2.c2().edit();
                        editorEdit119.putString("admob_app_id", str17);
                        editorEdit119.apply();
                    } else {
                        rc2Var2 = rc2Var;
                        ln60Var2 = ln60Var3;
                    }
                } else {
                    ln60Var3.r();
                    strC2 = ln60Var3.o().c2();
                    uj60Var2.S1();
                    string2 = uj60Var2.c2().getString("gmp_app_id", null);
                    e960 e960VarO17 = ln60Var3.o();
                    e960VarO17.Y1();
                    str2 = e960VarO17.o;
                    uj60Var2.S1();
                    if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                        ln60.e(qc60Var);
                        qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                        uj60Var2.S1();
                        uj60Var2.S1();
                        if (uj60Var2.c2().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit1110 = uj60Var2.c2().edit();
                        editorEdit1110.clear();
                        editorEdit1110.apply();
                        if (boolValueOf != null) {
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit1111 = uj60Var2.c2().edit();
                            editorEdit1111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit1111.apply();
                        }
                        ln60Var3.p().k0();
                        ln60Var2 = ln60Var3;
                        ln60Var2.v.h2();
                        ln60Var2.v.g2();
                        kk60Var.b(j);
                        rc2Var2 = rc2Var;
                        rc2Var2.t(null);
                    } else {
                        rc2Var2 = rc2Var;
                        ln60Var2 = ln60Var3;
                    }
                    String strC10 = ln60Var2.o().c2();
                    uj60Var2.S1();
                    SharedPreferences.Editor editorEdit1112 = uj60Var2.c2().edit();
                    editorEdit1112.putString("gmp_app_id", strC10);
                    editorEdit1112.apply();
                    e960 e960VarO18 = ln60Var2.o();
                    e960VarO18.Y1();
                    String str18 = e960VarO18.o;
                    uj60Var2.S1();
                    SharedPreferences.Editor editorEdit1113 = uj60Var2.c2().edit();
                    editorEdit1113.putString("admob_app_id", str18);
                    editorEdit1113.apply();
                }
                if (!uj60Var2.e2().i(xp60.ANALYTICS_STORAGE)) {
                    rc2Var2.t(null);
                }
                ln60.d(uq60Var2);
                uq60Var2.t(rc2Var2.p());
                ln60.c(qy60Var2);
                ((ln60) qy60Var2.c).b.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                if (TextUtils.isEmpty(ln60Var2.o().c2())) {
                    e960VarO = ln60Var2.o();
                    e960VarO.Y1();
                    if (!TextUtils.isEmpty(e960VarO.o)) {
                        zF = ln60Var2.f();
                        sharedPreferences = uj60Var2.e;
                        if (sharedPreferences == null) {
                            zContains = z;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            uj60Var2.a2(!zF);
                        }
                        if (zF) {
                            ln60.d(uq60Var2);
                            uq60Var2.r2();
                        }
                        vv60 vv60Var7 = ln60Var2.l;
                        ln60.d(vv60Var7);
                        vv60Var7.g.j();
                        ln60Var2.q().d2(new AtomicReference());
                        ou60 ou60VarQ7 = ln60Var2.q();
                        Bundle bundleD7 = uj60Var2.B.d();
                        ou60VarQ7.S1();
                        ou60VarQ7.Y1();
                        ou60VarQ7.c2(new cv60(ou60VarQ7, ou60VarQ7.n2(false), bundleD7));
                    }
                } else {
                    zF = ln60Var2.f();
                    sharedPreferences = uj60Var2.e;
                    if (sharedPreferences == null) {
                        zContains = z;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        uj60Var2.a2(!zF);
                    }
                    if (zF) {
                        ln60.d(uq60Var2);
                        uq60Var2.r2();
                    }
                    vv60 vv60Var8 = ln60Var2.l;
                    ln60.d(vv60Var8);
                    vv60Var8.g.j();
                    ln60Var2.q().d2(new AtomicReference());
                    ou60 ou60VarQ8 = ln60Var2.q();
                    Bundle bundleD8 = uj60Var2.B.d();
                    ou60VarQ8.S1();
                    ou60VarQ8.Y1();
                    ou60VarQ8.c2(new cv60(ou60VarQ8, ou60VarQ8.n2(false), bundleD8));
                }
            } else if (ln60Var3.f()) {
                ln60.c(qy60Var);
                qy60Var2 = qy60Var;
                if (!qy60Var2.Y2("android.permission.INTERNET")) {
                    ln60.e(qc60Var);
                    qc60Var.h.b("App is missing INTERNET permission");
                }
                if (!qy60Var2.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                    ln60.e(qc60Var);
                    qc60Var.h.b("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!va30.a(context2).d()) {
                    if (!qy60.D2(context2)) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!qy60.N2(context2)) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("AppMeasurementService not registered/enabled");
                    }
                }
                ln60.e(qc60Var);
                qc60Var.h.b("Uploading is not possible. App measurement disabled");
            } else {
                qy60Var2 = qy60Var;
            }
            pz60.a();
            if (wu30Var.e2(null, se40.H0)) {
                ln60.c(qy60Var2);
                qy60Var2.S1();
                if (qy60Var2.e3() == 1) {
                    ln60.d(uq60Var2);
                    xn60 xn60Var4 = new xn60((byte) 0);
                    xn60Var4.c = uq60Var2;
                    new Thread(xn60Var4).start();
                }
            }
            uj60Var2.r.c(true);
        }
        wu30Var2.j().h.b("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf == null) {
            listAsList = null;
        } else {
            stringArray = ((ln60) wu30Var2.c).b.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = null;
            } else {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList == null) {
            e960Var2.k = listAsList;
        } else if (listAsList.isEmpty()) {
            e960Var2.j().m.b("Safelisted event list is empty. Ignoring");
        } else {
            it2 = listAsList.iterator();
            do {
                if (it2.hasNext()) {
                    e960Var2.k = listAsList;
                }
            } while (e960Var2.Q1().T2("safelisted event", (String) it2.next()));
        }
        if (packageManager != null) {
            e960Var2.m = psg.R(context) ? 1 : 0;
        } else {
            e960Var2.m = 0;
        }
        ln60Var4.H.incrementAndGet();
        e960Var2.d = true;
        ln60.e(qc60Var);
        vd60Var = qc60Var.n;
        vd60Var.a(106000L, "App measurement initialized, version");
        ln60.e(qc60Var);
        vd60Var.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        strB2 = e960Var.b2();
        if (TextUtils.isEmpty(ln60Var3.c)) {
            if (qy60Var3.X2(strB2, wu30Var.e)) {
                ln60.e(qc60Var);
                vd60Var.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                ln60.e(qc60Var);
                vd60Var.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strB2);
            }
        }
        ln60.e(qc60Var);
        qc60Var.o.b("Debug-level message logging enabled");
        if (ln60Var3.F != atomicInteger.get()) {
            ln60.e(qc60Var);
            qc60Var.h.c("Not all components initialized", Integer.valueOf(ln60Var3.F), Integer.valueOf(atomicInteger.get()));
        }
        ln60Var3.y = true;
        zzdw zzdwVar2 = (zzdw) zzqVar.h;
        context2 = ln60Var3.b;
        j = ln60Var3.I;
        uq60Var = ln60Var3.q;
        ln60.e(dn60Var);
        dn60Var.S1();
        pz60.a();
        if (wu30Var.e2(null, se40.H0)) {
            ln60.c(qy60Var3);
            qy60Var3.S1();
            if (qy60Var3.e3() == 1) {
                ln60 ln60Var6 = (ln60) qy60Var3.c;
                qy60Var3.S1();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                szr.J(ln60Var6.b, new fl1(ln60Var6, false, (byte) 14), intentFilter2);
                qy60Var3.j().o.b("Registered app receiver");
            }
        }
        ln60.c(uj60Var);
        uj60Var2 = uj60Var;
        rc2 rc2Var4 = uj60Var2.y;
        rc2Var = uj60Var2.j;
        kk60Var = uj60Var2.i;
        zp60VarE2 = uj60Var2.e2();
        int i8 = zp60VarE2.b;
        gq60VarB2 = wu30Var.b2("google_analytics_default_allow_ad_storage", false);
        gq60VarB3 = wu30Var.b2("google_analytics_default_allow_analytics_storage", false);
        gq60Var = gq60.UNINITIALIZED;
        if (gq60VarB2 == gq60Var) {
            qy60Var = qy60Var3;
            if (zp60.h(-10, uj60Var2.c2().getInt("consent_source", 100))) {
                EnumMap enumMap3 = new EnumMap(xp60.class);
                enumMap3.put(xp60.AD_STORAGE, gq60VarB2);
                enumMap3.put(xp60.ANALYTICS_STORAGE, gq60VarB3);
                zp60Var = new zp60(enumMap3, -10);
            } else if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    zp60Var = null;
                } else {
                    zp60Var = null;
                }
            } else if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                zp60Var = null;
            } else {
                zp60Var = null;
            }
        } else {
            qy60Var = qy60Var3;
            if (zp60.h(-10, uj60Var2.c2().getInt("consent_source", 100))) {
                EnumMap enumMap4 = new EnumMap(xp60.class);
                enumMap4.put(xp60.AD_STORAGE, gq60VarB2);
                enumMap4.put(xp60.ANALYTICS_STORAGE, gq60VarB3);
                zp60Var = new zp60(enumMap4, -10);
            } else if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    zp60Var = null;
                } else {
                    zp60Var = null;
                }
            } else if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                zp60Var = null;
            } else {
                zp60Var = null;
            }
        }
        if (zp60Var != null) {
            ln60.d(uq60Var);
            uq60Var.n2(zp60Var, j, true);
        } else {
            zp60Var = zp60VarE2;
        }
        ln60.d(uq60Var);
        ln60Var = (ln60) uq60Var.c;
        uq60Var.m2(zp60Var);
        uj60Var2.S1();
        int i9 = i540.c(uj60Var2.c2().getString("dma_consent_settings", null)).a;
        gq60VarB4 = wu30Var.b2("google_analytics_default_allow_ad_personalization_signals", true);
        if (gq60VarB4 != gq60Var) {
            ln60.e(qc60Var);
            qc60Var.p.a(gq60VarB4, "Default ad personalization consent from Manifest");
        }
        gq60VarB5 = wu30Var.b2("google_analytics_default_allow_ad_user_data", true);
        if (gq60VarB5 == gq60Var) {
            if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    i540VarB = i540.b(30, bundle2);
                    it = i540VarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                            ln60.d(uq60Var);
                            uq60Var.l2(i540VarB, true);
                        }
                    }
                }
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    uq60Var2 = uq60Var;
                    z = false;
                } else {
                    uq60Var2 = uq60Var;
                    z = false;
                }
            } else {
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    i540VarB = i540.b(30, bundle2);
                    it = i540VarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                            ln60.d(uq60Var);
                            uq60Var.l2(i540VarB, true);
                        }
                    }
                }
                if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                    uq60Var2 = uq60Var;
                    z = false;
                } else {
                    uq60Var2 = uq60Var;
                    z = false;
                }
            }
        } else if (!TextUtils.isEmpty(ln60Var3.o().c2())) {
            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                i540VarB = i540.b(30, bundle2);
                it = i540VarB.e.values().iterator();
                while (it.hasNext()) {
                    if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                        ln60.d(uq60Var);
                        uq60Var.l2(i540VarB, true);
                    }
                }
            }
            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                uq60Var2 = uq60Var;
                z = false;
            } else {
                uq60Var2 = uq60Var;
                z = false;
            }
        } else {
            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                i540VarB = i540.b(30, bundle2);
                it = i540VarB.e.values().iterator();
                while (it.hasNext()) {
                    if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                        ln60.d(uq60Var);
                        uq60Var.l2(i540VarB, true);
                    }
                }
            }
            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                uq60Var2 = uq60Var;
                z = false;
            } else {
                uq60Var2 = uq60Var;
                z = false;
            }
        }
        boolD2 = wu30Var.d2("google_analytics_tcf_data_enabled");
        if (boolD2 == null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = boolD2.booleanValue();
        }
        if (zBooleanValue) {
            ln60.e(qc60Var);
            qc60Var.o.b("TCF client enabled.");
            ln60.d(uq60Var2);
            uq60Var2.S1();
            uq60Var2.j().o.b("Register tcfPrefChangeListener.");
            if (uq60Var2.v == null) {
                uq60Var2.w = new is60(uq60Var2, ln60Var, (byte) 1);
                or60 or60Var5 = new or60();
                or60Var5.a = uq60Var2;
                uq60Var2.v = or60Var5;
            }
            uq60Var2.K1().b2().registerOnSharedPreferenceChangeListener(uq60Var2.v);
            ln60.d(uq60Var2);
            uq60Var2.u2();
        }
        if (kk60Var.a() == 0) {
            ln60.e(qc60Var);
            qc60Var.p.a(Long.valueOf(j), "Persisting first open");
            kk60Var.b(j);
        }
        ln60.d(uq60Var2);
        vp40Var = uq60Var2.s;
        if (vp40Var.f()) {
            uj60 uj60Var8 = ((ln60) vp40Var.c).i;
            ln60.c(uj60Var8);
            uj60Var8.z.t(null);
        }
        if (ln60Var3.h()) {
            qy60Var2 = qy60Var;
            if (TextUtils.isEmpty(ln60Var3.o().c2())) {
                e960VarO2 = ln60Var3.o();
                e960VarO2.Y1();
                if (TextUtils.isEmpty(e960VarO2.o)) {
                    ln60Var3.r();
                    strC2 = ln60Var3.o().c2();
                    uj60Var2.S1();
                    string2 = uj60Var2.c2().getString("gmp_app_id", null);
                    e960 e960VarO19 = ln60Var3.o();
                    e960VarO19.Y1();
                    str2 = e960VarO19.o;
                    uj60Var2.S1();
                    if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                        ln60.e(qc60Var);
                        qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                        uj60Var2.S1();
                        uj60Var2.S1();
                        if (uj60Var2.c2().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit1114 = uj60Var2.c2().edit();
                        editorEdit1114.clear();
                        editorEdit1114.apply();
                        if (boolValueOf != null) {
                            uj60Var2.S1();
                            SharedPreferences.Editor editorEdit1115 = uj60Var2.c2().edit();
                            editorEdit1115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit1115.apply();
                        }
                        ln60Var3.p().k0();
                        ln60Var2 = ln60Var3;
                        ln60Var2.v.h2();
                        ln60Var2.v.g2();
                        kk60Var.b(j);
                        rc2Var2 = rc2Var;
                        rc2Var2.t(null);
                    } else {
                        rc2Var2 = rc2Var;
                        ln60Var2 = ln60Var3;
                    }
                    String strC11 = ln60Var2.o().c2();
                    uj60Var2.S1();
                    SharedPreferences.Editor editorEdit1116 = uj60Var2.c2().edit();
                    editorEdit1116.putString("gmp_app_id", strC11);
                    editorEdit1116.apply();
                    e960 e960VarO110 = ln60Var2.o();
                    e960VarO110.Y1();
                    String str19 = e960VarO110.o;
                    uj60Var2.S1();
                    SharedPreferences.Editor editorEdit1117 = uj60Var2.c2().edit();
                    editorEdit1117.putString("admob_app_id", str19);
                    editorEdit1117.apply();
                } else {
                    rc2Var2 = rc2Var;
                    ln60Var2 = ln60Var3;
                }
            } else {
                ln60Var3.r();
                strC2 = ln60Var3.o().c2();
                uj60Var2.S1();
                string2 = uj60Var2.c2().getString("gmp_app_id", null);
                e960 e960VarO111 = ln60Var3.o();
                e960VarO111.Y1();
                str2 = e960VarO111.o;
                uj60Var2.S1();
                if (qy60.I2(strC2, string2, str2, uj60Var2.c2().getString("admob_app_id", null))) {
                    ln60.e(qc60Var);
                    qc60Var.n.b("Rechecking which service to use due to a GMP App Id change");
                    uj60Var2.S1();
                    uj60Var2.S1();
                    if (uj60Var2.c2().contains("measurement_enabled")) {
                        boolValueOf = Boolean.valueOf(uj60Var2.c2().getBoolean("measurement_enabled", true));
                    } else {
                        boolValueOf = null;
                    }
                    SharedPreferences.Editor editorEdit1118 = uj60Var2.c2().edit();
                    editorEdit1118.clear();
                    editorEdit1118.apply();
                    if (boolValueOf != null) {
                        uj60Var2.S1();
                        SharedPreferences.Editor editorEdit1119 = uj60Var2.c2().edit();
                        editorEdit1119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                        editorEdit1119.apply();
                    }
                    ln60Var3.p().k0();
                    ln60Var2 = ln60Var3;
                    ln60Var2.v.h2();
                    ln60Var2.v.g2();
                    kk60Var.b(j);
                    rc2Var2 = rc2Var;
                    rc2Var2.t(null);
                } else {
                    rc2Var2 = rc2Var;
                    ln60Var2 = ln60Var3;
                }
                String strC12 = ln60Var2.o().c2();
                uj60Var2.S1();
                SharedPreferences.Editor editorEdit11110 = uj60Var2.c2().edit();
                editorEdit11110.putString("gmp_app_id", strC12);
                editorEdit11110.apply();
                e960 e960VarO112 = ln60Var2.o();
                e960VarO112.Y1();
                String str110 = e960VarO112.o;
                uj60Var2.S1();
                SharedPreferences.Editor editorEdit11111 = uj60Var2.c2().edit();
                editorEdit11111.putString("admob_app_id", str110);
                editorEdit11111.apply();
            }
            if (!uj60Var2.e2().i(xp60.ANALYTICS_STORAGE)) {
                rc2Var2.t(null);
            }
            ln60.d(uq60Var2);
            uq60Var2.t(rc2Var2.p());
            ln60.c(qy60Var2);
            ((ln60) qy60Var2.c).b.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            if (TextUtils.isEmpty(ln60Var2.o().c2())) {
                e960VarO = ln60Var2.o();
                e960VarO.Y1();
                if (!TextUtils.isEmpty(e960VarO.o)) {
                    zF = ln60Var2.f();
                    sharedPreferences = uj60Var2.e;
                    if (sharedPreferences == null) {
                        zContains = z;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        uj60Var2.a2(!zF);
                    }
                    if (zF) {
                        ln60.d(uq60Var2);
                        uq60Var2.r2();
                    }
                    vv60 vv60Var9 = ln60Var2.l;
                    ln60.d(vv60Var9);
                    vv60Var9.g.j();
                    ln60Var2.q().d2(new AtomicReference());
                    ou60 ou60VarQ9 = ln60Var2.q();
                    Bundle bundleD9 = uj60Var2.B.d();
                    ou60VarQ9.S1();
                    ou60VarQ9.Y1();
                    ou60VarQ9.c2(new cv60(ou60VarQ9, ou60VarQ9.n2(false), bundleD9));
                }
            } else {
                zF = ln60Var2.f();
                sharedPreferences = uj60Var2.e;
                if (sharedPreferences == null) {
                    zContains = z;
                } else {
                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                }
                if (!zContains) {
                    uj60Var2.a2(!zF);
                }
                if (zF) {
                    ln60.d(uq60Var2);
                    uq60Var2.r2();
                }
                vv60 vv60Var10 = ln60Var2.l;
                ln60.d(vv60Var10);
                vv60Var10.g.j();
                ln60Var2.q().d2(new AtomicReference());
                ou60 ou60VarQ10 = ln60Var2.q();
                Bundle bundleD10 = uj60Var2.B.d();
                ou60VarQ10.S1();
                ou60VarQ10.Y1();
                ou60VarQ10.c2(new cv60(ou60VarQ10, ou60VarQ10.n2(false), bundleD10));
            }
        } else if (ln60Var3.f()) {
            ln60.c(qy60Var);
            qy60Var2 = qy60Var;
            if (!qy60Var2.Y2("android.permission.INTERNET")) {
                ln60.e(qc60Var);
                qc60Var.h.b("App is missing INTERNET permission");
            }
            if (!qy60Var2.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                ln60.e(qc60Var);
                qc60Var.h.b("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!va30.a(context2).d()) {
                if (!qy60.D2(context2)) {
                    ln60.e(qc60Var);
                    qc60Var.h.b("AppMeasurementReceiver not registered/enabled");
                }
                if (!qy60.N2(context2)) {
                    ln60.e(qc60Var);
                    qc60Var.h.b("AppMeasurementService not registered/enabled");
                }
            }
            ln60.e(qc60Var);
            qc60Var.h.b("Uploading is not possible. App measurement disabled");
        } else {
            qy60Var2 = qy60Var;
        }
        pz60.a();
        if (wu30Var.e2(null, se40.H0)) {
            ln60.c(qy60Var2);
            qy60Var2.S1();
            if (qy60Var2.e3() == 1) {
                ln60.d(uq60Var2);
                xn60 xn60Var5 = new xn60((byte) 0);
                xn60Var5.c = uq60Var2;
                new Thread(xn60Var5).start();
            }
        }
        uj60Var2.r.c(true);
    }

    private final void c() {
        synchronized (((hv60) this.d)) {
            try {
                ((hv60) this.d).b = false;
                if (!((hv60) this.d).d.i2()) {
                    ((hv60) this.d).d.j().p.b("Connected to service");
                    ou60 ou60Var = ((hv60) this.d).d;
                    j660 j660Var = (j660) this.c;
                    ou60Var.S1();
                    ou60Var.f = j660Var;
                    ou60Var.m2();
                    ou60Var.l2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x038e A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:136:0x0390 A[Catch: all -> 0x03c7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:132:0x037c, B:136:0x0390), top: B:286:0x037c }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0666  */
    /* JADX WARN: Code duplicated, block: B:286:0x037c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        View view;
        View view2;
        ViewGroup viewGroup2;
        fd40 fd40Var;
        Drawable drawable;
        gt40 gt40Var;
        gt40 gt40Var2;
        ta50 ta50Var;
        byte b = 4;
        int i = 0;
        switch (this.b) {
            case 0:
                n650 n650Var = (n650) this.c;
                c750 c750Var = (c750) this.d;
                d650 d650Var = n650Var.c;
                b650 b650Var = n650Var.d;
                if (d650Var.e() || n650Var.c.d()) {
                    String[] strArr = {"1098", "3011"};
                    int i2 = 0;
                    while (true) {
                        if (i2 < 2) {
                            View viewN3 = c750Var.n3(strArr[i2]);
                            if (viewN3 == null || !(viewN3 instanceof ViewGroup)) {
                                i2++;
                            } else {
                                viewGroup = (ViewGroup) viewN3;
                            }
                        } else {
                            viewGroup = null;
                        }
                    }
                } else {
                    viewGroup = null;
                }
                Context context = c750Var.d().getContext();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                synchronized (b650Var) {
                    view = b650Var.d;
                }
                if (view == null) {
                    if (b650Var.j() instanceof wc40) {
                        wc40 wc40Var = (wc40) b650Var.j();
                        if (viewGroup == null) {
                            n650.b(layoutParams, wc40Var.i);
                            viewGroup = null;
                        }
                        xc40 xc40Var = new xc40(context);
                        cn1.x(wc40Var);
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(xc40.c, null, null));
                        shapeDrawable.getPaint().setColor(wc40Var.e);
                        xc40Var.setLayoutParams(layoutParams);
                        xc40Var.setBackground(shapeDrawable);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        String str = wc40Var.b;
                        if (!TextUtils.isEmpty(str)) {
                            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                            TextView textView = new TextView(context);
                            textView.setLayoutParams(layoutParams3);
                            textView.setId(1195835393);
                            textView.setTypeface(Typeface.DEFAULT);
                            textView.setText(str);
                            textView.setTextColor(wc40Var.f);
                            textView.setTextSize(wc40Var.g);
                            sp50 sp50Var = ua40.f.a;
                            textView.setPadding(sp50.n(4, context), 0, sp50.k(context.getResources().getDisplayMetrics(), 4), 0);
                            xc40Var.addView(textView);
                            layoutParams2.addRule(1, textView.getId());
                        }
                        ImageView imageView = new ImageView(context);
                        imageView.setLayoutParams(layoutParams2);
                        imageView.setId(1195835394);
                        ArrayList arrayList = wc40Var.c;
                        if (arrayList != null && arrayList.size() > 1) {
                            xc40Var.b = new AnimationDrawable();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                try {
                                    xc40Var.b.addFrame((Drawable) ngn.E3(((yc40) it.next()).d()), wc40Var.h);
                                } catch (Exception e) {
                                    zvz.U("Error while getting drawable.", e);
                                }
                            }
                            imageView.setBackground(xc40Var.b);
                        } else if (arrayList.size() == 1) {
                            try {
                                imageView.setImageDrawable((Drawable) ngn.E3(((yc40) arrayList.get(0)).d()));
                            } catch (Exception e2) {
                                zvz.U("Error while getting drawable.", e2);
                            }
                        }
                        xc40Var.addView(imageView);
                        xc40Var.setContentDescription((CharSequence) qb40.d.c.a(xa40.L3));
                        view2 = xc40Var;
                    } else {
                        view2 = null;
                    }
                    break;
                } else {
                    zzben zzbenVar = n650Var.i;
                    synchronized (b650Var) {
                        view2 = b650Var.d;
                    }
                    if (zzbenVar != null && viewGroup == null) {
                        n650.b(layoutParams, zzbenVar.f);
                        view2.setLayoutParams(layoutParams);
                        viewGroup = null;
                    }
                }
                if (view2 != null) {
                    if (view2.getParent() instanceof ViewGroup) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                    }
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                        viewGroup.addView(view2);
                    } else {
                        oq30 oq30Var = new oq30(c750Var.d().getContext());
                        oq30Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        oq30Var.addView(view2);
                        FrameLayout frameLayoutH = c750Var.h();
                        if (frameLayoutH != null) {
                            frameLayoutH.addView(oq30Var);
                        }
                    }
                    c750Var.E3(view2, c750Var.a());
                }
                g260 g260Var = k650.q;
                int i3 = g260Var.e;
                int i4 = 0;
                while (true) {
                    if (i4 < i3) {
                        View viewN4 = c750Var.n3((String) g260Var.get(i4));
                        i4++;
                        if (viewN4 instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) viewN4;
                        }
                    } else {
                        viewGroup2 = null;
                    }
                }
                n650Var.h.execute(new l650(n650Var, viewGroup2, (byte) 0));
                if (viewGroup2 == null) {
                    return;
                }
                byte b2 = 14;
                if (n650Var.c(viewGroup2, true)) {
                    if (b650Var.m() != null) {
                        b650Var.m().U0(new m330(c750Var, viewGroup2, b2));
                        return;
                    }
                    return;
                }
                qa40 qa40Var = xa40.G9;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && n650Var.c(viewGroup2, false)) {
                    synchronized (b650Var) {
                        gt40Var = b650Var.j;
                    }
                    if (gt40Var != null) {
                        synchronized (b650Var) {
                            gt40Var2 = b650Var.j;
                        }
                        gt40Var2.U0(new m330(c750Var, viewGroup2, b2));
                        return;
                    }
                    return;
                }
                viewGroup2.removeAllViews();
                View viewD = c750Var.d();
                Context context2 = viewD != null ? viewD.getContext() : null;
                if (context2 != null) {
                    z550 z550Var = n650Var.j;
                    synchronized (z550Var) {
                        fd40Var = z550Var.a;
                    }
                    if (fd40Var != null) {
                        try {
                            h7g h7gVarE = fd40Var.e();
                            if (h7gVarE == null || (drawable = (Drawable) ngn.E3(h7gVarE)) == null) {
                                return;
                            }
                            ImageView imageView2 = new ImageView(context2);
                            imageView2.setImageDrawable(drawable);
                            h7g h7gVarJ = c750Var.j();
                            if (h7gVarJ == null) {
                                imageView2.setScaleType(n650.k);
                            } else if (((Boolean) qb40Var.c.a(xa40.P5)).booleanValue()) {
                                imageView2.setScaleType((ImageView.ScaleType) ngn.E3(h7gVarJ));
                            } else {
                                imageView2.setScaleType(n650.k);
                            }
                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            viewGroup2.addView(imageView2);
                            return;
                        } catch (RemoteException unused) {
                            zvz.W("Could not get main image drawable");
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                uc50 uc50Var = (uc50) this.c;
                o670 o670Var = ((n670) this.d).a;
                int iN = uc50Var.n();
                g260 g260Var2 = o670.m;
                o670Var.f(iN);
                return;
            case 2:
                final pb50 pb50Var = (pb50) ((vo30) this.c).c;
                String str2 = (String) this.d;
                int i5 = 5;
                ds50 ds50VarA = cs50.a(5, pb50Var.f);
                ds50VarA.e();
                try {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject = new JSONObject(str2).getJSONObject("initializer_settings").getJSONObject("config");
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        final String next = itKeys.next();
                        final ds50 ds50VarA2 = cs50.a(i5, pb50Var.f);
                        ds50VarA2.e();
                        ds50VarA2.G(next);
                        final Object obj = new Object();
                        final sp40 sp40Var = new sp40();
                        lpi lpiVarI = ha50.i(sp40Var, ((Long) qb40.d.c.a(xa40.N1)).longValue(), TimeUnit.SECONDS, pb50Var.k);
                        pb50Var.l.b(next);
                        pb50Var.o.t(next);
                        g470.A.getClass();
                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                        lpiVarI.k(new Runnable() { // from class: jb50
                            @Override // java.lang.Runnable
                            public final void run() {
                                pb50 pb50Var2 = pb50Var;
                                Object obj2 = obj;
                                sp40 sp40Var2 = sp40Var;
                                String str3 = next;
                                long j = jElapsedRealtime;
                                ds50 ds50Var = ds50VarA2;
                                synchronized (obj2) {
                                    try {
                                        if (!sp40Var2.b.isDone()) {
                                            g470.A.getClass();
                                            pb50Var2.d((int) (SystemClock.elapsedRealtime() - j), false, str3, "Timeout.");
                                            pb50Var2.l.a(str3, RtspHeaders.Values.TIMEOUT);
                                            pb50Var2.o.a(str3, RtspHeaders.Values.TIMEOUT);
                                            is50 is50Var = pb50Var2.p;
                                            ds50Var.t("Timeout");
                                            ds50Var.d(false);
                                            is50Var.b(ds50Var.o());
                                            sp40Var2.a(Boolean.FALSE);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }, pb50Var.i);
                        arrayList2.add(lpiVarI);
                        ob50 ob50Var = new ob50(jElapsedRealtime, obj, next, sp40Var, pb50Var, ds50VarA2);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        ArrayList arrayList3 = new ArrayList();
                        if (jSONObjectOptJSONObject != null) {
                            try {
                                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                                for (int i6 = i; i6 < jSONArray.length(); i6++) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                                    String strOptString = jSONObject2.optString("format", "");
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                                    Bundle bundle = new Bundle();
                                    if (jSONObjectOptJSONObject2 != null) {
                                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                        while (itKeys2.hasNext()) {
                                            String next2 = itKeys2.next();
                                            bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                        }
                                    }
                                    arrayList3.add(new zzbkw(strOptString, bundle));
                                }
                            } catch (JSONException unused2) {
                            }
                        }
                        pb50Var.d(0, false, next, "");
                        try {
                            oq50 oq50VarB = pb50Var.h.b(next, new JSONObject());
                            Executor executor = pb50Var.j;
                            try {
                                pb50 pb50Var2 = pb50Var;
                                try {
                                    p830 p830Var = new p830((Object) pb50Var2, (Serializable) next, (Object) ob50Var, (Object) oq50VarB, (Object) arrayList3, (byte) 3);
                                    pb50Var = pb50Var2;
                                    ob50Var = ob50Var;
                                    executor.execute(p830Var);
                                } catch (zzfaw e3) {
                                    e = e3;
                                    pb50Var = pb50Var2;
                                    ob50Var = ob50Var;
                                    try {
                                        ob50Var.b4(((Boolean) qb40.d.c.a(xa40.Bc)).booleanValue() ? "Failed to create Adapter." + ServerSentEventKt.SPACE + e.getMessage() : "Failed to create Adapter.");
                                    } catch (RemoteException e4) {
                                        zvz.U("", e4);
                                    }
                                } catch (JSONException e5) {
                                    e = e5;
                                    pb50Var = pb50Var2;
                                    zvz.O("Malformed CLD response", e);
                                    pb50Var.o.l("MalformedJson");
                                    ta50Var = pb50Var.l;
                                    synchronized (ta50Var) {
                                        if (!((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue()) {
                                            HashMap mapE = ta50Var.e();
                                            mapE.put("action", "aaia");
                                            mapE.put("aair", "MalformedJson");
                                            ta50Var.b.add(mapE);
                                        }
                                        pb50Var.e.b(e);
                                        g470.A.g.h("AdapterInitializer.updateAdapterStatus", e);
                                        is50 is50Var = pb50Var.p;
                                        ds50VarA.g(e);
                                        ds50VarA.d(false);
                                        is50Var.b(ds50VarA.o());
                                        return;
                                    }
                                }
                            } catch (zzfaw e6) {
                                e = e6;
                            }
                        } catch (zzfaw e7) {
                            e = e7;
                        }
                        i5 = 5;
                        i = 0;
                    }
                    o160 o160VarT = o160.t(arrayList2);
                    y240 y240Var = new y240(pb50Var, ds50VarA, (byte) 6);
                    pp40 pp40Var = pb50Var.i;
                    x560 x560Var = new x560(o160VarT, false, false);
                    x560Var.q = new w560(x560Var, y240Var, pp40Var);
                    x560Var.w();
                    return;
                } catch (JSONException e8) {
                    e = e8;
                    zvz.O("Malformed CLD response", e);
                    pb50Var.o.l("MalformedJson");
                    ta50Var = pb50Var.l;
                    synchronized (ta50Var) {
                        if (!((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue()) {
                            HashMap mapE2 = ta50Var.e();
                            mapE2.put("action", "aaia");
                            mapE2.put("aair", "MalformedJson");
                            ta50Var.b.add(mapE2);
                        }
                    }
                    pb50Var.e.b(e);
                    g470.A.g.h("AdapterInitializer.updateAdapterStatus", e);
                    is50 is50Var2 = pb50Var.p;
                    ds50VarA.g(e);
                    ds50VarA.d(false);
                    is50Var2.b(ds50VarA.o());
                    return;
                }
            case 3:
                pa50 pa50Var = (pa50) this.c;
                Long l = (Long) this.d;
                g470.A.getClass();
                edj.Q(pa50Var, "cld_r", SystemClock.elapsedRealtime() - l.longValue());
                return;
            case 4:
                f2w f2wVar = (f2w) this.c;
                cu50 cu50Var = cu50.zzc;
                View view3 = (View) this.d;
                for (xt50 xt50Var : ((HashMap) f2wVar.f).values()) {
                    if (!xt50Var.f) {
                        xt50Var.b.a(view3, cu50Var);
                    }
                }
                ((mu50) f2wVar.g).a(view3, cu50Var);
                return;
            case 5:
                ((i23) ((ivf) this.c).n).addView((View) ngn.E3((h7g) this.d));
                return;
            case 6:
                ((ao50) this.c).d.b1((zze) this.d);
                return;
            case 7:
                ((ap50) ((f2w) this.c).g).d.b1((zze) this.d);
                return;
            case 8:
                a();
                return;
            case 9:
                cf7 cf7Var = (cf7) this.c;
                try {
                    ((Runnable) this.d).run();
                    return;
                } catch (RuntimeException e9) {
                    ((x860) cf7Var.e).a("error caused by ", e9);
                    return;
                }
            case 10:
                ((b560) this.c).r((j160) this.d);
                return;
            case 11:
                ec2 ec2Var = (ec2) this.d;
                bm60 bm60Var = (bm60) ec2Var.d;
                String str3 = (String) ec2Var.c;
                xp40 xp40Var = (xp40) this.c;
                ln60 ln60Var = bm60Var.a;
                dn60 dn60Var = ln60Var.k;
                qc60 qc60Var = ln60Var.j;
                ln60.e(dn60Var);
                dn60Var.S1();
                Bundle bundle2 = new Bundle();
                bundle2.putString("package_name", str3);
                try {
                    er40 er40Var = (er40) xp40Var;
                    Parcel parcelG0 = er40Var.g0();
                    yn40.c(parcelG0, bundle2);
                    Parcel parcelD2 = er40Var.d2(1, parcelG0);
                    Bundle bundle3 = (Bundle) yn40.a(parcelD2, Bundle.CREATOR);
                    parcelD2.recycle();
                    if (bundle3 == null) {
                        ln60.e(qc60Var);
                        qc60Var.h.b("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e10) {
                    ln60.e(qc60Var);
                    qc60Var.h.a(e10.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                dn60 dn60Var2 = ln60Var.k;
                ln60.e(dn60Var2);
                dn60Var2.S1();
                throw new IllegalStateException("Unexpected call on client side");
            case 12:
                b();
                return;
            case 13:
                ax60 ax60Var = ((zn60) this.d).b;
                ax60Var.e0();
                zzae zzaeVar = (zzae) this.c;
                if (zzaeVar.d.b() == null) {
                    ax60Var.getClass();
                    String str4 = zzaeVar.b;
                    cn1.x(str4);
                    zzo zzoVarP = ax60Var.P(str4);
                    if (zzoVarP != null) {
                        ax60Var.n(zzaeVar, zzoVarP);
                        return;
                    }
                    return;
                }
                ax60Var.getClass();
                String str5 = zzaeVar.b;
                cn1.x(str5);
                zzo zzoVarP2 = ax60Var.P(str5);
                if (zzoVarP2 != null) {
                    ax60Var.K(zzaeVar, zzoVarP2);
                    return;
                }
                return;
            case 14:
                nj60 nj60Var = (nj60) this.d;
                synchronized (nj60Var.d) {
                    try {
                        b5o b5oVar = (b5o) nj60Var.e;
                        if (b5oVar != null) {
                            Exception exception = ((Task) this.c).getException();
                            cn1.x(exception);
                            b5oVar.p(exception);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 15:
                c();
                return;
            case 16:
                ax60 ax60Var2 = (ax60) this.c;
                ax60Var2.e0();
                Runnable runnable = (Runnable) this.d;
                ax60Var2.m().S1();
                ArrayList arrayList4 = ax60Var2.q;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    ax60Var2.q = arrayList4;
                }
                arrayList4.add(runnable);
                ax60Var2.g0();
                return;
            case 17:
                ir30 ir30Var = ((q070) ((ym60) this.c).c).V1;
                vzi vziVar = (vzi) this.d;
                Handler handler = ir30Var.a;
                if (handler != null) {
                    handler.post(new hy60(ir30Var, vziVar, b));
                    return;
                }
                return;
            default:
                zzgp zzgpVar = (zzgp) this.c;
                gw50 gw50Var = (gw50) this.d;
                String str6 = zzgpVar.e;
                try {
                    Parcel parcelE1 = gw50Var.E1();
                    int i7 = vq40.a;
                    parcelE1.writeInt(0);
                    parcelE1.writeByteArray(null);
                    try {
                        gw50Var.c.transact(1, parcelE1, null, 1);
                        return;
                    } finally {
                        parcelE1.recycle();
                    }
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
        }
    }

    public /* synthetic */ m650(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ m650(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }

    public /* synthetic */ m650(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
