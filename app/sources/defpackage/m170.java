package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import io.ktor.sse.ServerSentEventKt;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m170 {
    public static final rp50 l = new rp50(Looper.getMainLooper(), (byte) 1);
    public String g;
    public volatile String h;
    public final AtomicReference a = new AtomicReference(null);
    public final AtomicReference b = new AtomicReference(null);
    public final AtomicReference c = new AtomicReference(new Bundle());
    public final AtomicBoolean d = new AtomicBoolean();
    public boolean e = true;
    public final Object f = new Object();
    public boolean i = false;
    public boolean j = false;
    public final ExecutorService k = Executors.newSingleThreadExecutor();

    public static int C(Context context, Uri uri) {
        String strA;
        if (context == null) {
            zvz.N("Trying to open chrome custom tab on a null context");
            return 3;
        }
        if (!(context instanceof Activity)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return 2;
        }
        qa40 qa40Var = xa40.v4;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            gb40 gb40Var = g470.A.l;
            if (gb40Var.f == null) {
                qp40.a.execute(new o340(gb40Var, (byte) 8));
            }
            lng lngVarA = new o0n(gb40Var.f).a();
            ((Intent) lngVarA.c).setPackage(bv50.a(context));
            lngVarA.w(context, uri);
            return 5;
        }
        if (!((Boolean) qb40Var.c.a(xa40.t4)).booleanValue()) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(uri);
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return 9;
        }
        hb40 hb40Var = new hb40();
        hb40Var.d = new xd50(hb40Var, context, uri, (byte) 7);
        Activity activity = (Activity) context;
        if (hb40Var.b == null && (strA = bv50.a(activity)) != null) {
            yv7 yv7Var = new yv7(hb40Var);
            hb40Var.c = yv7Var;
            ew7.a(activity, strA, yv7Var);
        }
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static final boolean D(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView == null) {
            activity = null;
        } else {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if (activity == null) {
            return false;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
    }

    public static final void E(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    public static final String F(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return u(s(context));
    }

    public static final String G() {
        StringBuilder sbR = u.r(256, "Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sbR.append(ServerSentEventKt.SPACE);
            sbR.append(str);
        }
        sbR.append("; ");
        sbR.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sbR.append("; ");
            sbR.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sbR.append(" Build/");
                sbR.append(str3);
            }
        }
        sbR.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sbR.toString();
    }

    public static final String H() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        return str2.startsWith(str) ? str2 : d6e.o(str, ServerSentEventKt.SPACE, str2);
    }

    public static final HashMap I(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                HashSet hashSet = new HashSet();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (strOptString != null) {
                            hashSet.add(strOptString);
                        }
                    }
                    map.put(next, hashSet);
                }
            }
            return map;
        } catch (JSONException e) {
            g470.A.g.h("AdUtil.getMapOfFileNamesToKeysFromJsonString", e);
            return map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long J(View view) {
        float fMin = Float.MAX_VALUE;
        do {
            if (!(view instanceof View)) {
                break;
            }
            View view2 = (View) view;
            fMin = Math.min(fMin, view2.getAlpha());
            view = view2.getParent();
        } while (fMin > 0.0f);
        return Math.round((fMin >= 0.0f ? fMin : 0.0f) * 100.0f);
    }

    public static final lk40 a(Context context) {
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(null).newInstance(null);
            if (!(objNewInstance instanceof IBinder)) {
                zvz.T("Instantiated WorkManagerUtil not instance of IBinder.");
                return null;
            }
            IBinder iBinder = (IBinder) objNewInstance;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
            return iInterfaceQueryLocalInterface instanceof lk40 ? (lk40) iInterfaceQueryLocalInterface : new ij40(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil", (byte) 3);
        } catch (Exception e) {
            g470.A.g.h("Failed to instantiate WorkManagerUtil", e);
            return null;
        }
    }

    public static final boolean b(Context context, String str) {
        int i = rm40.a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return va30.a(context).a.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static final boolean c(Context context) {
        try {
            Boolean boolValueOf = cn3.p;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(szr.B() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE"));
                cn3.p = boolValueOf;
            }
            return boolValueOf.booleanValue();
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066 A[LOOP:1: B:20:0x005a->B:25:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0054, please report this as an issue */
    public static final boolean d(String str) {
        String str2;
        int i;
        if (mt60.c()) {
            qa40 qa40Var = xa40.Q4;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                String str3 = (String) qb40Var.c.a(xa40.S4);
                if (str3.isEmpty()) {
                    str2 = (String) qb40.d.c.a(xa40.R4);
                    if (str2.isEmpty()) {
                        return true;
                    }
                    for (String str4 : str2.split(";")) {
                        if (str4.equals(str)) {
                            return true;
                        }
                    }
                } else {
                    for (String str5 : str3.split(";")) {
                        if (!str5.equals(str)) {
                        }
                    }
                    str2 = (String) qb40.d.c.a(xa40.R4);
                    if (str2.isEmpty()) {
                        return true;
                    }
                    while (i < r2) {
                        if (str4.equals(str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean e(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th) {
            zvz.U("Error loading class.", th);
            g470.A.g.h("AdUtil.isLiteSdk", th);
            return false;
        }
    }

    public static final boolean f(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    return runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isScreenOn();
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean g(Context context) {
        try {
            Bundle bundleS = s(context);
            return TextUtils.isEmpty(u(bundleS)) && !TextUtils.isEmpty(bundleS.getString("com.google.android.gms.ads.INTEGRATION_MANAGER"));
        } catch (RemoteException unused) {
        }
    }

    public static final boolean h(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void i(View view, int i) {
        String strA;
        int i2;
        int iHeight;
        int iWidth;
        String str;
        fp50 fp50VarV;
        hp50 hp50VarN0;
        View childAt = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = childAt.getContext().getPackageName();
            if (childAt instanceof k950) {
                childAt = ((k950) childAt).getChildAt(0);
            }
            if (childAt instanceof lll) {
                strA = "NATIVE";
                i2 = 1;
            } else {
                strA = "UNKNOWN";
                i2 = 0;
            }
            if (childAt.getLocalVisibleRect(rect)) {
                iWidth = rect.width();
                iHeight = rect.height();
            } else {
                iHeight = 0;
                iWidth = 0;
            }
            m170 m170Var = g470.A.c;
            long J = J(childAt);
            childAt.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            String str2 = "none";
            if (!(childAt instanceof gt40) || (hp50VarN0 = ((gt40) childAt).n0()) == null) {
                str = "none";
            } else {
                str = hp50VarN0.b;
                childAt.setContentDescription(str + ServerSentEventKt.COLON + childAt.hashCode());
            }
            if ((childAt instanceof gt40) && (fp50VarV = ((gt40) childAt).V()) != null) {
                strA = fp50.a(fp50VarV.b);
                i2 = fp50VarV.e;
                str2 = fp50VarV.E;
            }
            Locale locale = Locale.US;
            zvz.V("<Ad hashCode=" + childAt.hashCode() + ", package=" + packageName + ", adNetCls=" + str2 + ", gwsQueryId=" + str + ", format=" + strA + ", impType=" + i2 + ", class=" + childAt.getClass().getName() + ", x=" + i3 + ", y=" + i4 + ", width=" + childAt.getWidth() + ", height=" + childAt.getHeight() + ", vWidth=" + iWidth + ", vHeight=" + iHeight + ", alpha=" + J + ", state=" + Integer.toString(i, 2) + ">");
        } catch (Exception e) {
            zvz.U("Failure getting view location.", e);
        }
    }

    public static final AlertDialog.Builder j(Context context) {
        o570 o570Var = g470.A.e;
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    public static final int k(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            zvz.W("Could not parse value:".concat(e.toString()));
            return 0;
        }
    }

    public static final HashMap l(Uri uri) {
        String encodedQuery;
        if (uri == null) {
            return null;
        }
        if (!((Boolean) qb40.d.c.a(xa40.p)).booleanValue()) {
            HashMap map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, uri.getQueryParameter(str));
                }
            }
            return map;
        }
        HashMap map2 = new HashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int i = 0;
            while (true) {
                int iIndexOf = encodedQuery.indexOf(38, i);
                int length = encodedQuery.length();
                if (iIndexOf != -1) {
                    length = iIndexOf;
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i);
                if (iIndexOf2 > length || iIndexOf2 == -1) {
                    iIndexOf2 = length;
                }
                map2.put(Uri.decode(encodedQuery.substring(i, iIndexOf2)), iIndexOf2 == length ? "" : Uri.decode(encodedQuery.substring(iIndexOf2 + 1, length)));
                if (iIndexOf == -1) {
                    break;
                }
                i = iIndexOf + 1;
            }
        }
        return map2;
    }

    public static final int[] m(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    public static final int[] n(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArr = (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        ua40 ua40Var = ua40.f;
        return new int[]{ua40Var.a.f(iArr[0], activity), ua40Var.a.f(iArr[1], activity)};
    }

    public static final boolean o(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z = g470.A.c.e || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || D(view);
        long J = J(view);
        if (view.getVisibility() == 0 && view.isShown() && ((powerManager == null || powerManager.isScreenOn()) && z)) {
            qa40 qa40Var = xa40.l1;
            qb40 qb40Var = qb40.d;
            wa40 wa40Var = qb40Var.c;
            wa40 wa40Var2 = qb40Var.c;
            if ((!((Boolean) wa40Var.a(qa40Var)).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect())) && (!((Boolean) wa40Var2.a(xa40.ja)).booleanValue() || J >= ((Integer) wa40Var2.a(xa40.la)).intValue())) {
                return true;
            }
        }
        return false;
    }

    public static final void p(Context context, Intent intent) {
        if (!((Boolean) qb40.d.c.a(xa40.Ga)).booleanValue()) {
            try {
                context.startActivity(intent);
                return;
            } catch (Throwable unused) {
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
        }
        try {
            try {
                context.startActivity(intent);
            } catch (Throwable unused2) {
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } catch (SecurityException e) {
            zvz.X("", e);
            g470.A.g.h("AdUtil.startActivityWithUnknownContext", e);
        }
    }

    public static final void q(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            E(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            zvz.R("Opening " + uri.toString() + " in a new browser.");
        } catch (ActivityNotFoundException e) {
            zvz.U("No browser is found.", e);
        }
    }

    public static final void r(Context context, Intent intent, pa50 pa50Var, String str) {
        qa40 qa40Var = xa40.Gc;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue() || !(context instanceof bu40)) {
            p(context, intent);
            return;
        }
        try {
            Uri data = intent.getData();
            if (data == null || data.toString() == null || !data.toString().matches((String) wa40Var2.a(xa40.Ic))) {
                p(context, intent);
                return;
            }
            ((bu40) context).a(intent);
            if (!((Boolean) wa40Var2.a(xa40.Hc)).booleanValue() || pa50Var == null) {
                return;
            }
            f000 f000VarA = pa50Var.a();
            f000VarA.B("action", "hila");
            if (str == null) {
                str = "";
            }
            f000VarA.B("gqi", str);
            ((pa50) f000VarA.d).b.execute(new oa50(f000VarA, (byte) 2));
        } catch (ActivityNotFoundException e) {
            e = e;
            zvz.U("Error occurred while starting activity for result", e);
            g470.A.g.h("AdUtil.startActivityForResult", e);
            p(context, intent);
        } catch (SecurityException e2) {
            e = e2;
            zvz.U("Error occurred while starting activity for result", e);
            g470.A.g.h("AdUtil.startActivityForResult", e);
            p(context, intent);
        } catch (Exception e3) {
            zvz.U("Error occurred while starting activity for result", e3);
            g470.A.g.h("AdUtil.startActivityForResult", e3);
            p(context, intent);
        }
    }

    public static Bundle s(Context context) {
        try {
            return va30.a(context).b(128, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            zvz.O("Error getting metadata", e);
            return null;
        }
    }

    public static int t(int i) {
        if (i >= 5000) {
            return i;
        }
        if (i <= 0) {
            return 60000;
        }
        zvz.W("HTTP timeout too low: " + i + " milliseconds. Reverting to default timeout: 60000 milliseconds.");
        return 60000;
    }

    public static String u(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "";
    }

    public static boolean v(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern patternCompile = (Pattern) atomicReference.get();
            if (patternCompile == null || !str2.equals(patternCompile.pattern())) {
                patternCompile = Pattern.compile(str2);
                atomicReference.set(patternCompile);
            }
            return patternCompile.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static final String w(Context context, String str) {
        Context contextCreatePackageContext;
        if (str == null) {
            return G();
        }
        String strG = null;
        try {
            i960 i960Var = i960.j;
            if (i960Var == null) {
                i960Var = new i960();
                i960.j = i960Var;
            }
            if (TextUtils.isEmpty(i960Var.c)) {
                AtomicBoolean atomicBoolean = p1f.a;
                try {
                    contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                } catch (PackageManager.NameNotFoundException unused) {
                    contextCreatePackageContext = null;
                }
                i960Var.c = (String) zs40.b(context, new y240(contextCreatePackageContext, context, false, (byte) 5));
            }
            strG = i960Var.c;
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(strG)) {
            strG = WebSettings.getDefaultUserAgent(context);
        }
        if (TextUtils.isEmpty(strG)) {
            strG = G();
        }
        String strO = d6e.o(strG, " (Mobile; ", str);
        try {
            if (va30.a(context).d()) {
                strO = strO.concat(";aia");
            }
        } catch (Exception e) {
            g470.A.g.h("AdUtil.getUserAgent", e);
        }
        return strO.concat(")");
    }

    public static ArrayList y() {
        qa40 qa40Var = xa40.a;
        ArrayList<String> arrayListB = qb40.d.a.b();
        ArrayList arrayList = new ArrayList();
        for (String str : arrayListB) {
            fe20 fe20VarE = fe20.e(new hz50(','));
            str.getClass();
            Iterator itD = ((zz50) fe20VarE.c).d(fe20VarE, str);
            while (true) {
                yz50 yz50Var = (yz50) itD;
                if (yz50Var.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf((String) yz50Var.next()));
                    } catch (NumberFormatException unused) {
                        zvz.N("Experiment ID is not a number");
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(Context context) {
        if (this.j) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        xa40.a(context);
        byte b = 2;
        if (!((Boolean) qb40.d.c.a(xa40.Fa)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new pu50(b), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new pu50(b), intentFilter, 4);
        }
        this.j = true;
    }

    public final void B(Context context) {
        if (this.i) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        xa40.a(context);
        byte b = 15;
        if (!((Boolean) qb40.d.c.a(xa40.Fa)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new fl1(this, b), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new fl1(this, b), intentFilter, 4);
        }
        this.i = true;
    }

    public final String x(Context context, String str) {
        if (((Boolean) qb40.d.c.a(xa40.Sa)).booleanValue()) {
            if (this.h != null) {
                return this.h;
            }
            this.h = w(context, str);
            return this.h;
        }
        synchronized (this.f) {
            try {
                String str2 = this.g;
                if (str2 != null) {
                    return str2;
                }
                String strW = w(context, str);
                this.g = strW;
                return strW;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Context context, String str, HttpURLConnection httpURLConnection, int i) {
        int iT = t(i);
        zvz.V("HTTP timeout: " + iT + " milliseconds.");
        httpURLConnection.setConnectTimeout(iT);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(iT);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", x(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }
}
