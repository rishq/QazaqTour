package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleManager;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c9j implements uxm, hju, ehj, mzn, win, iys {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public c9j(byte b) {
        this.b = b;
        switch (b) {
            case 18:
                this.c = new WeakHashMap();
                this.d = new WeakHashMap();
                this.e = new WeakHashMap();
                break;
            case 22:
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.d = list;
                break;
        }
    }

    public static c9j k(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        c9j c9jVar = new c9j(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) c9jVar.d)) {
            try {
                ((ArrayDeque) c9jVar.d).clear();
                String string = ((SharedPreferences) c9jVar.c).getString("topic_operation_queue", "");
                if (!TextUtils.isEmpty(string) && string.contains(",")) {
                    String[] strArrSplit = string.split(",", -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) c9jVar.d).add(str);
                        }
                    }
                    return c9jVar;
                }
                return c9jVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c9j q(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new c9j((Object) context, (Object) context.obtainStyledAttributes(attributeSet, iArr, i, 0), (byte) 17);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        wb wbVar = (wb) this.c;
        if (wbVar != null) {
            try {
                wbVar.run();
            } catch (Exception e) {
                y.b((String) this.d, "Error during onComplete:".concat((String) this.e), e);
            }
        }
    }

    @Override // defpackage.win
    public void b(l8i l8iVar) {
        WeakReference weakReference = (WeakReference) this.c;
        Continuation continuation = null;
        if ((weakReference != null ? (l8i) weakReference.get() : null) == l8iVar) {
            return;
        }
        y1x y1xVar = (y1x) this.d;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        if (l8iVar == null) {
            this.c = null;
            return;
        }
        this.c = new WeakReference(l8iVar);
        ycd ycdVar = (ycd) ((tv20) this.e).c;
        if (ycdVar != null) {
            y1x y1xVar2 = (y1x) this.d;
            if (y1xVar2 != null) {
                y1xVar2.a(null);
            }
            this.d = ln1.f0(szr.x(l8iVar), null, null, new ed1(l8iVar, ycdVar, this, continuation, (byte) 15), 3);
        }
    }

    @Override // defpackage.ehj
    public ugj build() {
        return (b1v) ((ov9) this.c).C((String) this.d, (String) this.e, null, o42.e);
    }

    @Override // defpackage.ehj
    public ehj d(String str) {
        this.e = str;
        return this;
    }

    @Override // defpackage.uxm
    public boolean e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.c;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.win
    public void f(Object obj) {
        y1x y1xVar = (y1x) this.d;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.d = null;
    }

    @Override // defpackage.win
    public void h(Object obj) {
        l8i l8iVar;
        ycd ycdVar = (ycd) obj;
        WeakReference weakReference = (WeakReference) this.c;
        if (weakReference == null || (l8iVar = (l8i) weakReference.get()) == null || ycdVar == null) {
            return;
        }
        y1x y1xVar = (y1x) this.d;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.d = ln1.f0(szr.x(l8iVar), null, null, new ed1(l8iVar, ycdVar, this, continuation, (byte) 15), 3);
    }

    public void i(b1 b1Var) {
        if (((String) this.d) != null) {
            b1Var.e((MapboxStyleManager) this.c, new LayerPosition((String) this.d, null, null));
            return;
        }
        String str = (String) this.e;
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.c;
        if (str != null) {
            b1Var.e(mapboxStyleManager, new LayerPosition(null, (String) this.e, null));
        } else {
            b1Var.e(mapboxStyleManager, null);
        }
    }

    public boolean j(String str, boolean z) {
        boolean z2 = ((AtomicBoolean) this.e).get();
        if (!z2 && z) {
            ((zxg) ((xxg) this.c)).b(str);
        }
        g8a g8aVar = (g8a) this.d;
        if (g8aVar != null) {
            g8aVar.b(str);
        }
        return z2;
    }

    public ColorStateList l(int i) {
        int resourceId;
        ColorStateList colorStateListV;
        TypedArray typedArray = (TypedArray) this.d;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListV = szr.v(resourceId, (Context) this.c)) == null) ? typedArray.getColorStateList(i) : colorStateListV;
    }

    public Drawable m(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.d;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : cn1.Q((Context) this.c, resourceId);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        ((jq60) mh1Var).b(new vo30((Object) heyVar, (byte) 25), (e140) this.c, (tpi) this.d, (IntentFilter[]) this.e);
    }

    public Drawable o(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.d).hasValue(i) || (resourceId = ((TypedArray) this.d).getResourceId(i, 0)) == 0) {
            return null;
        }
        ll1 ll1VarA = ll1.a();
        Context context = (Context) this.c;
        synchronized (ll1VarA) {
            drawableE = ll1VarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        y.b((String) this.d, (String) this.e, th);
    }

    public Typeface p(int i, int i2, gm1 gm1Var) {
        int resourceId = ((TypedArray) this.d).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = (TypedValue) this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        TypedValue typedValue2 = typedValue;
        Context context = (Context) this.c;
        ThreadLocal threadLocal = gbt.a;
        if (context.isRestricted()) {
            return null;
        }
        return gbt.b(context, resourceId, typedValue2, i2, gm1Var, true, false);
    }

    public void r(Network network, boolean z) {
        boolean z2;
        boolean z3 = false;
        for (Network network2 : ((ConnectivityManager) this.c).getAllNetworks()) {
            if (Intrinsics.f(network2, network)) {
                z2 = z;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) this.c).getNetworkCapabilities(network2);
                z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z2) {
                z3 = true;
                break;
            }
        }
        g3y g3yVar = (g3y) this.d;
        synchronized (g3yVar) {
            try {
                if (((u1s) g3yVar.b.get()) != null) {
                    g3yVar.f = z3;
                } else {
                    g3yVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(j7i j7iVar) {
        fpv fpvVar = (fpv) this.e;
        if (fpvVar != null) {
            fpvVar.run();
        }
        fpv fpvVar2 = new fpv((p8i) this.c, j7iVar);
        this.e = fpvVar2;
        ((Handler) this.d).postAtFrontOfQueue(fpvVar2);
    }

    @Override // defpackage.uxm
    public void shutdown() {
        ((ConnectivityManager) this.c).unregisterNetworkCallback((xym) this.e);
    }

    public void t(String str, String str2) {
        str2.getClass();
        ((Properties) this.d).setProperty(str, str2);
        v();
    }

    public String toString() {
        switch (this.b) {
            case 4:
                String str = (String) this.e;
                String str2 = (String) this.d;
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.c;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb.append(" action=");
                    sb.append(str2);
                }
                if (str != null) {
                    sb.append(" mimetype=");
                    sb.append(str);
                }
                sb.append(" }");
                return sb.toString();
            case 24:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.d);
                sb2.append(CoreConstants.CURLY_LEFT);
                ne20 ne20Var = (ne20) ((ne20) this.c).d;
                String str3 = "";
                while (ne20Var != null) {
                    hr40 hr40Var = (hr40) ne20Var.c;
                    sb2.append(str3);
                    if (hr40Var == null || !hr40.class.isArray()) {
                        sb2.append(hr40Var);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{hr40Var});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    ne20Var = (ne20) ne20Var.d;
                    str3 = ", ";
                }
                sb2.append(CoreConstants.CURLY_RIGHT);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u() {
        ((TypedArray) this.d).recycle();
    }

    public void v() {
        File file = (File) this.e;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ((Properties) this.d).store(fileOutputStream, (String) null);
                Unit unit = Unit.a;
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            zgj zgjVar = (zgj) this.c;
            if (zgjVar != null) {
                zgjVar.error("Failed to save property file with path " + file.getAbsolutePath() + ", error stacktrace: " + lza.b(th3));
            }
        }
    }

    public void w(int i, int[] iArr, int[] iArr2, String[] strArr) {
        ((String[][]) this.c)[i] = strArr;
        ((int[][]) this.d)[i] = iArr;
        ((int[][]) this.e)[i] = iArr2;
    }

    public URL x() {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority((String) this.d).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        wp1 wp1Var = (wp1) this.c;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(wp1Var.a).appendPath("settings");
        q21 q21Var = wp1Var.c;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", q21Var.c).appendQueryParameter("display_version", q21Var.b).build().toString());
    }

    public void y() {
        nhl nhlVar = (nhl) this.c;
        String str = (String) this.d;
        List list = (List) nhlVar.j(str);
        if (list != null) {
            list.remove((Function0) this.e);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        nhlVar.l(str, list);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
    }

    public /* synthetic */ c9j(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ c9j(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ c9j(String str) {
        this.b = (byte) 24;
        ne20 ne20Var = new ne20((byte) 8);
        this.c = ne20Var;
        this.e = ne20Var;
        this.d = str;
    }

    public c9j(xxg xxgVar, g8a g8aVar) {
        this.b = (byte) 10;
        xxgVar.getClass();
        this.c = xxgVar;
        this.d = g8aVar;
        this.e = new AtomicBoolean(false);
    }

    public c9j(to6 to6Var, yvx yvxVar) {
        this.b = (byte) 16;
        to6Var.getClass();
        yvxVar.getClass();
        this.c = to6Var;
        this.d = yvxVar;
        this.e = new c6j((Object) this, (byte) 23);
    }

    public c9j(File file, String str, zgj zgjVar) {
        this.b = (byte) 6;
        this.c = zgjVar;
        this.d = new Properties();
        this.e = new File(file, str.concat(".properties"));
    }

    public c9j(j1k j1kVar, ya30 ya30Var, q0b q0bVar) {
        this.b = (byte) 19;
        ya30Var.getClass();
        this.c = j1kVar;
        this.d = ya30Var;
        this.e = q0bVar;
    }

    public c9j(r79 r79Var, lns lnsVar) {
        this.b = (byte) 5;
        this.c = r79Var;
        this.d = lnsVar;
        this.e = new ConcurrentHashMap();
    }

    public c9j(w8i w8iVar) {
        this.b = HttpConstants.CR;
        this.c = new p8i(w8iVar, true);
        this.d = new Handler(Looper.getMainLooper());
    }

    public c9j(String str, n5g n5gVar, OkHttpClient okHttpClient) {
        this.b = (byte) 11;
        str.getClass();
        okHttpClient.getClass();
        this.d = str;
        this.c = n5gVar;
        this.e = okHttpClient;
    }

    public c9j(ek20 ek20Var, int i, ReferenceQueue referenceQueue) {
        this.b = (byte) 21;
        this.e = new tv20(ek20Var, i, this, referenceQueue);
    }

    public c9j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = (byte) 14;
        this.d = new ArrayDeque();
        this.c = sharedPreferences;
        this.e = scheduledThreadPoolExecutor;
    }

    public c9j(ConnectivityManager connectivityManager, g3y g3yVar) {
        this.b = (byte) 7;
        this.c = connectivityManager;
        this.d = g3yVar;
        xym xymVar = new xym(this, (byte) 1);
        this.e = xymVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), xymVar);
    }

    public c9j(String str, String str2, wb wbVar) {
        this.b = (byte) 15;
        this.d = str;
        this.e = str2;
        this.c = wbVar;
    }

    public c9j(List list, jaa jaaVar, y9a y9aVar, jaa jaaVar2) {
        this.b = (byte) 3;
        y9aVar.getClass();
        jaaVar2.getClass();
        this.c = list;
        this.d = jaaVar;
        this.e = y9aVar;
    }

    public c9j(wp1 wp1Var, CoroutineContext coroutineContext) {
        this.b = (byte) 8;
        coroutineContext.getClass();
        this.c = wp1Var;
        this.e = coroutineContext;
        this.d = "firebase-settings.crashlytics.com";
    }

    public c9j(int i) {
        this.b = (byte) 20;
        this.c = new String[i][];
        this.d = new int[i][];
        this.e = new int[i][];
    }
}
