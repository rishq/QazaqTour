package defpackage;

import android.content.Intent;
import android.content.res.Resources;
import android.location.Address;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.media3.common.PlaybackException;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginFragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.wearable.internal.zzbu;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.common.location.BaseDeviceLocationProvider;
import com.mapbox.common.location.GetLocationCallback;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e30 implements b5o, ifw, uin, d72, g5y, wk6, dxx, wpi, vpi, x3o, bux, OnCompleteListener, rfq, Expected.Action {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e30(fz0 fz0Var, Object obj, long j) {
        this.b = (byte) 18;
        this.c = fz0Var;
        this.d = obj;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        return DefaultInAppMessageViewWrapper.m76addInAppMessageViewToViewGroup$lambda1((View) this.c, (DefaultInAppMessageViewWrapper) this.d, view, i530Var);
    }

    @Override // defpackage.rfq
    public void a(Bundle bundle) {
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.c;
        LoginClient.Request request = (LoginClient.Request) this.d;
        Parcelable.Creator<GetTokenLoginMethodHandler> creator = GetTokenLoginMethodHandler.CREATOR;
        request.getClass();
        ixe ixeVar = getTokenLoginMethodHandler.d;
        if (ixeVar != null) {
            ixeVar.d = null;
        }
        getTokenLoginMethodHandler.d = null;
        vwh vwhVar = getTokenLoginMethodHandler.e().f;
        if (vwhVar != null) {
            View view = ((LoginFragment) vwhVar.c).f;
            if (view == null) {
                Intrinsics.l("progressBar");
                throw null;
            }
            view.setVisibility(8);
        }
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = y9a.b;
            }
            Set<String> set = request.c;
            if (set == null) {
                set = jaa.b;
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (set.contains("openid") && (string == null || string.length() == 0)) {
                getTokenLoginMethodHandler.e().l();
                return;
            }
            if (stringArrayList.containsAll(set)) {
                String string2 = bundle.getString("com.facebook.platform.extra.USER_ID");
                if (string2 != null && string2.length() != 0) {
                    getTokenLoginMethodHandler.n(request, bundle);
                    return;
                }
                vwh vwhVar2 = getTokenLoginMethodHandler.e().f;
                if (vwhVar2 != null) {
                    View view2 = ((LoginFragment) vwhVar2.c).f;
                    if (view2 == null) {
                        Intrinsics.l("progressBar");
                        throw null;
                    }
                    view2.setVisibility(0);
                }
                String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                if (string3 != null) {
                    bb20.O(new tuc(bundle, getTokenLoginMethodHandler, request), string3);
                    return;
                } else {
                    k530.f("Required value was null.");
                    return;
                }
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                getTokenLoginMethodHandler.a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.c = hashSet;
        }
        getTokenLoginMethodHandler.e().l();
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 3:
                o84 o84Var = (o84) obj3;
                o84Var.b();
                ((ffg) obj2).a();
                return o84Var.w();
            default:
                return dl5.G(new z5e(obj2, (Object) ((sz3) obj3).c, 3000L, (byte) 0));
        }
    }

    @Override // defpackage.g5y
    public void b(t4y t4yVar, int i) {
        CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) this.c;
        List list = (List) this.d;
        s2l s2lVar = CommunityFeedPagesFragment.B;
        t4yVar.a(communityFeedPagesFragment.requireContext().getString(((CommunityTab) list.get(i)).a0()));
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        ta2 ta2Var = (ta2) this.c;
        String str = (String) this.d;
        ArrayList<igz> arrayListD = ta2Var.n.g.d();
        ArrayList arrayList = new ArrayList(arrayListD.size());
        for (igz igzVar : arrayListD) {
            if (igzVar.b.equals(str) && !igzVar.d.equalsIgnoreCase("default") && igzVar.e) {
                arrayList.add(c88.q(igzVar));
            }
        }
        qewVar.b(arrayList);
    }

    @Override // defpackage.bux
    public void d(kv2 kv2Var) {
        gr8 gr8Var = (gr8) this.c;
        cux cuxVar = (cux) this.d;
        g6e g6eVar = g6e.DEFAULT;
        if (cuxVar.c.a() && kv2Var.d) {
            g6eVar = g6e.YUV;
        }
        gbl gblVar = gr8Var.b;
        j6e.d((AtomicBoolean) gblVar.c, true);
        j6e.c((Thread) gblVar.e);
        if (((g6e) gblVar.m) != g6eVar) {
            gblVar.m = g6eVar;
            gblVar.p(gblVar.b);
        }
    }

    @Override // defpackage.wpi
    public void e(Object obj, i6d i6dVar) {
        gz0 gz0Var = (gz0) obj;
        gz0Var.z((zhq) this.d, new tb60(i6dVar, ((cl8) this.c).f));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        Address address;
        String adminArea;
        String subAdminArea;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                String str = (String) obj;
                if (((File) obj2).exists()) {
                    ihnVar.c(str);
                }
                ihnVar.a();
                return;
            case 24:
                lcw lcwVar = (lcw) obj2;
                gke gkeVar = (gke) obj;
                if (lcwVar == null) {
                    ihnVar.a();
                    return;
                }
                Resources resources = gkeVar.n;
                if (lcwVar.equals(lcw.Companion.getEMPTY())) {
                    subAdminArea = "";
                } else {
                    try {
                        List<Address> fromLocation = gkeVar.o.getFromLocation(lcwVar.getLatitude(), lcwVar.getLongitude(), 1);
                        if (fromLocation == null || (address = (Address) CollectionsKt.firstOrNull(fromLocation)) == null) {
                            subAdminArea = "";
                        } else {
                            if ("US".equalsIgnoreCase(address.getCountryCode())) {
                                adminArea = address.getAdminArea();
                                adminArea.getClass();
                            } else {
                                adminArea = address.getAdminArea();
                            }
                            if (mbj.h0(address.getLocality()) && mbj.h0(adminArea)) {
                                subAdminArea = bb20.K(resources, address.getLocality(), adminArea, address.getCountryCode());
                            } else if (mbj.h0(address.getFeatureName()) && (adminArea == null || adminArea.length() == 0)) {
                                subAdminArea = address.getFeatureName();
                            } else {
                                subAdminArea = (mbj.h0(address.getSubAdminArea()) && (adminArea == null || adminArea.length() == 0)) ? address.getSubAdminArea() : bb20.K(resources, address.getLocality(), adminArea, address.getCountryCode());
                            }
                            if (subAdminArea == null) {
                                subAdminArea = "";
                            }
                        }
                    } catch (IOException e) {
                        y.i("GeocodingWorker", "IO error geocoding location", e);
                    } catch (Exception e2) {
                        y.b("GeocodingWorker", "Error geocoding location", e2);
                    }
                }
                if (!subAdminArea.equals("")) {
                    ihnVar.c(subAdminArea);
                }
                ihnVar.a();
                return;
            default:
                laz lazVar = (laz) obj;
                rni rniVar = new rni((wni) obj2, ihnVar, (byte) 0);
                xni xniVar = yni.b;
                ofy ofyVar = lazVar.a;
                eaz eazVar = lazVar.b;
                ruw ruwVar = new ruw("ListSync", lazVar.c);
                lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("ListSync", ofyVar.o(), eazVar, ruwVar);
                try {
                    rniVar.invoke(lvwVar);
                    phd.k("ListSync", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("ListSync", ofyVar.o(), eazVar, lvwVar.c);
                    throw th;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public void g() {
        boolean z;
        boolean zA;
        xuc xucVar = (xuc) this.c;
        String str = (String) this.d;
        Set set = qp6.a;
        if (set.contains(us4.class)) {
            return;
        }
        byte b = 0;
        if (xucVar != null) {
            try {
                if (xucVar.g) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                qp6.a(us4.class, th);
            }
        } else {
            z = false;
        }
        y8c y8cVar = y8c.a;
        s620 s620Var = s620.a;
        if (set.contains(s620.class)) {
            zA = false;
        } else {
            try {
                s620.a.d();
                zA = s620.g.a();
            } catch (Throwable th2) {
                qp6.a(s620.class, th2);
                zA = false;
            }
        }
        if (z && zA) {
            us4 us4Var = us4.a;
            if (qp6.a.contains(us4Var)) {
                return;
            }
            try {
                if (us4.h) {
                    return;
                }
                us4.h = true;
                y8c.c().execute(new ts4(str, b));
                return;
            } catch (Throwable th3) {
                qp6.a(us4Var, th3);
                return;
            }
            qp6.a(us4.class, th);
        }
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        fz0 fz0Var = (fz0) this.c;
        switch (b) {
            case 13:
                ((gz0) obj).j(fz0Var, (pc2) obj2);
                break;
            case 14:
                ((gz0) obj).f(fz0Var, (f2l) obj2);
                break;
            case 15:
                ((gz0) obj).p(fz0Var, (PlaybackException) obj2);
                break;
            case 16:
                ((gz0) obj).q(fz0Var, (zh8) obj2);
                break;
            case 17:
                pi20 pi20Var = (pi20) obj2;
                ((gz0) obj).m(fz0Var, pi20Var);
                int i = pi20Var.a;
                break;
            case 18:
                ((gz0) obj).d(fz0Var, obj2);
                break;
            case 19:
                ((gz0) obj).c(fz0Var, (khq) obj2);
                break;
            default:
                ((gz0) obj).P(fz0Var, (lfz) obj2);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [ss5] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.google.android.gms.tasks.Task] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.net.HttpURLConnection] */
    @Override // defpackage.wk6
    public Object l(Task task) throws Throwable {
        Integer num;
        Throwable th;
        Integer numValueOf;
        switch (this.b) {
            case 8:
                return ((dr5) this.c).d(task, 0L, (HashMap) this.d);
            default:
                ?? r0 = (ss5) this.c;
                ?? r10 = (Task) this.d;
                boolean z = true;
                try {
                    try {
                        try {
                            if (!r10.isSuccessful()) {
                                throw new IOException(r10.getException());
                            }
                            try {
                                synchronized (r0) {
                                    r0.b = true;
                                }
                                r10 = (HttpURLConnection) r10.getResult();
                                try {
                                    int responseCode = r10.getResponseCode();
                                    numValueOf = Integer.valueOf(responseCode);
                                    if (responseCode == 200) {
                                        try {
                                            synchronized (r0) {
                                                r0.c = 8;
                                            }
                                            r0.n.d(yr5.f, 0);
                                            r0.j(r10).U();
                                        } catch (IOException e) {
                                            e = e;
                                            Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                            ss5.b(r10);
                                            synchronized (r0) {
                                                r0.b = false;
                                            }
                                            if (numValueOf != null && !ss5.d(numValueOf.intValue())) {
                                                z = false;
                                            }
                                            if (z) {
                                                r0.k(new Date(System.currentTimeMillis()));
                                            }
                                            if (!z || numValueOf.intValue() == 200) {
                                                r0.h();
                                            } else {
                                                String strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                                if (numValueOf.intValue() == 403) {
                                                    strF = ss5.f(r10.getErrorStream());
                                                }
                                                new FirebaseRemoteConfigServerException(numValueOf.intValue(), 0, strF);
                                            }
                                            return Tasks.d(null);
                                        }
                                    }
                                    ss5.b(r10);
                                    synchronized (r0) {
                                        r0.b = false;
                                    }
                                    boolean zD = ss5.d(responseCode);
                                    if (zD) {
                                        r0.k(new Date(System.currentTimeMillis()));
                                    }
                                    if (zD || responseCode == 200) {
                                        r0.h();
                                    } else {
                                        String strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                        if (responseCode == 403) {
                                            strF2 = ss5.f(r10.getErrorStream());
                                        }
                                        new FirebaseRemoteConfigServerException(responseCode, 0, strF2);
                                        r0.g();
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    numValueOf = null;
                                } catch (Throwable th2) {
                                    num = null;
                                    th = th2;
                                    ss5.b(r10);
                                    synchronized (r0) {
                                        r0.b = false;
                                    }
                                    if (num != null && !ss5.d(num.intValue())) {
                                        z = false;
                                    }
                                    if (z) {
                                        r0.k(new Date(System.currentTimeMillis()));
                                    }
                                    if (z || num.intValue() == 200) {
                                        r0.h();
                                    } else {
                                        String strF3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num);
                                        if (num.intValue() == 403) {
                                            strF3 = ss5.f(r10.getErrorStream());
                                        }
                                        new FirebaseRemoteConfigServerException(num.intValue(), 0, strF3);
                                        r0.g();
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                r10 = 0;
                                numValueOf = null;
                                Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                ss5.b(r10);
                                synchronized (r0) {
                                    r0.b = false;
                                    if (numValueOf != null) {
                                        z = false;
                                    }
                                    if (z) {
                                        r0.k(new Date(System.currentTimeMillis()));
                                    }
                                    if (z) {
                                    }
                                    r0.h();
                                    return Tasks.d(null);
                                }
                            }
                            return Tasks.d(null);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        num = null;
                        th = th4;
                        r10 = 0;
                    }
                } catch (IOException e4) {
                    e = e4;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 23:
                ((noa) obj2).a((Intent) obj);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                GoogleDeviceLocationProvider.getLastLocation$lambda$6((BaseDeviceLocationProvider.LocationCancelable) obj2, (GetLocationCallback) obj, task);
                break;
            default:
                xme xmeVar = (xme) obj2;
                kvw kvwVar = (kvw) obj;
                try {
                    ((g0r) xmeVar.b).k("FIREBASE_APP_INSTANCE_ID", (String) task.getResult());
                } catch (Exception e) {
                    tfj.k(kvwVar, "ConfigurePushMessages", "Error retrieving Firebase App Instance ID result", e, null, null, 24);
                }
                break;
        }
    }

    @Override // defpackage.dxx
    public void onRefresh() {
        ConnectionsFragment connectionsFragment = (ConnectionsFragment) this.c;
        u55 u55Var = (u55) this.d;
        vs5 vs5Var = ConnectionsFragment.r;
        knc kncVar = connectionsFragment.j;
        if (kncVar == null) {
            Intrinsics.l("connectionsRefreshTrigger");
            throw null;
        }
        kncVar.a.g(Boolean.TRUE);
        u55Var.t.setRefreshing(true);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        AllTrailsWearableListenerService allTrailsWearableListenerService = (AllTrailsWearableListenerService) this.c;
        zzbu zzbuVar = (zzbu) this.d;
        int i = AllTrailsWearableListenerService.r;
        exc.getClass();
        allTrailsWearableListenerService.q.remove(AllTrailsWearableListenerService.f(zzbuVar));
        y.b("WearableListenerService", "Failed to receive wear bug report", exc);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        nth nthVar = (nth) this.c;
        uex uexVar = (uex) this.d;
        nthVar.getClass();
        uexVar.getClass();
        ((None) obj).getClass();
        nthVar.j.add(uexVar.a);
    }

    public /* synthetic */ e30(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
