package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wn40 extends l540 implements mo40 {
    public wn40() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        eg40 gf40Var = null;
        zz40 jz40Var = null;
        di40 wg40Var = null;
        na50 r950Var = null;
        u640 s640Var = null;
        tm40 tm40Var = null;
        vy40 vy40Var = null;
        ue40 jd40Var = null;
        eb40 eb40Var = null;
        uw40 zv40Var = null;
        switch (i) {
            case 1:
                h7g h7gVarR = r();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarR);
                return true;
            case 2:
                x();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zK0 = k0();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zK0 ? 1 : 0);
                return true;
            case 4:
                zzm zzmVar = (zzm) m540.a(parcel, zzm.CREATOR);
                m540.b(parcel);
                boolean zG1 = G1(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(zG1 ? 1 : 0);
                return true;
            case 5:
                M();
                parcel2.writeNoException();
                return true;
            case 6:
                H();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    gf40Var = iInterfaceQueryLocalInterface instanceof eg40 ? (eg40) iInterfaceQueryLocalInterface : new gf40(strongBinder);
                }
                m540.b(parcel);
                E2(gf40Var);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zv40Var = iInterfaceQueryLocalInterface2 instanceof uw40 ? (uw40) iInterfaceQueryLocalInterface2 : new zv40(strongBinder2);
                }
                m540.b(parcel);
                T0(zv40Var);
                parcel2.writeNoException();
                return true;
            case 9:
                N0();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                o0();
                parcel2.writeNoException();
                return true;
            case 12:
                zzr zzrVarF = f();
                parcel2.writeNoException();
                m540.d(parcel2, zzrVarF);
                return true;
            case 13:
                zzr zzrVar = (zzr) m540.a(parcel, zzr.CREATOR);
                m540.b(parcel);
                a1(zzrVar);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
                }
                m540.b(parcel);
                F();
                parcel2.writeNoException();
                return true;
            case 15:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
                }
                parcel.readString();
                m540.b(parcel);
                m0();
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            default:
                return false;
            case 18:
                String strA = A();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 19:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
                    eb40Var = iInterfaceQueryLocalInterface3 instanceof eb40 ? (eb40) iInterfaceQueryLocalInterface3 : new eb40(strongBinder5, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener", (byte) 3);
                }
                m540.b(parcel);
                C1(eb40Var);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    jd40Var = iInterfaceQueryLocalInterface4 instanceof ue40 ? (ue40) iInterfaceQueryLocalInterface4 : new jd40(strongBinder6, "com.google.android.gms.ads.internal.client.IAdClickListener", (byte) 3);
                }
                m540.b(parcel);
                s3(jd40Var);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    vy40Var = iInterfaceQueryLocalInterface5 instanceof vy40 ? (vy40) iInterfaceQueryLocalInterface5 : new vy40(strongBinder7);
                }
                m540.b(parcel);
                B2(vy40Var);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                W3(zF);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zA2 = a2();
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(zA2 ? 1 : 0);
                return true;
            case 24:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    tm40Var = iInterfaceQueryLocalInterface6 instanceof tm40 ? (tm40) iInterfaceQueryLocalInterface6 : new tm40(strongBinder8);
                }
                m540.b(parcel);
                g2(tm40Var);
                parcel2.writeNoException();
                return true;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                parcel.readString();
                m540.b(parcel);
                h0();
                parcel2.writeNoException();
                return true;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zf50 zf50VarM = m();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarM);
                return true;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                zzfx zzfxVar = (zzfx) m540.a(parcel, zzfx.CREATOR);
                m540.b(parcel);
                p2(zzfxVar);
                parcel2.writeNoException();
                return true;
            case 30:
                m540.b(parcel);
                R();
                parcel2.writeNoException();
                return true;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                String strE = E();
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 32:
                uw40 uw40VarJ = j();
                parcel2.writeNoException();
                m540.e(parcel2, uw40VarJ);
                return true;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                eg40 eg40VarE = e();
                parcel2.writeNoException();
                m540.e(parcel2, eg40VarE);
                return true;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                boolean zF2 = m540.f(parcel);
                m540.b(parcel);
                z3(zF2);
                parcel2.writeNoException();
                return true;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                String strJ = J();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                }
                m540.b(parcel);
                P();
                parcel2.writeNoException();
                return true;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                Bundle bundleK = k();
                parcel2.writeNoException();
                m540.d(parcel2, bundleK);
                return true;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                parcel.readString();
                m540.b(parcel);
                n0();
                parcel2.writeNoException();
                return true;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                zzx zzxVar = (zzx) m540.a(parcel, zzx.CREATOR);
                m540.b(parcel);
                G2(zzxVar);
                parcel2.writeNoException();
                return true;
            case 40:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
                    s640Var = iInterfaceQueryLocalInterface7 instanceof u640 ? (u640) iInterfaceQueryLocalInterface7 : new s640(strongBinder10, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback", (byte) 3);
                }
                m540.b(parcel);
                Q0(s640Var);
                parcel2.writeNoException();
                return true;
            case 41:
                vd50 vd50VarA = a();
                parcel2.writeNoException();
                m540.e(parcel2, vd50VarA);
                return true;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    r950Var = iInterfaceQueryLocalInterface8 instanceof na50 ? (na50) iInterfaceQueryLocalInterface8 : new r950(strongBinder11);
                }
                m540.b(parcel);
                g3(r950Var);
                parcel2.writeNoException();
                return true;
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                zzm zzmVar2 = (zzm) m540.a(parcel, zzm.CREATOR);
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    wg40Var = iInterfaceQueryLocalInterface9 instanceof di40 ? (di40) iInterfaceQueryLocalInterface9 : new wg40(strongBinder12, "com.google.android.gms.ads.internal.client.IAdLoadCallback", (byte) 3);
                }
                m540.b(parcel);
                e2(zzmVar2, wg40Var);
                parcel2.writeNoException();
                return true;
            case 44:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                f3(h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder13.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    jz40Var = iInterfaceQueryLocalInterface10 instanceof zz40 ? (zz40) iInterfaceQueryLocalInterface10 : new jz40(strongBinder13, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback", (byte) 3);
                }
                m540.b(parcel);
                q1(jz40Var);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean zU1 = U1();
                parcel2.writeNoException();
                ClassLoader classLoader3 = m540.a;
                parcel2.writeInt(zU1 ? 1 : 0);
                return true;
        }
    }
}
