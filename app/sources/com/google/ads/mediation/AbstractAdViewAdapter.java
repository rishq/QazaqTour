package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.zzben;
import defpackage.a840;
import defpackage.ac40;
import defpackage.ai20;
import defpackage.atk;
import defpackage.bh40;
import defpackage.bs50;
import defpackage.etk;
import defpackage.gtk;
import defpackage.hys;
import defpackage.i350;
import defpackage.itk;
import defpackage.ivf;
import defpackage.jll;
import defpackage.jyg;
import defpackage.kll;
import defpackage.lo;
import defpackage.lr50;
import defpackage.lyg;
import defpackage.mo;
import defpackage.mo40;
import defpackage.ne40;
import defpackage.ni50;
import defpackage.nj40;
import defpackage.no;
import defpackage.oe40;
import defpackage.qb40;
import defpackage.r560;
import defpackage.sp50;
import defpackage.to;
import defpackage.ua40;
import defpackage.ul40;
import defpackage.ve40;
import defpackage.wo;
import defpackage.xa40;
import defpackage.xg20;
import defpackage.xll;
import defpackage.xo;
import defpackage.z740;
import defpackage.zf50;
import defpackage.zvz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private mo adLoader;
    protected xo mAdView;
    protected jyg mInterstitialAd;

    public to buildAdRequest(Context context, atk atkVar, Bundle bundle, Bundle bundle2) {
        no noVar = new no((byte) 0);
        ni50 ni50Var = (ni50) noVar.c;
        Set setD = atkVar.d();
        if (setD != null) {
            Iterator it = setD.iterator();
            while (it.hasNext()) {
                ni50Var.a.add((String) it.next());
            }
        }
        if (atkVar.c()) {
            sp50 sp50Var = ua40.f.a;
            ni50Var.d.add(sp50.o(context));
        }
        if (atkVar.a() != -1) {
            ni50Var.h = atkVar.a() == 1 ? 1 : 0;
        }
        ni50Var.i = atkVar.b();
        noVar.g1(buildExtrasBundle(bundle, bundle2));
        return new to(noVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public jyg getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public zf50 getVideoController() {
        zf50 zf50Var;
        xo xoVar = this.mAdView;
        if (xoVar == null) {
            return null;
        }
        xg20 xg20Var = (xg20) xoVar.b.f;
        synchronized (xg20Var.a) {
            zf50Var = xg20Var.b;
        }
        return zf50Var;
    }

    public lo newAdLoader(Context context, String str) {
        return new lo(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043 A[Catch: RemoteException -> 0x0047, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0047, blocks: (B:10:0x003d, B:12:0x0043), top: B:24:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.btk, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        mo40 mo40Var;
        xo xoVar = this.mAdView;
        if (xoVar != null) {
            xa40.a(xoVar.getContext());
            if (((Boolean) ac40.c.e()).booleanValue()) {
                if (((Boolean) qb40.d.c.a(xa40.La)).booleanValue()) {
                    z740.b.execute(new i350(xoVar, (byte) 1));
                } else {
                    ivf ivfVar = xoVar.b;
                    ivfVar.getClass();
                    try {
                        mo40Var = (mo40) ivfVar.l;
                        if (mo40Var != null) {
                            mo40Var.x();
                        }
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                }
            } else {
                ivf ivfVar2 = xoVar.b;
                ivfVar2.getClass();
                mo40Var = (mo40) ivfVar2.l;
                if (mo40Var != null) {
                    mo40Var.x();
                }
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z) {
        jyg jygVar = this.mInterstitialAd;
        if (jygVar != null) {
            try {
                mo40 mo40Var = ((bh40) jygVar).b;
                if (mo40Var != null) {
                    mo40Var.z3(z);
                }
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.btk, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        xo xoVar = this.mAdView;
        if (xoVar != null) {
            xa40.a(xoVar.getContext());
            if (((Boolean) ac40.e.e()).booleanValue()) {
                if (((Boolean) qb40.d.c.a(xa40.Ma)).booleanValue()) {
                    z740.b.execute(new i350(xoVar, (byte) 2));
                    return;
                }
            }
            ivf ivfVar = xoVar.b;
            ivfVar.getClass();
            try {
                mo40 mo40Var = (mo40) ivfVar.l;
                if (mo40Var != null) {
                    mo40Var.M();
                }
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.btk, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        xo xoVar = this.mAdView;
        if (xoVar != null) {
            xa40.a(xoVar.getContext());
            if (((Boolean) ac40.f.e()).booleanValue()) {
                if (((Boolean) qb40.d.c.a(xa40.Ka)).booleanValue()) {
                    z740.b.execute(new i350(xoVar, (byte) 0));
                    return;
                }
            }
            ivf ivfVar = xoVar.b;
            ivfVar.getClass();
            try {
                mo40 mo40Var = (mo40) ivfVar.l;
                if (mo40Var != null) {
                    mo40Var.H();
                }
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, etk etkVar, Bundle bundle, wo woVar, atk atkVar, Bundle bundle2) {
        xo xoVar = new xo(context);
        this.mAdView = xoVar;
        xoVar.setAdSize(new wo(woVar.a, woVar.b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new a840(this, etkVar));
        this.mAdView.a(buildAdRequest(context, atkVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, gtk gtkVar, Bundle bundle, atk atkVar, Bundle bundle2) {
        jyg.a(context, getAdUnitId(bundle), buildAdRequest(context, atkVar, bundle2, bundle), new a(this, gtkVar));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, itk itkVar, Bundle bundle, xll xllVar, Bundle bundle2) {
        kll kllVar;
        jll jllVar;
        mo moVar;
        byte b = 2;
        lyg lygVar = new lyg(this, itkVar, b);
        lo loVarNewAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        loVarNewAdLoader.getClass();
        ul40 ul40Var = loVarNewAdLoader.b;
        try {
            ul40Var.V0(new r560(lygVar));
        } catch (RemoteException e) {
            zvz.X("Failed to set AdListener.", e);
        }
        nj40 nj40Var = (nj40) xllVar;
        nj40Var.getClass();
        Parcelable.Creator<zzben> creator = zzben.CREATOR;
        kll kllVar2 = new kll();
        zzben zzbenVar = nj40Var.d;
        if (zzbenVar == null) {
            kllVar = new kll(kllVar2);
        } else {
            int i = zzbenVar.b;
            if (i == 2) {
                kllVar2.e = zzbenVar.f;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        kllVar2.g = zzbenVar.h;
                        kllVar2.c = zzbenVar.i;
                    }
                }
                zzfx zzfxVar = zzbenVar.g;
                if (zzfxVar != null) {
                    kllVar2.f = new ai20(zzfxVar);
                }
                kllVar2.e = zzbenVar.f;
            }
            kllVar2.a = zzbenVar.c;
            kllVar2.b = zzbenVar.d;
            kllVar2.d = zzbenVar.e;
            kllVar = new kll(kllVar2);
        }
        try {
            ul40Var.m2(new zzben(kllVar));
        } catch (RemoteException e2) {
            zvz.X("Failed to specify native ad options", e2);
        }
        nj40 nj40Var2 = (nj40) xllVar;
        HashMap map = nj40Var2.g;
        ArrayList arrayList = nj40Var2.e;
        zzben zzbenVar2 = nj40Var2.d;
        Parcelable.Creator<zzben> creator2 = zzben.CREATOR;
        jll jllVar2 = new jll();
        jllVar2.a = false;
        jllVar2.b = 0;
        jllVar2.c = false;
        jllVar2.d = 1;
        jllVar2.f = false;
        jllVar2.g = false;
        jllVar2.h = 0;
        jllVar2.i = 1;
        if (zzbenVar2 == null) {
            jllVar = new jll(jllVar2);
        } else {
            int i2 = zzbenVar2.b;
            if (i2 == 2) {
                jllVar2.d = zzbenVar2.f;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        jllVar2.f = zzbenVar2.h;
                        jllVar2.b = zzbenVar2.i;
                        int i3 = zzbenVar2.j;
                        jllVar2.g = zzbenVar2.k;
                        jllVar2.h = i3;
                        int i4 = zzbenVar2.l;
                        if (i4 == 0) {
                            b = 1;
                        } else if (i4 == 2) {
                            b = 3;
                        } else if (i4 != 1) {
                            b = 1;
                        }
                        jllVar2.i = b;
                    }
                }
                zzfx zzfxVar2 = zzbenVar2.g;
                if (zzfxVar2 != null) {
                    jllVar2.e = new ai20(zzfxVar2);
                }
                jllVar2.d = zzbenVar2.f;
            }
            jllVar2.a = zzbenVar2.c;
            jllVar2.c = zzbenVar2.e;
            jllVar = new jll(jllVar2);
        }
        try {
            boolean z = jllVar.a;
            ai20 ai20Var = jllVar.e;
            ul40Var.m2(new zzben(4, z, -1, jllVar.c, jllVar.d, ai20Var != null ? new zzfx(ai20Var) : null, jllVar.f, jllVar.b, jllVar.h, jllVar.g, jllVar.i - 1));
        } catch (RemoteException e3) {
            zvz.X("Failed to specify native ad options", e3);
        }
        if (arrayList.contains("6")) {
            try {
                ul40Var.S3(new ve40(lygVar, (byte) 0));
            } catch (RemoteException e4) {
                zvz.X("Failed to add google native ad listener", e4);
            }
        }
        if (arrayList.contains("3")) {
            for (String str : map.keySet()) {
                lyg lygVar2 = true != ((Boolean) map.get(str)).booleanValue() ? null : lygVar;
                hys hysVar = new hys(lygVar, lygVar2);
                try {
                    ul40Var.h1(str, new oe40(hysVar), lygVar2 == null ? null : new ne40(hysVar));
                } catch (RemoteException e5) {
                    zvz.X("Failed to add custom template ad listener", e5);
                }
            }
        }
        Context context2 = loVarNewAdLoader.a;
        try {
            moVar = new mo(context2, ul40Var.c());
        } catch (RemoteException e6) {
            zvz.U("Failed to build AdLoader.", e6);
            moVar = new mo(context2, new lr50(new bs50()));
        }
        this.adLoader = moVar;
        moVar.a(buildAdRequest(context, xllVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        jyg jygVar = this.mInterstitialAd;
        if (jygVar != null) {
            jygVar.b(null);
        }
    }
}
