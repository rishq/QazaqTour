package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;
import com.google.android.gms.internal.ads.zzbtj;
import com.mapbox.maps.MapView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yl40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        float fE0 = 0.0f;
        float fE1 = 0.0f;
        long jH0 = 0;
        long jH1 = 0;
        int iG0 = 0;
        Bundle bundleB0 = null;
        zzm zzmVar = null;
        zzr zzrVar = null;
        String strF0 = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        VersionInfoParcel versionInfoParcel = null;
        Bundle bundleB1 = null;
        int iG1 = 0;
        ArrayList arrayListH0 = null;
        Bundle bundleB2 = null;
        boolean zC0 = false;
        int iG2 = 0;
        int iG3 = 0;
        String strF4 = null;
        String strF5 = null;
        ArrayList arrayListH1 = null;
        String strF6 = null;
        zzben zzbenVar = null;
        ArrayList arrayListH2 = null;
        String strF7 = null;
        boolean zC1 = false;
        int iG4 = 0;
        int iG5 = 0;
        boolean zC2 = false;
        String strF8 = null;
        String strF9 = null;
        boolean zC3 = false;
        int iG6 = 0;
        Bundle bundleB3 = null;
        String strF10 = null;
        zzee zzeeVar = null;
        boolean zC4 = false;
        Bundle bundleB4 = null;
        String strF11 = null;
        String strF12 = null;
        String strF13 = null;
        boolean zC5 = false;
        ArrayList arrayList = null;
        String strF14 = null;
        ArrayList arrayListH3 = null;
        int iG7 = 0;
        boolean zC6 = false;
        boolean zC7 = false;
        boolean zC8 = false;
        ArrayList arrayListH4 = null;
        String strF15 = null;
        zzbky zzbkyVar = null;
        String strF16 = null;
        Bundle bundleB5 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    bundleB0 = al6.b0(i, parcel);
                    break;
                case 3:
                    zzmVar = (zzm) al6.e0(parcel, i, zzm.CREATOR);
                    break;
                case 4:
                    zzrVar = (zzr) al6.e0(parcel, i, zzr.CREATOR);
                    break;
                case 5:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) al6.e0(parcel, i, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) al6.e0(parcel, i, PackageInfo.CREATOR);
                    break;
                case '\b':
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\t':
                    strF2 = al6.f0(i, parcel);
                    break;
                case '\n':
                    strF3 = al6.f0(i, parcel);
                    break;
                case 11:
                    versionInfoParcel = (VersionInfoParcel) al6.e0(parcel, i, VersionInfoParcel.CREATOR);
                    break;
                case '\f':
                    bundleB1 = al6.b0(i, parcel);
                    break;
                case '\r':
                    iG1 = al6.G0(i, parcel);
                    break;
                case 14:
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 15:
                    bundleB2 = al6.b0(i, parcel);
                    break;
                case 16:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                case ' ':
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                case '>':
                default:
                    al6.T0(i, parcel);
                    break;
                case 18:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 19:
                    iG3 = al6.G0(i, parcel);
                    break;
                case 20:
                    fE0 = al6.E0(i, parcel);
                    break;
                case 21:
                    strF4 = al6.f0(i, parcel);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    jH0 = al6.H0(i, parcel);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    strF5 = al6.f0(i, parcel);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    arrayListH1 = al6.h0(i, parcel);
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    strF6 = al6.f0(i, parcel);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    zzbenVar = (zzben) al6.e0(parcel, i, zzben.CREATOR);
                    break;
                case 30:
                    arrayListH2 = al6.h0(i, parcel);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    jH1 = al6.H0(i, parcel);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    strF7 = al6.f0(i, parcel);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    fE1 = al6.E0(i, parcel);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    iG4 = al6.G0(i, parcel);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    iG5 = al6.G0(i, parcel);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    zC2 = al6.C0(i, parcel);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    strF8 = al6.f0(i, parcel);
                    break;
                case '(':
                    zC1 = al6.C0(i, parcel);
                    break;
                case ')':
                    strF9 = al6.f0(i, parcel);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    zC3 = al6.C0(i, parcel);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    iG6 = al6.G0(i, parcel);
                    break;
                case ',':
                    bundleB3 = al6.b0(i, parcel);
                    break;
                case '-':
                    strF10 = al6.f0(i, parcel);
                    break;
                case '.':
                    zzeeVar = (zzee) al6.e0(parcel, i, zzee.CREATOR);
                    break;
                case '/':
                    zC4 = al6.C0(i, parcel);
                    break;
                case '0':
                    bundleB4 = al6.b0(i, parcel);
                    break;
                case '1':
                    strF11 = al6.f0(i, parcel);
                    break;
                case '2':
                    strF12 = al6.f0(i, parcel);
                    break;
                case '3':
                    strF13 = al6.f0(i, parcel);
                    break;
                case '4':
                    zC5 = al6.C0(i, parcel);
                    break;
                case '5':
                    int iI0 = al6.I0(i, parcel);
                    int iDataPosition = parcel.dataPosition();
                    if (iI0 == 0) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = parcel.readInt();
                        for (int i3 = 0; i3 < i2; i3++) {
                            arrayList2.add(Integer.valueOf(parcel.readInt()));
                        }
                        parcel.setDataPosition(iDataPosition + iI0);
                        arrayList = arrayList2;
                    }
                    break;
                case '6':
                    strF14 = al6.f0(i, parcel);
                    break;
                case '7':
                    arrayListH3 = al6.h0(i, parcel);
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    iG7 = al6.G0(i, parcel);
                    break;
                case '9':
                    zC6 = al6.C0(i, parcel);
                    break;
                case ':':
                    zC7 = al6.C0(i, parcel);
                    break;
                case ';':
                    zC8 = al6.C0(i, parcel);
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    arrayListH4 = al6.h0(i, parcel);
                    break;
                case '=':
                    strF15 = al6.f0(i, parcel);
                    break;
                case '?':
                    zzbkyVar = (zzbky) al6.e0(parcel, i, zzbky.CREATOR);
                    break;
                case '@':
                    strF16 = al6.f0(i, parcel);
                    break;
                case 'A':
                    bundleB5 = al6.b0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbtj(iG0, bundleB0, zzmVar, zzrVar, strF0, applicationInfo, packageInfo, strF1, strF2, strF3, versionInfoParcel, bundleB1, iG1, arrayListH0, bundleB2, zC0, iG2, iG3, fE0, strF4, jH0, strF5, arrayListH1, strF6, zzbenVar, arrayListH2, jH1, strF7, fE1, zC1, iG4, iG5, zC2, strF8, strF9, zC3, iG6, bundleB3, strF10, zzeeVar, zC4, bundleB4, strF11, strF12, strF13, zC5, arrayList, strF14, arrayListH3, iG7, zC6, zC7, zC8, arrayListH4, strF15, zzbkyVar, strF16, bundleB5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbtj[i];
    }
}
