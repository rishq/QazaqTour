package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public /* synthetic */ bk50(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.nm50
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 2:
                dq50 dq50Var = (dq50) this.b;
                ArrayList arrayList = dq50Var.g;
                k050 k050Var = (k050) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Bundle bundle = k050Var.b;
                    zzben zzbenVar = dq50Var.i;
                    if (zzbenVar != null && (i = zzbenVar.j) != 0) {
                        bundle.putBoolean("sccg_tap", zzbenVar.k);
                        bundle.putInt("sccg_dir", i);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[Catch: JSONException -> 0x0064, TryCatch #1 {JSONException -> 0x0064, blocks: (B:5:0x0014, B:7:0x001c, B:9:0x0024, B:15:0x0046, B:16:0x0051, B:18:0x0057), top: B:177:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[Catch: JSONException -> 0x0064, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0064, blocks: (B:5:0x0014, B:7:0x001c, B:9:0x0024, B:15:0x0046, B:16:0x0051, B:18:0x0057), top: B:177:0x0014 }] */
    @Override // defpackage.nm50
    public final void c(Object obj) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        int i;
        JSONObject jSONObject;
        zzben zzbenVar;
        String str;
        String str2;
        String str3;
        String str4;
        String className = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.d;
                zzr zzrVar = (zzr) this.c;
                k050 k050Var = (k050) obj;
                if (((Boolean) fc40.a.e()).booleanValue()) {
                    Bundle bundle = new Bundle();
                    m170 m170Var = g470.A.c;
                    try {
                        ActivityManager activityManager = (ActivityManager) ((Context) this.b).getSystemService(ggz.ACTIVITY);
                        if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && (componentName = runningTaskInfo.topActivity) != null) {
                            className = componentName.getClassName();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    bundle.putString(ggz.ACTIVITY, className);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("width", zzrVar.f);
                    bundle2.putInt("height", zzrVar.c);
                    bundle.putBundle(ContentDisposition.Parameters.Size, bundle2);
                    if (!arrayList.isEmpty()) {
                        bundle.putParcelableArray("parents", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    }
                    k050Var.a.putBundle("view_hierarchy", bundle);
                    return;
                }
                return;
            case 1:
                Bundle bundle3 = ((k050) obj).a;
                bundle3.putString("consent_string", (String) this.b);
                bundle3.putString("fc_consent", (String) this.c);
                Bundle bundle4 = (Bundle) this.d;
                if (bundle4 != null) {
                    bundle3.putBundle("iab_consent_info", bundle4);
                    return;
                }
                return;
            case 2:
                ArrayList<String> arrayList2 = ((dq50) this.b).g;
                k050 k050Var2 = (k050) obj;
                if (arrayList2 == null) {
                    return;
                }
                boolean zIsEmpty = arrayList2.isEmpty();
                Bundle bundle5 = k050Var2.a;
                if (zIsEmpty) {
                    bundle5.putInt("native_version", 0);
                    return;
                }
                bundle5.putInt("native_version", 3);
                bundle5.putStringArrayList("native_templates", arrayList2);
                bundle5.putStringArrayList("native_custom_templates", ((dq50) this.b).h);
                zzben zzbenVar2 = ((dq50) this.b).i;
                if (zzbenVar2 != null) {
                    if (zzbenVar2.b > 3) {
                        bundle5.putBoolean("enable_native_media_orientation", true);
                        int i3 = ((dq50) this.b).i.i;
                        if (i3 == 1) {
                            str3 = "any";
                        } else if (i3 == 2) {
                            str3 = "landscape";
                        } else if (i3 != 3) {
                            str3 = i3 != 4 ? "unknown" : "square";
                        } else {
                            str3 = "portrait";
                        }
                        if (!"unknown".equals(str3)) {
                            bundle5.putString("native_media_orientation", str3);
                        }
                    }
                    int i4 = ((dq50) this.b).i.d;
                    if (i4 == 0) {
                        str2 = "any";
                    } else if (i4 != 1) {
                        str2 = i4 != 2 ? "unknown" : "landscape";
                    } else {
                        str2 = "portrait";
                    }
                    if (!"unknown".equals(str2)) {
                        bundle5.putString("native_image_orientation", str2);
                    }
                    bundle5.putBoolean("native_multiple_images", ((dq50) this.b).i.e);
                    bundle5.putBoolean("use_custom_mute", ((dq50) this.b).i.h);
                    Bundle bundle6 = k050Var2.a;
                    zzben zzbenVar3 = ((dq50) this.b).i;
                    if (zzbenVar3 != null && zzbenVar3.j != 0) {
                        bundle6.putBoolean("sccg_tap", zzbenVar3.k);
                        bundle6.putInt("sccg_dir", zzbenVar3.j);
                    }
                }
                PackageInfo packageInfo = (PackageInfo) this.c;
                i2 = packageInfo != null ? packageInfo.versionCode : 0;
                mp60 mp60Var = (mp60) this.d;
                mp60Var.l();
                synchronized (mp60Var.a) {
                    i = mp60Var.r;
                    break;
                }
                if (i2 > i) {
                    mp60 mp60Var2 = (mp60) this.d;
                    mp60Var2.l();
                    synchronized (mp60Var2.a) {
                        try {
                            mp60Var2.t = new JSONObject();
                            SharedPreferences.Editor editor = mp60Var2.g;
                            if (editor != null) {
                                editor.remove("native_advanced_settings");
                                mp60Var2.g.apply();
                            }
                            mp60Var2.m();
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    mp60 mp60Var3 = (mp60) this.d;
                    mp60Var3.l();
                    synchronized (mp60Var3.a) {
                        try {
                            if (mp60Var3.r != i2) {
                                mp60Var3.r = i2;
                                SharedPreferences.Editor editor2 = mp60Var3.g;
                                if (editor2 != null) {
                                    editor2.putInt("version_code", i2);
                                    mp60Var3.g.apply();
                                }
                                mp60Var3.m();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                mp60 mp60Var4 = (mp60) this.d;
                mp60Var4.l();
                synchronized (mp60Var4.a) {
                    jSONObject = mp60Var4.t;
                    break;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(((dq50) this.b).f);
                className = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.toString() : null;
                if (!TextUtils.isEmpty(className)) {
                    bundle5.putString("native_advanced_settings", className);
                }
                int i5 = ((dq50) this.b).k;
                if (i5 > 1) {
                    bundle5.putInt("max_num_ads", i5);
                }
                zzbky zzbkyVar = ((dq50) this.b).b;
                if (zzbkyVar != null) {
                    if (TextUtils.isEmpty(zzbkyVar.d)) {
                        if (zzbkyVar.b >= 2) {
                            int i6 = zzbkyVar.e;
                            str = (i6 == 2 || i6 != 3) ? "l" : "p";
                        } else {
                            int i7 = zzbkyVar.c;
                            if (i7 == 1) {
                                str = "l";
                            } else if (i7 != 2) {
                                zvz.T("Instream ad video aspect ratio " + i7 + " is wrong.");
                                str = "l";
                            } else {
                                str = "p";
                            }
                        }
                        bundle5.putString("ia_var", str);
                    } else {
                        bundle5.putString("ad_tag", zzbkyVar.d);
                    }
                    bundle5.putBoolean("instr", true);
                }
                if (!((Boolean) qb40.d.c.a(xa40.xb)).booleanValue() || (zzbenVar = ((dq50) this.b).i) == null) {
                    return;
                }
                if (zzbenVar.g != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putBoolean("startMuted", ((dq50) this.b).i.g.b);
                    bundle7.putBoolean("clickToExpandRequested", ((dq50) this.b).i.g.d);
                    bundle7.putBoolean("customControlsRequested", ((dq50) this.b).i.g.c);
                    bundle5.putBundle(ContentType.Video.TYPE, bundle7);
                }
                bundle5.putBoolean("disable_image_loading", ((dq50) this.b).i.c);
                bundle5.putInt("preferred_ad_choices_position", ((dq50) this.b).i.f);
                return;
            default:
                edj edjVar = (edj) this.d;
                long j = edjVar.b;
                mw mwVar = (mw) this.b;
                try {
                    JSONObject jSONObjectH = al40.h("pii", (JSONObject) obj);
                    if (mwVar != null) {
                        String str5 = mwVar.a;
                        if (TextUtils.isEmpty(str5)) {
                            str4 = (String) this.c;
                            if (str4 != null) {
                                jSONObjectH.put("pdid", str4);
                                jSONObjectH.put("pdidtype", "ssaid");
                            }
                        } else {
                            jSONObjectH.put("rdid", str5);
                            jSONObjectH.put("is_lat", mwVar.b);
                            jSONObjectH.put("idtype", "adid");
                            String str6 = (String) edjVar.c;
                            if (str6 != null && j > 0) {
                                i2 = 1;
                            }
                            if (i2 != 0) {
                                jSONObjectH.put("paidv1_id_android_3p", str6);
                                jSONObjectH.put("paidv1_creation_time_android_3p", j);
                            }
                        }
                    } else {
                        str4 = (String) this.c;
                        if (str4 != null) {
                            jSONObjectH.put("pdid", str4);
                            jSONObjectH.put("pdidtype", "ssaid");
                        }
                    }
                    return;
                } catch (JSONException e) {
                    zvz.O("Failed putting Ad ID.", e);
                    return;
                }
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }

    private final /* synthetic */ void e(Object obj) {
    }
}
