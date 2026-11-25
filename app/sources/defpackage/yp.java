package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yp {
    public abstract kf20 getSDKVersionInfo();

    public abstract kf20 getVersionInfo();

    public abstract void initialize(Context context, glg glgVar, List<hw5> list);

    public void loadAppOpenAd(ctk ctkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support app open ads."), "com.google.android.gms.ads", (uc50) null));
    }

    public void loadBannerAd(dtk dtkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support banner ads."), "com.google.android.gms.ads", (uc50) null));
    }

    public void loadInterstitialAd(ftk ftkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support interstitial ads."), "com.google.android.gms.ads", (uc50) null));
    }

    @Deprecated
    public void loadNativeAd(htk htkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support native ads."), "com.google.android.gms.ads", (uc50) null));
    }

    public void loadNativeAdMapper(htk htkVar, zsk zskVar) throws RemoteException {
        throw new RemoteException("Method is not found");
    }

    public void loadRewardedAd(jtk jtkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support rewarded ads."), "com.google.android.gms.ads", (uc50) null));
    }

    public void loadRewardedInterstitialAd(jtk jtkVar, zsk zskVar) {
        zskVar.t(new uc50(7, getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), "com.google.android.gms.ads", (uc50) null));
    }
}
