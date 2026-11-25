package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import defpackage.atk;
import defpackage.cn1;
import defpackage.d660;
import defpackage.g470;
import defpackage.gtk;
import defpackage.hb40;
import defpackage.hk40;
import defpackage.hys;
import defpackage.kp40;
import defpackage.lng;
import defpackage.m170;
import defpackage.o0n;
import defpackage.qb40;
import defpackage.xa40;
import defpackage.zi40;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbqv implements MediationInterstitialAdapter {
    public Activity a;
    public gtk b;
    public Uri c;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        zvz.R("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        zvz.R("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        zvz.R("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, gtk gtkVar, Bundle bundle, atk atkVar, Bundle bundle2) {
        this.b = gtkVar;
        if (gtkVar == null) {
            zvz.W("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            zvz.W("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((hys) this.b).u();
            return;
        }
        if (!hb40.a(context)) {
            zvz.W("Default browser does not support custom tabs. Bailing out.");
            ((hys) this.b).u();
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            zvz.W("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            ((hys) this.b).u();
            return;
        }
        this.a = (Activity) context;
        this.c = Uri.parse(string);
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdLoaded.");
        try {
            ((zi40) hysVar.c).B();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        lng lngVarA = new o0n().a();
        ((Intent) lngVarA.c).setData(this.c);
        m170.l.post(new d660(this, new AdOverlayInfoParcel(new zzc((Intent) lngVarA.c, null), null, new hk40(this), null, new VersionInfoParcel(0, 0, false), null, null, ""), false, (byte) 23));
        kp40 kp40Var = g470.A.g.l;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (kp40Var.a) {
            try {
                if (kp40Var.c == 3) {
                    if (kp40Var.b + ((Long) qb40.d.c.a(xa40.E5)).longValue() <= jCurrentTimeMillis) {
                        kp40Var.c = (byte) 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (kp40Var.a) {
            try {
                if (kp40Var.c != 2) {
                    return;
                }
                kp40Var.c = (byte) 3;
                if (kp40Var.c == 3) {
                    kp40Var.b = jCurrentTimeMillis2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
