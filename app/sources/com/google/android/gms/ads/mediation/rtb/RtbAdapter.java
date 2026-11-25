package com.google.android.gms.ads.mediation.rtb;

import android.os.RemoteException;
import defpackage.ctk;
import defpackage.dtk;
import defpackage.fbw;
import defpackage.ftk;
import defpackage.htk;
import defpackage.jtk;
import defpackage.mdu;
import defpackage.yp;
import defpackage.zsk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RtbAdapter extends yp {
    public abstract void collectSignals(mdu mduVar, fbw fbwVar);

    public void loadRtbAppOpenAd(ctk ctkVar, zsk zskVar) {
        loadAppOpenAd(ctkVar, zskVar);
    }

    public void loadRtbBannerAd(dtk dtkVar, zsk zskVar) {
        loadBannerAd(dtkVar, zskVar);
    }

    public void loadRtbInterstitialAd(ftk ftkVar, zsk zskVar) {
        loadInterstitialAd(ftkVar, zskVar);
    }

    @Deprecated
    public void loadRtbNativeAd(htk htkVar, zsk zskVar) {
        loadNativeAd(htkVar, zskVar);
    }

    public void loadRtbNativeAdMapper(htk htkVar, zsk zskVar) throws RemoteException {
        loadNativeAdMapper(htkVar, zskVar);
    }

    public void loadRtbRewardedAd(jtk jtkVar, zsk zskVar) {
        loadRewardedAd(jtkVar, zskVar);
    }

    public void loadRtbRewardedInterstitialAd(jtk jtkVar, zsk zskVar) {
        loadRewardedInterstitialAd(jtkVar, zskVar);
    }
}
