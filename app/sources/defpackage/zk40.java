package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zk40 extends l540 implements ul40 {
    public zk40() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        ee40 de40Var;
        eg40 gf40Var = null;
        ah40 zg40Var = null;
        ie40 he40Var = null;
        ge40 ge40Var = null;
        vy40 vy40Var = null;
        ce40 be40Var = null;
        xd40 xd40Var = null;
        wd40 wd40Var = null;
        switch (i) {
            case 1:
                ak40 ak40VarC = c();
                parcel2.writeNoException();
                m540.e(parcel2, ak40VarC);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    gf40Var = iInterfaceQueryLocalInterface instanceof eg40 ? (eg40) iInterfaceQueryLocalInterface : new gf40(strongBinder);
                }
                m540.b(parcel);
                V0(gf40Var);
                parcel2.writeNoException();
                return true;
            case 3:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
                    wd40Var = iInterfaceQueryLocalInterface2 instanceof wd40 ? (wd40) iInterfaceQueryLocalInterface2 : new wd40(strongBinder2, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener", (byte) 3);
                }
                m540.b(parcel);
                D2(wd40Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
                    xd40Var = iInterfaceQueryLocalInterface3 instanceof xd40 ? (xd40) iInterfaceQueryLocalInterface3 : new xd40(strongBinder3, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener", (byte) 3);
                }
                m540.b(parcel);
                P1(xd40Var);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    de40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
                    de40Var = iInterfaceQueryLocalInterface4 instanceof ee40 ? (ee40) iInterfaceQueryLocalInterface4 : new de40(strongBinder4, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener", (byte) 3);
                }
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
                    be40Var = iInterfaceQueryLocalInterface5 instanceof ce40 ? (ce40) iInterfaceQueryLocalInterface5 : new be40(strongBinder5, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener", (byte) 3);
                }
                m540.b(parcel);
                h1(string, de40Var, be40Var);
                parcel2.writeNoException();
                return true;
            case 6:
                zzben zzbenVar = (zzben) m540.a(parcel, zzben.CREATOR);
                m540.b(parcel);
                m2(zzbenVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    vy40Var = iInterfaceQueryLocalInterface6 instanceof vy40 ? (vy40) iInterfaceQueryLocalInterface6 : new vy40(strongBinder6);
                }
                m540.b(parcel);
                w3(vy40Var);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
                    ge40Var = iInterfaceQueryLocalInterface7 instanceof ge40 ? (ge40) iInterfaceQueryLocalInterface7 : new ge40(strongBinder7, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener", (byte) 3);
                }
                zzr zzrVar = (zzr) m540.a(parcel, zzr.CREATOR);
                m540.b(parcel);
                N3(ge40Var, zzrVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) m540.a(parcel, PublisherAdViewOptions.CREATOR);
                m540.b(parcel);
                P3(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
                    he40Var = iInterfaceQueryLocalInterface8 instanceof ie40 ? (ie40) iInterfaceQueryLocalInterface8 : new he40(strongBinder8, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener", (byte) 3);
                }
                m540.b(parcel);
                S3(he40Var);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbky zzbkyVar = (zzbky) m540.a(parcel, zzbky.CREATOR);
                m540.b(parcel);
                z0(zzbkyVar);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
                    zg40Var = iInterfaceQueryLocalInterface9 instanceof ah40 ? (ah40) iInterfaceQueryLocalInterface9 : new zg40(strongBinder9, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback", (byte) 3);
                }
                m540.b(parcel);
                w1(zg40Var);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) m540.a(parcel, AdManagerAdViewOptions.CREATOR);
                m540.b(parcel);
                R3(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
