package defpackage;

import android.content.Context;
import android.content.IntentSender;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.qazaqtour.qazaqtour.db.MetadataUpdater$UidNameItem;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.encoders.EncodingException;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorDelegate;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.renderer.MapboxRenderer;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Constructor;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e42 implements k42, x3e, pox, ObjectConstructor, ct8, sg5, l7o, b5o, CameraChangedCallback, z3e, MapLoadingErrorDelegate, RenderFrameFinishedCallback, ifw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e42(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.z3e
    public Object a(Object obj, Object obj2, Object obj3) {
        vh5 vh5Var = (vh5) this.c;
        obj.getClass();
        obj2.getClass();
        obj3.getClass();
        return (tz00) vh5Var.invoke(obj, obj2, obj3);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                obj.getClass();
                return (njn) ((po4) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (d4y) ((ij) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (Pair) ((j0b) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (dhb) ((j0b) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (Map) ((j0b) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (lgw) ((m1k) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (fp6) ((j0b) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (MetadataUpdater$UidNameItem) ((db1) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (Unit) ((um2) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                ((j0b) obj2).invoke(obj);
                return Boolean.FALSE;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (xd5) ((geb) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (lgw) ((n6s) obj2).invoke(obj);
            default:
                obj.getClass();
                return (lgw) ((n6s) obj2).invoke(obj);
        }
    }

    public qb4 b(rt60 rt60Var) throws IOException {
        rb4 rb4Var = (rb4) this.c;
        URL url = (URL) rt60Var.b;
        if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
            Log.i("TRuntime.CctTransportBackend", String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) rt60Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    un8 un8Var = rb4Var.a;
                    wq2 wq2Var = (wq2) rt60Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    g9h g9hVar = (g9h) un8Var.c;
                    yah yahVar = new yah(bufferedWriter, g9hVar.b, g9hVar.c, g9hVar.d, g9hVar.e);
                    yahVar.h(wq2Var);
                    yahVar.j();
                    yahVar.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
                        Log.i("TRuntime.CctTransportBackend", String.format("Status Code: %d", numValueOf));
                    }
                    ut3.j0("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    ut3.j0("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new qb4(responseCode, new URL(httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new qb4(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            qb4 qb4Var = new qb4(responseCode, null, au2.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return qb4Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (EncodingException e) {
            e = e;
            ut3.n0("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new qb4(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            ut3.n0("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new qb4(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            ut3.n0("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new qb4(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            ut3.n0("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new qb4(400, null, 0L);
        }
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        cgn cgnVar = (cgn) this.c;
        cgnVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) cgnVar.a()).iterator();
        while (it.hasNext()) {
            qty qtyVar = (qty) ((ya30) it.next());
            qtyVar.getClass();
            arrayList.addAll((List) new rew(new gty(qtyVar, (byte) 0), (byte) 1).d());
        }
        qewVar.b(arrayList);
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 5:
                return ConstructorConstructor.lambda$newDefaultConstructor$2((Constructor) obj);
            default:
                return ConstructorConstructor.lambda$newUnsafeAllocator$4((Class) obj);
        }
    }

    @Override // defpackage.k42
    public int d(int i, huh huhVar) {
        return ((ia3) this.c).a(0, i, huhVar);
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
        cq6 cq6Var = (cq6) this.c;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        cq6Var.b.set((bq6) cfor.get());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x041a  */
    /* JADX WARN: Code duplicated, block: B:102:0x041f  */
    /* JADX WARN: Code duplicated, block: B:124:0x055f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0568  */
    /* JADX WARN: Code duplicated, block: B:130:0x0588  */
    /* JADX WARN: Code duplicated, block: B:139:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:145:0x03b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0234  */
    /* JADX WARN: Code duplicated, block: B:51:0x025e  */
    /* JADX WARN: Code duplicated, block: B:54:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0310 A[LOOP:3: B:66:0x030a->B:68:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0324  */
    /* JADX WARN: Code duplicated, block: B:72:0x032b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0394  */
    /* JADX WARN: Code duplicated, block: B:80:0x039c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0407  */
    /* JADX WARN: Code duplicated, block: B:99:0x0412  */
    @Override // defpackage.sg5
    public Object j(lxc lxcVar) throws Throwable {
        String str;
        String str2;
        c78 c78Var;
        int i;
        Throwable th;
        String strL;
        FirebaseCrashlytics firebaseCrashlytics;
        long jCurrentTimeMillis;
        String strJ;
        String str3;
        String strL2;
        int iO;
        String string;
        String[] strArr;
        ArrayList arrayList;
        int i2;
        StringBuilder sb;
        Iterator it;
        String string2;
        String strA0;
        dr5 dr5Var;
        boolean z;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        tuv tuvVarF;
        c78 c78Var2;
        Task taskOnSuccessTask;
        Context context;
        boolean z2;
        String str4;
        boolean zExists;
        NetworkInfo activeNetworkInfo;
        Resources resources;
        tuv tuvVarF2;
        String str5;
        String string3;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.c;
        int i3 = CrashlyticsRegistrar.c;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        a3d a3dVar = (a3d) lxcVar.get(a3d.class);
        n3d n3dVar = (n3d) lxcVar.get(n3d.class);
        abo aboVarL = lxcVar.l(bq6.class);
        abo aboVarL2 = lxcVar.l(ic0.class);
        abo aboVarL3 = lxcVar.l(i4d.class);
        ExecutorService executorService = (ExecutorService) lxcVar.c(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) lxcVar.c(crashlyticsRegistrar.b);
        a3dVar.a();
        Context context2 = a3dVar.a;
        String packageName = context2.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 19.2.1 for " + packageName, null);
        ko40 ko40Var = new ko40(executorService, executorService2);
        lxc lxcVar2 = new lxc(context2);
        c78 c78Var3 = new c78(a3dVar);
        x9g x9gVar = new x9g(context2, packageName, n3dVar, c78Var3);
        cq6 cq6Var = new cq6(aboVarL);
        vc0 vc0Var = new vc0(aboVarL2);
        up6 up6Var = new up6(c78Var3, lxcVar2);
        r4d r4dVar = r4d.a;
        ftv ftvVar = ftv.CRASHLYTICS;
        r4d r4dVar2 = r4d.a;
        p4d p4dVarA = r4d.a(ftvVar);
        if (p4dVarA.b != null) {
            Log.d("SessionsDependencies", "Subscriber " + ftvVar + " already registered.");
            str = null;
        } else {
            p4dVarA.b = up6Var;
            Log.d("SessionsDependencies", "Subscriber " + ftvVar + " registered.");
            str = null;
            p4dVarA.a.c(null);
        }
        Context context3 = context2;
        aq6 aq6Var = new aq6(a3dVar, x9gVar, cq6Var, c78Var3, new uc0(vc0Var), new uc0(vc0Var), lxcVar2, up6Var, new c6j((Object) aboVarL3, (byte) 14), ko40Var);
        ko40 ko40Var2 = aq6Var.p;
        a3dVar.a();
        String str6 = a3dVar.c.b;
        int iO2 = p45.O(context3, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iO2 == 0) {
            iO2 = p45.O(context3, "com.crashlytics.android.build_id", "string");
        }
        String string4 = iO2 != 0 ? context3.getResources().getString(iO2) : str;
        ArrayList<on3> arrayList2 = new ArrayList();
        int iO3 = p45.O(context3, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iO4 = p45.O(context3, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iO5 = p45.O(context3, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        try {
            try {
                try {
                    if (iO3 == 0 || iO4 == 0 || iO5 == 0) {
                        str2 = str6;
                        c78Var = c78Var3;
                        String str7 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iO3), Integer.valueOf(iO4), Integer.valueOf(iO5));
                        i = 3;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            th = null;
                            Log.d("FirebaseCrashlytics", str7, null);
                        }
                        strL = rr4.l("Mapping file ID is: ", string4);
                        if (Log.isLoggable("FirebaseCrashlytics", i)) {
                            Log.d("FirebaseCrashlytics", strL, th);
                        }
                        for (on3 on3Var : arrayList2) {
                            String strC = on3Var.c();
                            String strA = on3Var.a();
                            String strB = on3Var.b();
                            StringBuilder sbW = rr4.w("Build id for ", strC, " on ", strA, ": ");
                            sbW.append(strB);
                            string3 = sbW.toString();
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", string3, null);
                            }
                        }
                        z930 z930Var = new z930(context3);
                        String packageName2 = context3.getPackageName();
                        String strD = x9gVar.d();
                        PackageInfo packageInfo = context3.getPackageManager().getPackageInfo(packageName2, 0);
                        String string5 = Long.toString(packageInfo.getLongVersionCode());
                        str3 = packageInfo.versionName;
                        if (str3 == null) {
                            str3 = "0.0";
                        }
                        String str8 = str3;
                        dr5 dr5Var2 = new dr5(str2, string4, arrayList2, strD, packageName2, string5, str8, z930Var);
                        String str9 = str2;
                        strL2 = rr4.l("Installer package name is: ", strD);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strL2, null);
                        }
                        ug5 ug5Var = new ug5();
                        String strD2 = x9gVar.d();
                        qyx qyxVar = new qyx((byte) 1);
                        c6j c6jVar = new c6j((Object) qyxVar, (byte) 18);
                        s0f s0fVar = new s0f(lxcVar2);
                        Locale locale = Locale.US;
                        pq8 pq8Var = new pq8(d6e.B("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str9, "/settings"), ug5Var);
                        String str10 = Build.MANUFACTURER;
                        String str11 = x9g.h;
                        String strO = d6e.o(str10.replaceAll(str11, ""), "/", Build.MODEL.replaceAll(str11, ""));
                        String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str11, "");
                        String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str11, "");
                        iO = p45.O(context3, "com.google.firebase.crashlytics.mapping_file_id", "string");
                        if (iO == 0) {
                            iO = p45.O(context3, "com.crashlytics.android.build_id", "string");
                        }
                        if (iO != 0) {
                            string = context3.getResources().getString(iO);
                        } else {
                            string = null;
                        }
                        strArr = new String[]{string, str9, str8, string5};
                        arrayList = new ArrayList();
                        i2 = 0;
                        while (i2 < 4) {
                            str5 = strArr[i2];
                            Context context4 = context3;
                            if (str5 != null) {
                                arrayList.add(str5.replace("-", "").toLowerCase(Locale.US));
                            }
                            i2++;
                            context3 = context4;
                        }
                        Context context5 = context3;
                        Collections.sort(arrayList);
                        sb = new StringBuilder();
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                        }
                        string2 = sb.toString();
                        if (string2.length() > 0) {
                            strA0 = p45.a0(string2);
                        } else {
                            strA0 = null;
                        }
                        z = false;
                        dr5Var = new dr5(context5, new nvv(str9, strO, strReplaceAll, strReplaceAll2, x9gVar, strA0, str8, string5, xv8.determineFrom(strD2).getId()), qyxVar, c6jVar, s0fVar, pq8Var, c78Var);
                        evv evvVar = evv.USE_CACHE;
                        atomicReference = (AtomicReference) dr5Var.h;
                        atomicReference2 = (AtomicReference) dr5Var.g;
                        if (((Context) dr5Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((nvv) dr5Var.b).f) || (tuvVarF2 = dr5Var.f(evvVar)) == null) {
                            tuvVarF = dr5Var.f(evv.IGNORE_CACHE_EXPIRATION);
                            if (tuvVarF != null) {
                                atomicReference2.set(tuvVarF);
                                ((hey) atomicReference.get()).d(tuvVarF);
                            }
                            c78Var2 = (c78) dr5Var.f;
                            w470 w470Var = ((hey) c78Var2.h).a;
                            synchronized (c78Var2.f) {
                                w470 w470Var2 = ((hey) c78Var2.g).a;
                            }
                            taskOnSuccessTask = oie.B(w470Var, w470Var2).onSuccessTask((jr6) ko40Var.c, new phm(dr5Var, ko40Var, z, (byte) 19));
                        } else {
                            atomicReference2.set(tuvVarF2);
                            ((hey) atomicReference.get()).d(tuvVarF2);
                            taskOnSuccessTask = Tasks.d(null);
                        }
                        byte b = 26;
                        taskOnSuccessTask.addOnFailureListener(new dx9(b));
                        lxc lxcVar3 = aq6Var.j;
                        context = aq6Var.a;
                        if (context != null || (resources = context.getResources()) == null) {
                            z2 = true;
                        } else {
                            int iO6 = p45.O(context, "com.crashlytics.RequireBuildId", "bool");
                            if (iO6 > 0) {
                                z2 = resources.getBoolean(iO6);
                            } else {
                                int iO7 = p45.O(context, "com.crashlytics.RequireBuildId", "string");
                                if (iO7 > 0) {
                                    z2 = Boolean.parseBoolean(context.getString(iO7));
                                } else {
                                    z2 = true;
                                }
                            }
                        }
                        str4 = (String) dr5Var2.b;
                        if (z2) {
                            if (TextUtils.isEmpty(str4)) {
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", ".     |  | ");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                                Log.e("FirebaseCrashlytics", ".    \\    /");
                                Log.e("FirebaseCrashlytics", ".     \\  /");
                                Log.e("FirebaseCrashlytics", ".      \\/");
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", ".      /\\");
                                Log.e("FirebaseCrashlytics", ".     /  \\");
                                Log.e("FirebaseCrashlytics", ".    /    \\");
                                Log.e("FirebaseCrashlytics", ".   / |  | \\");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".");
                                k530.f("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                                return null;
                            }
                        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                        }
                        String str12 = new rs3().a;
                        byte b2 = 5;
                        aq6Var.f = new k930("crash_marker", lxcVar3, b2);
                        aq6Var.e = new k930("initialization_marker", lxcVar3, b2);
                        lxc lxcVar4 = new lxc(str12, lxcVar3, ko40Var2);
                        fzq fzqVar = new fzq(lxcVar3);
                        k930 k930Var = new k930(new d0x[]{new pk5(b)});
                        ((abo) aq6Var.o.c).a(new o6s(new dq6(lxcVar4), (byte) 1));
                        aq6Var.h = new xp6(aq6Var.a, aq6Var.i, aq6Var.b, aq6Var.j, aq6Var.f, dr5Var2, lxcVar4, fzqVar, lxc.k(aq6Var.a, aq6Var.i, aq6Var.j, dr5Var2, fzqVar, lxcVar4, k930Var, dr5Var, aq6Var.c, aq6Var.m, aq6Var.p), aq6Var.n, aq6Var.l, aq6Var.m, aq6Var.p);
                        k930 k930Var2 = aq6Var.e;
                        zExists = new File((File) ((lxc) k930Var2.d).c, (String) k930Var2.c).exists();
                        aq6Var.g = Boolean.TRUE.equals((Boolean) ((jr6) ko40Var2.c).a().submit(new pq5(aq6Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                        xp6 xp6Var = aq6Var.h;
                        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                        ((jr6) xp6Var.e.c).b(new z21(xp6Var, str12, (byte) 6));
                        ir6 ir6Var = new ir6(new s0f((Object) xp6Var, (byte) 27), dr5Var, defaultUncaughtExceptionHandler, xp6Var.j);
                        xp6Var.n = ir6Var;
                        Thread.setDefaultUncaughtExceptionHandler(ir6Var);
                        if (zExists || (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                            }
                            ((jr6) ko40Var2.c).b(new z21(aq6Var, dr5Var, (byte) 7));
                        } else {
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                            }
                            aq6Var.b(dr5Var);
                        }
                        firebaseCrashlytics = new FirebaseCrashlytics(aq6Var);
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (jCurrentTimeMillis > 16) {
                            strJ = d6e.j(jCurrentTimeMillis, "Initializing Crashlytics blocked main for ", " ms");
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", strJ, null);
                            }
                        }
                        return firebaseCrashlytics;
                    }
                    String[] stringArray = context3.getResources().getStringArray(iO3);
                    String[] stringArray2 = context3.getResources().getStringArray(iO4);
                    String[] stringArray3 = context3.getResources().getStringArray(iO5);
                    if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                        int i4 = 0;
                        while (i4 < stringArray3.length) {
                            int i5 = i4;
                            arrayList2.add(new on3(stringArray[i4], stringArray2[i4], stringArray3[i5]));
                            i4 = i5 + 1;
                            str6 = str6;
                            c78Var3 = c78Var3;
                        }
                        str2 = str6;
                        c78Var = c78Var3;
                    } else {
                        str2 = str6;
                        c78Var = c78Var3;
                        String str13 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", str13, null);
                        }
                    }
                    i = 3;
                    aq6Var.g = Boolean.TRUE.equals((Boolean) ((jr6) ko40Var2.c).a().submit(new pq5(aq6Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    aq6Var.g = false;
                }
                byte b3 = 5;
                aq6Var.f = new k930("crash_marker", lxcVar3, b3);
                aq6Var.e = new k930("initialization_marker", lxcVar3, b3);
                lxc lxcVar5 = new lxc(str12, lxcVar3, ko40Var2);
                fzq fzqVar2 = new fzq(lxcVar3);
                k930 k930Var3 = new k930(new d0x[]{new pk5(b)});
                ((abo) aq6Var.o.c).a(new o6s(new dq6(lxcVar5), (byte) 1));
                aq6Var.h = new xp6(aq6Var.a, aq6Var.i, aq6Var.b, aq6Var.j, aq6Var.f, dr5Var2, lxcVar5, fzqVar2, lxc.k(aq6Var.a, aq6Var.i, aq6Var.j, dr5Var2, fzqVar2, lxcVar5, k930Var3, dr5Var, aq6Var.c, aq6Var.m, aq6Var.p), aq6Var.n, aq6Var.l, aq6Var.m, aq6Var.p);
                k930 k930Var4 = aq6Var.e;
                zExists = new File((File) ((lxc) k930Var4.d).c, (String) k930Var4.c).exists();
                xp6 xp6Var2 = aq6Var.h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                ((jr6) xp6Var2.e.c).b(new z21(xp6Var2, str12, (byte) 6));
                ir6 ir6Var2 = new ir6(new s0f((Object) xp6Var2, (byte) 27), dr5Var, defaultUncaughtExceptionHandler2, xp6Var2.j);
                xp6Var2.n = ir6Var2;
                Thread.setDefaultUncaughtExceptionHandler(ir6Var2);
                if (zExists) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    ((jr6) ko40Var2.c).b(new z21(aq6Var, dr5Var, (byte) 7));
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    ((jr6) ko40Var2.c).b(new z21(aq6Var, dr5Var, (byte) 7));
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics was not started due to an exception during initialization", e);
                aq6Var.h = null;
            }
            String packageName3 = context3.getPackageName();
            String strD3 = x9gVar.d();
            PackageInfo packageInfo2 = context3.getPackageManager().getPackageInfo(packageName3, 0);
            String string6 = Long.toString(packageInfo2.getLongVersionCode());
            str3 = packageInfo2.versionName;
            if (str3 == null) {
                str3 = "0.0";
            }
            String str14 = str3;
            dr5 dr5Var3 = new dr5(str2, string4, arrayList2, strD3, packageName3, string6, str14, z930Var);
            String str15 = str2;
            strL2 = rr4.l("Installer package name is: ", strD3);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strL2, null);
            }
            ug5 ug5Var2 = new ug5();
            String strD4 = x9gVar.d();
            qyx qyxVar2 = new qyx((byte) 1);
            c6j c6jVar2 = new c6j((Object) qyxVar2, (byte) 18);
            s0f s0fVar2 = new s0f(lxcVar2);
            Locale locale2 = Locale.US;
            pq8 pq8Var2 = new pq8(d6e.B("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str15, "/settings"), ug5Var2);
            String str16 = Build.MANUFACTURER;
            String str17 = x9g.h;
            String strO2 = d6e.o(str16.replaceAll(str17, ""), "/", Build.MODEL.replaceAll(str17, ""));
            String strReplaceAll3 = Build.VERSION.INCREMENTAL.replaceAll(str17, "");
            String strReplaceAll4 = Build.VERSION.RELEASE.replaceAll(str17, "");
            iO = p45.O(context3, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iO == 0) {
                iO = p45.O(context3, "com.crashlytics.android.build_id", "string");
            }
            if (iO != 0) {
                string = context3.getResources().getString(iO);
            } else {
                string = null;
            }
            strArr = new String[]{string, str15, str14, string6};
            arrayList = new ArrayList();
            i2 = 0;
            while (i2 < 4) {
                str5 = strArr[i2];
                Context context6 = context3;
                if (str5 != null) {
                    arrayList.add(str5.replace("-", "").toLowerCase(Locale.US));
                }
                i2++;
                context3 = context6;
            }
            Context context7 = context3;
            Collections.sort(arrayList);
            sb = new StringBuilder();
            it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            string2 = sb.toString();
            if (string2.length() > 0) {
                strA0 = p45.a0(string2);
            } else {
                strA0 = null;
            }
            z = false;
            dr5Var = new dr5(context7, new nvv(str15, strO2, strReplaceAll3, strReplaceAll4, x9gVar, strA0, str14, string6, xv8.determineFrom(strD4).getId()), qyxVar2, c6jVar2, s0fVar2, pq8Var2, c78Var);
            evv evvVar2 = evv.USE_CACHE;
            atomicReference = (AtomicReference) dr5Var.h;
            atomicReference2 = (AtomicReference) dr5Var.g;
            if (((Context) dr5Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((nvv) dr5Var.b).f)) {
                tuvVarF = dr5Var.f(evv.IGNORE_CACHE_EXPIRATION);
                if (tuvVarF != null) {
                    atomicReference2.set(tuvVarF);
                    ((hey) atomicReference.get()).d(tuvVarF);
                }
                c78Var2 = (c78) dr5Var.f;
                w470 w470Var3 = ((hey) c78Var2.h).a;
                synchronized (c78Var2.f) {
                    w470 w470Var4 = ((hey) c78Var2.g).a;
                    taskOnSuccessTask = oie.B(w470Var3, w470Var4).onSuccessTask((jr6) ko40Var.c, new phm(dr5Var, ko40Var, z, (byte) 19));
                }
            } else {
                tuvVarF = dr5Var.f(evv.IGNORE_CACHE_EXPIRATION);
                if (tuvVarF != null) {
                    atomicReference2.set(tuvVarF);
                    ((hey) atomicReference.get()).d(tuvVarF);
                }
                c78Var2 = (c78) dr5Var.f;
                w470 w470Var5 = ((hey) c78Var2.h).a;
                synchronized (c78Var2.f) {
                    w470 w470Var6 = ((hey) c78Var2.g).a;
                    taskOnSuccessTask = oie.B(w470Var5, w470Var6).onSuccessTask((jr6) ko40Var.c, new phm(dr5Var, ko40Var, z, (byte) 19));
                }
            }
            byte b4 = 26;
            taskOnSuccessTask.addOnFailureListener(new dx9(b4));
            lxc lxcVar6 = aq6Var.j;
            context = aq6Var.a;
            if (context != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            str4 = (String) dr5Var3.b;
            if (z2) {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str4)) {
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".     |  | ");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                Log.e("FirebaseCrashlytics", ".    \\    /");
                Log.e("FirebaseCrashlytics", ".     \\  /");
                Log.e("FirebaseCrashlytics", ".      \\/");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".      /\\");
                Log.e("FirebaseCrashlytics", ".     /  \\");
                Log.e("FirebaseCrashlytics", ".    /    \\");
                Log.e("FirebaseCrashlytics", ".   / |  | \\");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".");
                k530.f("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str18 = new rs3().a;
            firebaseCrashlytics = new FirebaseCrashlytics(aq6Var);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("FirebaseCrashlytics", "Error retrieving app package info.", e2);
            firebaseCrashlytics = null;
        }
        th = null;
        strL = rr4.l("Mapping file ID is: ", string4);
        if (Log.isLoggable("FirebaseCrashlytics", i)) {
            Log.d("FirebaseCrashlytics", strL, th);
        }
        while (r2.hasNext()) {
            String strC2 = on3Var.c();
            String strA2 = on3Var.a();
            String strB2 = on3Var.b();
            StringBuilder sbW2 = rr4.w("Build id for ", strC2, " on ", strA2, ": ");
            sbW2.append(strB2);
            string3 = sbW2.toString();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", string3, null);
            }
        }
        z930 z930Var2 = new z930(context3);
        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (jCurrentTimeMillis > 16) {
            strJ = d6e.j(jCurrentTimeMillis, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strJ, null);
            }
        }
        return firebaseCrashlytics;
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        return Tasks.d((br5) this.c);
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 12:
                GoogleDeviceLocationProvider.doStart$lambda$0((Function1) obj2, obj);
                break;
            default:
                int i = HomepageActivity.O1;
                ((qwf) obj2).invoke(obj);
                break;
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        HomepageActivity homepageActivity = (HomepageActivity) this.c;
        int i = HomepageActivity.O1;
        exc.getClass();
        if (exc instanceof ResolvableApiException) {
            try {
                ((ResolvableApiException) exc).a(homepageActivity);
            } catch (IntentSender.SendIntentException e) {
                y.b("HomepageActivity", "Error occurred while attempting to request location", e);
            }
        }
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged cameraChanged) {
        MapDisplayFragment.onCameraChangeCallback$lambda$0((MapDisplayFragment) this.c, cameraChanged);
    }

    @Override // com.mapbox.maps.MapLoadingErrorDelegate
    public void sendMapLoadingError(MapLoadingError mapLoadingError) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 19:
                MapboxMap._init_$lambda$1((NativeObserver) obj, mapLoadingError);
                break;
            default:
                MapboxMap._init_$lambda$2((MapboxMap) obj, mapLoadingError);
                break;
        }
    }

    @Override // com.mapbox.maps.RenderFrameFinishedCallback
    public void run(RenderFrameFinished renderFrameFinished) {
        MapboxRenderer.renderFrameFinishedCallback$lambda$0((MapboxRenderer) this.c, renderFrameFinished);
    }
}
