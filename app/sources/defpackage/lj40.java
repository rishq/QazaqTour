package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbkw;
import com.google.android.gms.internal.ads.zzbqr;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lj40 extends l540 implements wi40 {
    public final Object b;
    public hys c;
    public dn40 d;
    public h7g e;

    public lj40() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    public static final boolean e4(zzm zzmVar) {
        if (zzmVar.g) {
            return true;
        }
        sp50 sp50Var = ua40.f.a;
        return sp50.l();
    }

    public static final String f4(zzm zzmVar, String str) {
        String str2 = zzmVar.v;
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return str2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.wi40
    public final void A3(h7g h7gVar, ng40 ng40Var, ArrayList arrayList) throws RemoteException {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            k530.k();
            return;
        }
        u4u u4uVar = new u4u((byte) 15);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((zzbkw) it.next()).b;
            jo joVar = null;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        joVar = jo.BANNER;
                    }
                    break;
                case -1052618729:
                    if (str.equals("native")) {
                        joVar = jo.NATIVE;
                    }
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        joVar = jo.REWARDED;
                    }
                    break;
                case 604727084:
                    if (str.equals("interstitial")) {
                        joVar = jo.INTERSTITIAL;
                    }
                    break;
                case 1167692200:
                    if (str.equals("app_open")) {
                        joVar = jo.APP_OPEN_AD;
                    }
                    break;
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) qb40.d.c.a(xa40.wb)).booleanValue()) {
                            joVar = jo.APP_OPEN_AD;
                        }
                    }
                    break;
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        joVar = jo.REWARDED_INTERSTITIAL;
                    }
                    break;
            }
            if (joVar != null) {
                arrayList2.add(new hw5());
            }
        }
        ((yp) obj).initialize((Context) ngn.E3(h7gVar), u4uVar, arrayList2);
    }

    @Override // defpackage.wi40
    public final void B() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof btk) {
            try {
                ((btk) obj).onDestroy();
            } catch (Throwable th) {
                zvz.U("", th);
                k530.k();
            }
        }
    }

    @Override // defpackage.wi40
    public final void C3(h7g h7gVar) {
    }

    @Override // defpackage.wi40
    public final void D1(zzm zzmVar, String str) throws RemoteException {
        b4(zzmVar, str);
    }

    @Override // defpackage.wi40
    public final boolean F() {
        return false;
    }

    @Override // defpackage.wi40
    public final void H1(boolean z) {
        Object obj = this.b;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(z);
                return;
            } catch (Throwable th) {
                zvz.U("", th);
                return;
            }
        }
        zvz.R(AbstractAdViewAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
    }

    @Override // defpackage.wi40
    public final void K() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof btk) {
            try {
                ((btk) obj).onResume();
            } catch (Throwable th) {
                zvz.U("", th);
                k530.k();
            }
        }
    }

    @Override // defpackage.wi40
    public final void K0(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) throws RemoteException {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting rewarded ad from adapter.");
        try {
            hj40 hj40Var = new hj40(this, zi40Var, (byte) 1);
            d4(str, zzmVar, null);
            c4(zzmVar);
            e4(zzmVar);
            f4(zzmVar, str);
            ((yp) obj).loadRewardedAd(new jtk(), hj40Var);
        } catch (Exception e) {
            zvz.U("", e);
            si40.b(h7gVar, e, "adapter.loadRewardedAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final void P0(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) throws RemoteException {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting app open ad from adapter.");
        try {
            g620 g620Var = new g620(this, zi40Var, false, HttpConstants.CR);
            d4(str, zzmVar, null);
            c4(zzmVar);
            e4(zzmVar);
            f4(zzmVar, str);
            ((yp) obj).loadAppOpenAd(new ctk(), g620Var);
        } catch (Exception e) {
            zvz.U("", e);
            si40.b(h7gVar, e, "adapter.loadAppOpenAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final void U() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof MediationInterstitialAdapter) {
            zvz.R("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable th) {
                zvz.U("", th);
                k530.k();
                return;
            }
        }
        zvz.W(MediationInterstitialAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
    }

    @Override // defpackage.wi40
    public final boolean W() throws RemoteException {
        Object obj = this.b;
        if ((obj instanceof yp) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.d != null;
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
        return false;
    }

    @Override // defpackage.wi40
    public final bj40 Y() {
        return null;
    }

    @Override // defpackage.wi40
    public final ej40 a() {
        hys hysVar;
        rq30 rq30Var;
        if (!(this.b instanceof MediationNativeAdapter) || (hysVar = this.c) == null || (rq30Var = (rq30) hysVar.d) == null) {
            return null;
        }
        return new oj40(rq30Var);
    }

    @Override // defpackage.wi40
    public final void a0() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof yp) {
            zvz.T("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        dn40 vm40Var;
        vo30 vo30Var;
        zi40 xi40Var = null;
        zi40 xi40Var2 = null;
        zi40 xi40Var3 = null;
        zi40 xi40Var4 = null;
        ng40 mg40Var = null;
        zi40 xi40Var5 = null;
        vd40Var = null;
        vd40 vd40Var = null;
        zi40 xi40Var6 = null;
        dn40 vm40Var2 = null;
        zi40 xi40Var7 = null;
        zi40 xi40Var8 = null;
        zi40 xi40Var9 = null;
        switch (i) {
            case 1:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar = (zzr) m540.a(parcel, zzr.CREATOR);
                zzm zzmVar = (zzm) m540.a(parcel, zzm.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var = iInterfaceQueryLocalInterface instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface : new xi40(strongBinder);
                }
                m540.b(parcel);
                o1(h7gVarN3, zzrVar, zzmVar, string, null, xi40Var);
                parcel2.writeNoException();
                return true;
            case 2:
                h7g h7gVarR = r();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarR);
                return true;
            case 3:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar2 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var9 = iInterfaceQueryLocalInterface2 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface2 : new xi40(strongBinder2);
                }
                zi40 zi40Var = xi40Var9;
                m540.b(parcel);
                h2(h7gVarN4, zzmVar2, string2, null, zi40Var);
                parcel2.writeNoException();
                return true;
            case 4:
                U();
                parcel2.writeNoException();
                return true;
            case 5:
                B();
                parcel2.writeNoException();
                return true;
            case 6:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) m540.a(parcel, zzr.CREATOR);
                zzm zzmVar3 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var8 = iInterfaceQueryLocalInterface3 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface3 : new xi40(strongBinder3);
                }
                m540.b(parcel);
                o1(h7gVarN5, zzrVar2, zzmVar3, string3, string4, xi40Var8);
                parcel2.writeNoException();
                return true;
            case 7:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar4 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var7 = iInterfaceQueryLocalInterface4 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface4 : new xi40(strongBinder4);
                }
                zi40 zi40Var2 = xi40Var7;
                m540.b(parcel);
                h2(h7gVarN6, zzmVar4, string5, string6, zi40Var2);
                parcel2.writeNoException();
                return true;
            case 8:
                v2();
                parcel2.writeNoException();
                return true;
            case 9:
                K();
                parcel2.writeNoException();
                return true;
            case 10:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar5 = (zzm) m540.a(parcel, zzm.CREATOR);
                parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    vm40Var2 = iInterfaceQueryLocalInterface5 instanceof dn40 ? (dn40) iInterfaceQueryLocalInterface5 : new vm40(strongBinder5, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", (byte) 3);
                }
                String string7 = parcel.readString();
                m540.b(parcel);
                o2(h7gVarN7, zzmVar5, vm40Var2, string7);
                parcel2.writeNoException();
                return true;
            case 11:
                zzm zzmVar6 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string8 = parcel.readString();
                m540.b(parcel);
                b4(zzmVar6, string8);
                parcel2.writeNoException();
                return true;
            case 12:
                a0();
                throw null;
            case 13:
                boolean zW = W();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zW ? 1 : 0);
                return true;
            case 14:
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar7 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var6 = iInterfaceQueryLocalInterface6 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface6 : new xi40(strongBinder6);
                }
                zi40 zi40Var3 = xi40Var6;
                zzben zzbenVar = (zzben) m540.a(parcel, zzben.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                m540.b(parcel);
                j2(h7gVarN8, zzmVar7, string9, string10, zi40Var3, zzbenVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                ClassLoader classLoader3 = m540.a;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundle = new Bundle();
                parcel2.writeNoException();
                m540.d(parcel2, bundle);
                return true;
            case 18:
                Bundle bundle2 = new Bundle();
                parcel2.writeNoException();
                m540.d(parcel2, bundle2);
                return true;
            case 19:
                Bundle bundle3 = new Bundle();
                parcel2.writeNoException();
                m540.d(parcel2, bundle3);
                return true;
            case 20:
                zzm zzmVar8 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string11 = parcel.readString();
                parcel.readString();
                m540.b(parcel);
                b4(zzmVar8, string11);
                parcel2.writeNoException();
                return true;
            case 21:
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                C3(h7gVarN9);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader4 = m540.a;
                parcel2.writeInt(0);
                return true;
            case 23:
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    vm40Var = iInterfaceQueryLocalInterface7 instanceof dn40 ? (dn40) iInterfaceQueryLocalInterface7 : new vm40(strongBinder7, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", (byte) 3);
                } else {
                    vm40Var = null;
                }
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                m540.b(parcel);
                v0(h7gVarN10, vm40Var, arrayListCreateStringArrayList2);
                throw null;
            case 24:
                hys hysVar = this.c;
                if (hysVar != null && (vo30Var = (vo30) hysVar.e) != null) {
                    vd40Var = (vd40) vo30Var.c;
                }
                parcel2.writeNoException();
                m540.e(parcel2, vd40Var);
                return true;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                H1(zF);
                parcel2.writeNoException();
                return true;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zf50 zf50VarH = h();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarH);
                return true;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ej40 ej40VarA = a();
                parcel2.writeNoException();
                m540.e(parcel2, ej40VarA);
                return true;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar9 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string12 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var5 = iInterfaceQueryLocalInterface8 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface8 : new xi40(strongBinder8);
                }
                m540.b(parcel);
                K0(h7gVarN11, zzmVar9, string12, xi40Var5);
                parcel2.writeNoException();
                return true;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            default:
                return false;
            case 30:
                h7g h7gVarN12 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                t0(h7gVarN12);
                throw null;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                h7g h7gVarN13 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
                    mg40Var = iInterfaceQueryLocalInterface9 instanceof ng40 ? (ng40) iInterfaceQueryLocalInterface9 : new mg40(strongBinder9, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback", (byte) 3);
                }
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbkw.CREATOR);
                m540.b(parcel);
                A3(h7gVarN13, mg40Var, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                h7g h7gVarN14 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar10 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string13 = parcel.readString();
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var4 = iInterfaceQueryLocalInterface10 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface10 : new xi40(strongBinder10);
                }
                m540.b(parcel);
                f2(h7gVarN14, zzmVar10, string13, xi40Var4);
                parcel2.writeNoException();
                return true;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                m();
                parcel2.writeNoException();
                ClassLoader classLoader5 = m540.a;
                parcel2.writeInt(0);
                return true;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                o();
                parcel2.writeNoException();
                ClassLoader classLoader6 = m540.a;
                parcel2.writeInt(0);
                return true;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                h7g h7gVarN15 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) m540.a(parcel, zzr.CREATOR);
                zzm zzmVar11 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var3 = iInterfaceQueryLocalInterface11 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface11 : new xi40(strongBinder11);
                }
                m540.b(parcel);
                e3(h7gVarN15, zzrVar3, zzmVar11, string14, string15, xi40Var3);
                parcel2.writeNoException();
                return true;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                parcel2.writeNoException();
                ClassLoader classLoader7 = m540.a;
                parcel2.writeStrongBinder(null);
                return true;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                h7g h7gVarN16 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                k1(h7gVarN16);
                parcel2.writeNoException();
                return true;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                h7g h7gVarN17 = ngn.n3(parcel.readStrongBinder());
                zzm zzmVar12 = (zzm) m540.a(parcel, zzm.CREATOR);
                String string16 = parcel.readString();
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    xi40Var2 = iInterfaceQueryLocalInterface12 instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface12 : new xi40(strongBinder12);
                }
                m540.b(parcel);
                P0(h7gVarN17, zzmVar12, string16, xi40Var2);
                parcel2.writeNoException();
                return true;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                h7g h7gVarN18 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                c1(h7gVarN18);
                throw null;
        }
    }

    public final void b4(zzm zzmVar, String str) throws RemoteException {
        Object obj = this.b;
        if (obj instanceof yp) {
            K0(this.e, zzmVar, str, new mj40((yp) obj, this.d));
            return;
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
    }

    @Override // defpackage.wi40
    public final void c1(h7g h7gVar) throws RemoteException {
        Object obj = this.b;
        if (obj instanceof yp) {
            zvz.R("Show app open ad from adapter.");
            zvz.T("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    public final void c4(zzm zzmVar) {
        if (zzmVar.n.getBundle(this.b.getClass().getName()) != null) {
            return;
        }
        new Bundle();
    }

    public final Bundle d4(String str, zzm zzmVar, String str2) throws RemoteException {
        zvz.R("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.b instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzmVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzmVar.h);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th) {
            zvz.U("", th);
            k530.k();
            return null;
        }
    }

    @Override // defpackage.wi40
    public final void e3(h7g h7gVar, zzr zzrVar, zzm zzmVar, String str, String str2, zi40 zi40Var) throws RemoteException {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting interscroller ad from adapter.");
        try {
            yp ypVar = (yp) obj;
            ne20 ne20Var = new ne20(zi40Var, ypVar, (byte) 10);
            d4(str, zzmVar, str2);
            c4(zzmVar);
            e4(zzmVar);
            f4(zzmVar, str);
            int i = zzrVar.f;
            int i2 = zzrVar.c;
            wo woVar = new wo(i, i2);
            woVar.f = true;
            woVar.g = i2;
            ne20Var.t(new uc50(7, ypVar.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", (uc50) null));
        } catch (Exception e) {
            zvz.U("", e);
            si40.b(h7gVar, e, "adapter.loadInterscrollerAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final void f2(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) throws RemoteException {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting rewarded interstitial ad from adapter.");
        try {
            hj40 hj40Var = new hj40(this, zi40Var, (byte) 1);
            d4(str, zzmVar, null);
            c4(zzmVar);
            e4(zzmVar);
            f4(zzmVar, str);
            ((yp) obj).loadRewardedInterstitialAd(new jtk(), hj40Var);
        } catch (Exception e) {
            si40.b(h7gVar, e, "adapter.loadRewardedInterstitialAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final zf50 h() {
        Object obj = this.b;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable th) {
                zvz.U("", th);
            }
        }
        return null;
    }

    @Override // defpackage.wi40
    public final void h2(h7g h7gVar, zzm zzmVar, String str, String str2, zi40 zi40Var) throws RemoteException {
        Object obj = this.b;
        boolean z = obj instanceof MediationInterstitialAdapter;
        if (!z && !(obj instanceof yp)) {
            zvz.W(MediationInterstitialAdapter.class.getCanonicalName() + " or " + yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting interstitial ad from adapter.");
        if (!z) {
            if (obj instanceof yp) {
                try {
                    hj40 hj40Var = new hj40(this, zi40Var, (byte) 0);
                    d4(str, zzmVar, str2);
                    c4(zzmVar);
                    e4(zzmVar);
                    f4(zzmVar, str);
                    ((yp) obj).loadInterstitialAd(new ftk(), hj40Var);
                    return;
                } catch (Throwable th) {
                    zvz.U("", th);
                    si40.b(h7gVar, th, "adapter.loadInterstitialAd");
                    k530.k();
                    return;
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
            List list = zzmVar.f;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = zzmVar.c;
            if (j != -1) {
                new Date(j);
            }
            boolean zE4 = e4(zzmVar);
            int i = zzmVar.h;
            boolean z2 = zzmVar.s;
            f4(zzmVar, str);
            mediationInterstitialAdapter.requestInterstitialAd((Context) ngn.E3(h7gVar), new hys(zi40Var), d4(str, zzmVar, str2), new ad3(hashSet, zE4, i, z2), zzmVar.n.getBundle(mediationInterstitialAdapter.getClass().getName()));
        } catch (Throwable th2) {
            zvz.U("", th2);
            si40.b(h7gVar, th2, "adapter.requestInterstitialAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final cj40 i0() {
        return null;
    }

    @Override // defpackage.wi40
    public final aj40 j() {
        return null;
    }

    @Override // defpackage.wi40
    public final void j2(h7g h7gVar, zzm zzmVar, String str, String str2, zi40 zi40Var, zzben zzbenVar, ArrayList arrayList) throws RemoteException {
        Object obj = this.b;
        boolean z = obj instanceof MediationNativeAdapter;
        if (!z && !(obj instanceof yp)) {
            zvz.W(MediationNativeAdapter.class.getCanonicalName() + " or " + yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting native ad from adapter.");
        if (z) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list = zzmVar.f;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j = zzmVar.c;
                if (j != -1) {
                    new Date(j);
                }
                boolean zE4 = e4(zzmVar);
                int i = zzmVar.h;
                boolean z2 = zzmVar.s;
                f4(zzmVar, str);
                nj40 nj40Var = new nj40(hashSet, zE4, i, zzbenVar, arrayList, z2);
                Bundle bundle = zzmVar.n.getBundle(mediationNativeAdapter.getClass().getName());
                this.c = new hys(zi40Var);
                mediationNativeAdapter.requestNativeAd((Context) ngn.E3(h7gVar), this.c, d4(str, zzmVar, str2), nj40Var, bundle);
                return;
            } catch (Throwable th) {
                zvz.U("", th);
                si40.b(h7gVar, th, "adapter.requestNativeAd");
                k530.k();
                return;
            }
        }
        if (obj instanceof yp) {
            try {
                gj40 gj40Var = new gj40(this, zi40Var, (byte) 1);
                d4(str, zzmVar, str2);
                c4(zzmVar);
                e4(zzmVar);
                f4(zzmVar, str);
                ((yp) obj).loadNativeAdMapper(new htk(), gj40Var);
            } catch (Throwable th2) {
                zvz.U("", th2);
                si40.b(h7gVar, th2, "adapter.loadNativeAdMapper");
                String message = th2.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                    k530.k();
                    return;
                }
                try {
                    ne20 ne20Var = new ne20(this, zi40Var, false, (byte) 11);
                    d4(str, zzmVar, str2);
                    c4(zzmVar);
                    e4(zzmVar);
                    f4(zzmVar, str);
                    ((yp) obj).loadNativeAd(new htk(), ne20Var);
                } catch (Throwable th3) {
                    zvz.U("", th3);
                    si40.b(h7gVar, th3, "adapter.loadNativeAd");
                    k530.k();
                }
            }
        }
    }

    @Override // defpackage.wi40
    public final void k1(h7g h7gVar) throws RemoteException {
        Object obj = this.b;
        if ((obj instanceof yp) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                U();
                return;
            }
            zvz.R("Show interstitial ad from adapter.");
            zvz.T("Can not show null mediation interstitial ad.");
            k530.k();
            return;
        }
        zvz.W(MediationInterstitialAdapter.class.getCanonicalName() + " or " + yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
    }

    @Override // defpackage.wi40
    public final zzbqr m() {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            return null;
        }
        ((yp) obj).getVersionInfo();
        Parcelable.Creator<zzbqr> creator = zzbqr.CREATOR;
        throw null;
    }

    @Override // defpackage.wi40
    public final zzbqr o() {
        Object obj = this.b;
        if (!(obj instanceof yp)) {
            return null;
        }
        ((yp) obj).getSDKVersionInfo();
        Parcelable.Creator<zzbqr> creator = zzbqr.CREATOR;
        throw null;
    }

    @Override // defpackage.wi40
    public final void o1(h7g h7gVar, zzr zzrVar, zzm zzmVar, String str, String str2, zi40 zi40Var) throws RemoteException {
        wo woVar;
        Object obj = this.b;
        boolean z = obj instanceof MediationBannerAdapter;
        if (!z && !(obj instanceof yp)) {
            zvz.W(MediationBannerAdapter.class.getCanonicalName() + " or " + yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            k530.k();
            return;
        }
        zvz.R("Requesting banner ad from adapter.");
        boolean z2 = zzrVar.o;
        int i = zzrVar.c;
        int i2 = zzrVar.f;
        if (z2) {
            wo woVar2 = new wo(i2, i);
            woVar2.d = true;
            woVar2.e = i;
            woVar = woVar2;
        } else {
            woVar = new wo(i2, i, zzrVar.b);
        }
        if (!z) {
            if (obj instanceof yp) {
                try {
                    gj40 gj40Var = new gj40(this, zi40Var, (byte) 0);
                    d4(str, zzmVar, str2);
                    c4(zzmVar);
                    e4(zzmVar);
                    f4(zzmVar, str);
                    ((yp) obj).loadBannerAd(new dtk(), gj40Var);
                    return;
                } catch (Throwable th) {
                    zvz.U("", th);
                    si40.b(h7gVar, th, "adapter.loadBannerAd");
                    k530.k();
                    return;
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
            List list = zzmVar.f;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = zzmVar.c;
            if (j != -1) {
                new Date(j);
            }
            boolean zE4 = e4(zzmVar);
            int i3 = zzmVar.h;
            boolean z3 = zzmVar.s;
            f4(zzmVar, str);
            mediationBannerAdapter.requestBannerAd((Context) ngn.E3(h7gVar), new hys(zi40Var), d4(str, zzmVar, str2), woVar, new ad3(hashSet, zE4, i3, z3), zzmVar.n.getBundle(mediationBannerAdapter.getClass().getName()));
        } catch (Throwable th2) {
            zvz.U("", th2);
            si40.b(h7gVar, th2, "adapter.requestBannerAd");
            k530.k();
        }
    }

    @Override // defpackage.wi40
    public final void o2(h7g h7gVar, zzm zzmVar, dn40 dn40Var, String str) throws RemoteException {
        Object obj = this.b;
        if ((obj instanceof yp) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.e = h7gVar;
            this.d = dn40Var;
            dn40Var.g1(new ngn(obj));
            return;
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
    }

    @Override // defpackage.wi40
    public final h7g r() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new ngn(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th) {
                zvz.U("", th);
                k530.k();
                return null;
            }
        }
        if (obj instanceof yp) {
            return new ngn(null);
        }
        zvz.W(MediationBannerAdapter.class.getCanonicalName() + " or " + yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        k530.k();
        return null;
    }

    @Override // defpackage.wi40
    public final void t0(h7g h7gVar) throws RemoteException {
        Object obj = this.b;
        if (obj instanceof yp) {
            zvz.R("Show rewarded ad from adapter.");
            zvz.T("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        zvz.W(yp.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // defpackage.wi40
    public final void v0(h7g h7gVar, dn40 dn40Var, List list) throws RemoteException {
        zvz.W("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // defpackage.wi40
    public final void v2() throws RemoteException {
        Object obj = this.b;
        if (obj instanceof btk) {
            try {
                ((btk) obj).onPause();
            } catch (Throwable th) {
                zvz.U("", th);
                k530.k();
            }
        }
    }

    public lj40(yp ypVar) {
        this();
        this.b = ypVar;
    }

    public lj40(btk btkVar) {
        this();
        this.b = btkVar;
    }
}
