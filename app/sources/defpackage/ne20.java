package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.work.impl.WorkDatabase_Impl;
import com.alltrails.alltrails.R;
import com.facebook.FacebookException;
import com.facebook.login.LoginClient;
import com.facebook.login.WebViewLoginMethodHandler;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.zzb;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.data.SdkConfig;
import io.embrace.android.embracesdk.Embrace;
import io.embrace.android.embracesdk.spans.ErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ne20 implements oe20, h030, mj30, iys, oh40, zsk, c660, zt40, o7o, d550, a350, OnCompleteListener {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public ne20(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.c = byteArrayOutputStream;
                this.d = new DataOutputStream(byteArrayOutputStream);
                break;
            case 8:
                break;
            default:
                this.c = new TreeMap();
                this.d = new TreeMap();
                break;
        }
    }

    public static q6p l(u830 u830Var) {
        Object next;
        Long lP0;
        Iterator it = u830Var.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!c.t((String) next, "park_id:", false));
        String str = (String) next;
        if (str == null || (lP0 = StringsKt.p0(10, StringsKt.Y("park_id:", str))) == null) {
            return null;
        }
        return new q6p(lP0.longValue());
    }

    public static nn9 q(u830 u830Var) {
        int i = b930.a[u830Var.b.ordinal()];
        if (i == 1) {
            return kn9.a;
        }
        if (i == 2) {
            Object obj = u830Var.e.a.get("progress");
            return new in9((obj instanceof Integer ? ((Integer) obj).intValue() : 0) / 100.0f);
        }
        if (i == 3) {
            return fn9.a;
        }
        if (i != 4) {
            return i != 5 ? mn9.a : ln9.a;
        }
        return gn9.a;
    }

    public static String u(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        qr50 qr50Var = (qr50) this.c;
        ((xr50) obj).b((ur50) qr50Var.b, qr50Var.c, (Throwable) this.d);
    }

    @Override // defpackage.oe20
    public void b(String str, long j, long j2, ErrorCode errorCode, v7a v7aVar, Map map, List list) {
        str.getClass();
        map.getClass();
        list.getClass();
        if (((fvw) this.c).a()) {
            Embrace embrace = Embrace.INSTANCE;
            embrace.getClass();
            embrace.recordCompletedSpan(str, j, j2, errorCode, v7aVar, map, list);
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        switch (this.b) {
            case 13:
                ((up40) this.c).mo404a(obj);
                break;
            default:
                ((x550) this.d).m((View) this.c, (lg50) obj);
                break;
        }
    }

    @Override // defpackage.mj30
    public void d(ni30 ni30Var) {
        ni30Var.getClass();
        ti30 ti30Var = (ti30) this.d;
        if (ti30Var != null) {
            ti30Var.h(ni30Var);
        }
        this.d = null;
        si30.a.a(new SprigEvent(gl30.a[ni30Var.ordinal()] == 1 ? EventName.REPLAY_CAPTURE_COMPLETED : EventName.REPLAY_CAPTURE_STOPPED, new JSONObject(d6e.w("reason", ni30Var.name()))));
    }

    @Override // defpackage.o7o
    public /* synthetic */ void e() {
        try {
            ((zg50) this.c).i((rpi) this.d, true, new hey());
        } catch (RemoteException unused) {
        }
    }

    @Override // defpackage.oh40
    public gi40 f(b140 b140Var) {
        gi40 gi40VarJ = ((gi40) this.c).j();
        String str = (String) this.d;
        gi40VarJ.o(str, b140Var);
        ((HashMap) gi40VarJ.f).put(str, Boolean.TRUE);
        return gi40VarJ;
    }

    @Override // defpackage.h030
    public void h(Bundle bundle, FacebookException facebookException) {
        WebViewLoginMethodHandler webViewLoginMethodHandler = (WebViewLoginMethodHandler) this.c;
        LoginClient.Request request = (LoginClient.Request) this.d;
        request.getClass();
        webViewLoginMethodHandler.p(request, bundle, facebookException);
    }

    @Override // defpackage.mj30
    public ti30 i() {
        return (ti30) this.d;
    }

    public f930 j() {
        y830 y830Var = (y830) ((wvh) this.c).get();
        x930 x930VarE = y830Var.c.E();
        io6 io6Var = ((i930) y830Var.d).b;
        x930VarE.getClass();
        io6Var.getClass();
        ivt ivtVarA = ivt.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        ivtVarA.r0(1, "ParkDownloadContentWorker");
        ycd ycdVarG = p45.G(j740.v(new dbe(jq6.w((WorkDatabase_Impl) x930VarE.a, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, new w930(x930VarE, ivtVarA, (byte) 2)), (byte) 8)), io6Var);
        ycdVarG.getClass();
        return new f930(ycdVarG, this, (byte) 1);
    }

    public String k(eaz eazVar, String str) {
        eazVar.getClass();
        str.getClass();
        return d6e.o(eazVar.getId(), "_", str);
    }

    public v7a m(String str) {
        str.getClass();
        Embrace embrace = Embrace.INSTANCE;
        embrace.getClass();
        String str2 = (String) ((LinkedHashMap) this.d).get(str);
        if (str2 != null) {
            return embrace.getSpan(str2);
        }
        return null;
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        switch (this.b) {
            case 6:
                hpk hpkVar = new hpk(heyVar, (byte) 27);
                zzb zzbVar = (zzb) this.c;
                PendingIntent pendingIntent = (PendingIntent) this.d;
                cn1.y(pendingIntent, "PendingIntent must be specified.");
                z8x z8xVar = new z8x(hpkVar);
                d270 d270Var = (d270) ((mp50) mh1Var).getService();
                Parcel parcelE1 = d270Var.E1();
                rq40.b(parcelE1, zzbVar);
                rq40.b(parcelE1, pendingIntent);
                parcelE1.writeStrongBinder(z8xVar);
                d270Var.n3(70, parcelE1);
                break;
            default:
                ((zg50) mh1Var).g((rc2) this.c, (LocationRequest) this.d, heyVar);
                break;
        }
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        switch (this.b) {
            case 16:
                b750 b750Var = (b750) this.c;
                Map map = (Map) this.d;
                HashMap map2 = new HashMap();
                map2.put("messageType", "validatorHtmlLoaded");
                map2.put("id", (String) map.get("id"));
                b750Var.b.b(map2);
                break;
            default:
                sp40 sp40Var = (sp40) this.d;
                if (!z) {
                    StringBuilder sbM = yjx.m(i, "Ad Web View failed to load. Error code: ", ", Description: ", str, ", Failing URL: ");
                    sbM.append(str2);
                    sp40Var.b(new Exception(sbM.toString()));
                } else {
                    if (((Boolean) qb40.d.c.a(xa40.d2)).booleanValue()) {
                        n830.k(g470.A, (Bundle) this.c, fa50.RENDERING_WEBVIEW_LOAD_HTML_END.zza());
                    }
                    sp40Var.a(null);
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        mx60 mx60Var = (mx60) this.c;
        hey heyVar = (hey) this.d;
        synchronized (mx60Var.f) {
            mx60Var.e.remove(heyVar);
        }
    }

    public v7a p(String str, v7a v7aVar) {
        str.getClass();
        if (!((fvw) this.c).a()) {
            return null;
        }
        Embrace embrace = Embrace.INSTANCE;
        embrace.getClass();
        v7a v7aVarStartSpan = embrace.startSpan(str, v7aVar, null, nq2.NONE);
        ((LinkedHashMap) this.d).put(str, v7aVarStartSpan.f());
        return v7aVarStartSpan;
    }

    public String r() {
        Resources resources = (Resources) this.c;
        int identifier = resources.getIdentifier("google_app_id", "string", (String) this.d);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Override // defpackage.mj30
    public void record() {
        Integer maxMobileReplayDurationSeconds;
        ReplayRequest replayRequest = (ReplayRequest) this.c;
        SdkConfig.Companion.getClass();
        SdkConfig sdkConfig = SdkConfig.instance;
        if (sdkConfig == null || (maxMobileReplayDurationSeconds = sdkConfig.getMaxMobileReplayDurationSeconds()) == null || maxMobileReplayDurationSeconds.intValue() == 0) {
            return;
        }
        sg30 sg30Var = e3o.w;
        if (sg30Var == null) {
            Intrinsics.l("instance");
            throw null;
        }
        ti30 ti30VarE = sg30Var.e(replayRequest);
        this.d = ti30VarE;
        ti30VarE.d((replayRequest.getSeconds() * 1000) + 20000);
        ti30VarE.e();
        ti30VarE.b(new mng(this, (byte) 25));
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 13:
                ((tp40) this.d).mo425b();
                break;
            default:
                if (((Boolean) qb40.d.c.a(xa40.c5)).booleanValue()) {
                    g470.A.g.g("omid native display exp", th);
                }
                break;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        switch (this.b) {
            case 10:
                zi40 zi40Var = (zi40) this.c;
                try {
                    String canonicalName = ((yp) this.d).getClass().getCanonicalName();
                    int i = uc50Var.c;
                    String str = (String) uc50Var.d;
                    zvz.R(canonicalName + "failed to load mediation ad: ErrorCode = " + i + ". ErrorMessage = " + str + ". ErrorDomain = " + ((String) uc50Var.e));
                    zi40Var.E0(uc50Var.o());
                    zi40Var.B0(i, str);
                    zi40Var.y(i);
                } catch (RemoteException e) {
                    zvz.U("", e);
                    return;
                }
                break;
            default:
                zi40 zi40Var2 = (zi40) this.c;
                try {
                    String canonicalName2 = ((lj40) this.d).b.getClass().getCanonicalName();
                    int i2 = uc50Var.c;
                    String str2 = (String) uc50Var.d;
                    zvz.R(canonicalName2 + "failed to load mediation ad: ErrorCode = " + i2 + ". ErrorMessage = " + str2 + ". ErrorDomain = " + ((String) uc50Var.e));
                    zi40Var2.E0(uc50Var.o());
                    zi40Var2.B0(i2, str2);
                    zi40Var2.y(i2);
                } catch (RemoteException e2) {
                    zvz.U("", e2);
                }
                break;
        }
    }

    public void v(gi40 gi40Var, hys hysVar) {
        TreeMap treeMap = (TreeMap) this.d;
        mv60 mv60Var = new mv60(hysVar);
        TreeMap treeMap2 = (TreeMap) this.c;
        for (Integer num : treeMap2.keySet()) {
            ms30 ms30Var = (ms30) ((ms30) hysVar.d).clone();
            b140 b140VarA = ((t140) treeMap2.get(num)).a(gi40Var, Collections.singletonList(mv60Var));
            int iJ = b140VarA instanceof ow30 ? y450.j(((ow30) b140VarA).b.doubleValue()) : -1;
            if (iJ == 2 || iJ == -1) {
                hysVar.d = ms30Var;
            }
        }
        Iterator it = treeMap.keySet().iterator();
        while (it.hasNext()) {
            b140 b140VarA2 = ((t140) treeMap.get((Integer) it.next())).a(gi40Var, Collections.singletonList(mv60Var));
            if (b140VarA2 instanceof ow30) {
                y450.j(((ow30) b140VarA2).b.doubleValue());
            }
        }
    }

    public void w(or50 or50Var) {
        mh9 mh9Var = new mh9((qe50) this.c, (byte) 12);
        pp40 pp40Var = (pp40) this.d;
        lpi lpiVarB = pp40Var.b(mh9Var);
        lpiVarB.k(new d660(lpiVarB, new vp40((Object) or50Var, (byte) 7), (byte) 0), pp40Var);
    }

    public boolean x(int i) {
        return ((d470) this.c).a.get(i);
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) throws zzden {
        gh50 gh50Var = (gh50) this.c;
        Object obj = ((qg50) this.d).b;
        try {
            ((oq50) obj).b(z);
            if (((VersionInfoParcel) gh50Var.d).d < ((Integer) qb40.d.c.a(xa40.J0)).intValue()) {
                try {
                    ((oq50) obj).a.U();
                    return;
                } catch (Throwable th) {
                    throw new zzfaw(th);
                }
            } else {
                try {
                    ((oq50) obj).a.k1(new ngn(context));
                    return;
                } catch (Throwable th2) {
                    throw new zzfaw(th2);
                }
            }
        } catch (zzfaw e) {
            zvz.V("Cannot show interstitial.");
            throw new zzden(e.getCause());
        }
        zvz.V("Cannot show interstitial.");
        throw new zzden(e.getCause());
    }

    public /* synthetic */ ne20(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }

    public ne20(gv50 gv50Var) {
        this.b = (byte) 24;
        this.d = gv50Var;
    }

    public /* synthetic */ ne20(MediaCodec.CryptoInfo cryptoInfo) {
        this.b = (byte) 26;
        this.c = cryptoInfo;
        this.d = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public ne20(ReplayRequest replayRequest) {
        this.b = (byte) 3;
        this.c = replayRequest;
    }

    public ne20(g260 g260Var, int[] iArr) {
        this.b = (byte) 21;
        this.c = o160.t(g260Var);
        this.d = iArr;
    }

    public ne20(d470 d470Var, SparseArray sparseArray) {
        this.b = (byte) 28;
        this.c = d470Var;
        SparseBooleanArray sparseBooleanArray = d470Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iA = d470Var.a(i);
            gu60 gu60Var = (gu60) sparseArray.get(iA);
            gu60Var.getClass();
            sparseArray2.append(iA, gu60Var);
        }
        this.d = sparseArray2;
    }

    public /* synthetic */ ne20(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public ne20(Context context, String str) {
        this.b = (byte) 27;
        cn1.x(context);
        this.c = context.getResources();
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
        } else {
            this.d = u(context);
        }
    }

    public ne20(wvh wvhVar, ofy ofyVar) {
        this.b = (byte) 2;
        wvhVar.getClass();
        ofyVar.getClass();
        this.c = wvhVar;
        this.d = ofyVar;
    }

    public ne20(fvw fvwVar) {
        this.b = (byte) 0;
        this.c = fvwVar;
        this.d = new LinkedHashMap();
    }
}
