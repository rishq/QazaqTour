package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.internal.ads.zzaud;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vf40 implements jf40 {
    public final v740 b;
    public final pa50 c;
    public final pk40 e;
    public final cf50 f;
    public final yw40 g;
    public uq30 h = null;
    public final pp40 i = qp40.g;
    public final g370 d = new g370(null);

    public vf40(v740 v740Var, pk40 pk40Var, cf50 cf50Var, pa50 pa50Var, yw40 yw40Var) {
        this.b = v740Var;
        this.e = pk40Var;
        this.f = cf50Var;
        this.c = pa50Var;
        this.g = yw40Var;
    }

    public static int a(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    public static Uri b(Context context, x340 x340Var, Uri uri, View view, Activity activity, eq50 eq50Var) {
        if (x340Var != null) {
            try {
                if (!((Boolean) qb40.a().a(xa40.Eb)).booleanValue() || eq50Var == null) {
                    if (x340Var.b(uri)) {
                        return x340Var.a(uri, context, view, activity);
                    }
                } else if (x340Var.b(uri)) {
                    return eq50Var.a(uri, context, view, activity);
                }
            } catch (zzaud unused) {
            } catch (Exception e) {
                g470.c().h("OpenGmsgHandler.maybeAddClickSignalsToUri", e);
            }
        }
        return uri;
    }

    public static Uri c(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException e) {
            zvz.U("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e);
            return uri;
        }
    }

    public final void d(Context context, String str, String str2) {
        this.f.a(str);
        pa50 pa50Var = this.c;
        if (pa50Var != null) {
            cg50.c4(context, pa50Var, this.f, str, "dialog_not_shown", l260.b(str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0114  */
    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0159  */
    /* JADX WARN: Code duplicated, block: B:50:0x0164  */
    public final void e(pq30 pq30Var, Map map, boolean z, String str, boolean z2, boolean z3) {
        Uri uriBuild;
        Intent intent;
        Intent intentJ;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoK;
        boolean z4 = true;
        g(true);
        gt40 gt40Var = (gt40) pq30Var;
        Context context = gt40Var.getContext();
        x340 x340VarU = gt40Var.U();
        View viewK = gt40Var.K();
        eq50 eq50VarQ0 = gt40Var.Q0();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        String str2 = (String) map.get("u");
        if (TextUtils.isEmpty(str2)) {
            intentJ = null;
        } else {
            Uri uriC = c(b(context, x340VarU, Uri.parse(str2), viewK, null, eq50VarQ0));
            boolean z5 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) qb40.a().a(xa40.r4)).booleanValue()) {
                    z4 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriC.getScheme())) {
                uriBuild = uriC.buildUpon().scheme("https").build();
            } else {
                uriBuild = "https".equalsIgnoreCase(uriC.getScheme()) ? uriC.buildUpon().scheme("http").build() : null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addFlags(268435456);
            intent2.setData(uriC);
            intent2.setAction("android.intent.action.VIEW");
            if (uriBuild == null) {
                intent = null;
            } else {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.addFlags(268435456);
                intent3.setData(uriBuild);
                intent3.setAction("android.intent.action.VIEW");
                intent = intent3;
            }
            if (z4) {
                g470.d();
                m170.E(context, intent2);
                g470.d();
                m170.E(context, intent);
            }
            ResolveInfo resolveInfoK2 = ha20.k(intent2, arrayList, context);
            if (resolveInfoK2 != null) {
                intentJ = ha20.j(intent2, resolveInfoK2);
            } else if (intent != null && (resolveInfoK = ha20.k(intent, new ArrayList(), context)) != null) {
                intentJ = ha20.j(intent2, resolveInfoK);
                if (ha20.k(intentJ, new ArrayList(), context) == null) {
                    if (!arrayList.isEmpty()) {
                        intentJ = intent2;
                    } else if (!z6) {
                        if (z5) {
                            intentJ = ha20.j(intent2, (ResolveInfo) arrayList.get(0));
                        } else {
                            intentJ = intent2;
                        }
                    } else if (z5) {
                        intentJ = ha20.j(intent2, (ResolveInfo) arrayList.get(0));
                    } else {
                        intentJ = intent2;
                    }
                }
            } else if (!arrayList.isEmpty()) {
                intentJ = intent2;
            } else if (!z6 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            int i2 = i + 1;
                            if (!it.hasNext()) {
                                i = i2;
                            } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                intentJ = ha20.j(intent2, resolveInfo);
                            }
                        }
                    } else if (z5) {
                        intentJ = ha20.j(intent2, (ResolveInfo) arrayList.get(0));
                    } else {
                        intentJ = intent2;
                    }
                }
            } else if (z5) {
                intentJ = ha20.j(intent2, (ResolveInfo) arrayList.get(0));
            } else {
                intentJ = intent2;
            }
        }
        if (!z || this.f == null || intentJ == null || !h(pq30Var, gt40Var.getContext(), intentJ.getData().toString(), str)) {
            try {
                ((gt40) pq30Var).W0(new zzc(intentJ, this.h), z2, z3, str);
            } catch (ActivityNotFoundException e) {
                zvz.W(e.getMessage());
            }
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        yw40 yw40Var;
        pq30 pq30Var = (pq30) obj;
        String str = (String) map.get("u");
        HashMap map2 = new HashMap();
        gt40 gt40Var = (gt40) pq30Var;
        if (gt40Var.V() != null) {
            map2 = gt40Var.V().w0;
        }
        String strD = ro40.d(str, gt40Var.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            zvz.W("Action missing from an open GMSG.");
            return;
        }
        v740 v740Var = this.b;
        if (v740Var != null && !v740Var.b()) {
            v740Var.a(strD);
            return;
        }
        lpi lpiVarA = (((Boolean) qb40.a().a(xa40.H9)).booleanValue() && (yw40Var = this.g) != null && yw40.b(strD)) ? yw40Var.a(strD, ua40.a()) : ha50.e(strD);
        opv opvVar = new opv();
        opvVar.c = map;
        opvVar.d = pq30Var;
        opvVar.b = str2;
        opvVar.e = this;
        ha50.l(lpiVarA, opvVar, this.i);
    }

    public final void g(boolean z) {
        pk40 pk40Var = this.e;
        if (pk40Var != null) {
            pk40Var.Y(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (((java.lang.Boolean) defpackage.qb40.a().a(defpackage.xa40.i8)).booleanValue() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c6, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) defpackage.qb40.a().a(defpackage.xa40.d8)).booleanValue() : ((java.lang.Boolean) defpackage.qb40.a().a(defpackage.xa40.c8)).booleanValue()) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.pq30 r9, android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf40.h(pq30, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    public final void i(int i) {
        pa50 pa50Var;
        String str;
        if (!((Boolean) qb40.a().a(xa40.u4)).booleanValue() || (pa50Var = this.c) == null) {
            return;
        }
        f000 f000VarA = pa50Var.a();
        f000VarA.B("action", "cct_action");
        switch (i) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        f000VarA.B("cct_open_status", str);
        f000VarA.Q();
    }
}
