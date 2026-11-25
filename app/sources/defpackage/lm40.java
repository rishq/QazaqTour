package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzfcj;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lm40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Bundle bundleB0 = null;
        VersionInfoParcel versionInfoParcel = null;
        ApplicationInfo applicationInfo = null;
        String strF0 = null;
        ArrayList arrayListH0 = null;
        PackageInfo packageInfo = null;
        String strF1 = null;
        String strF2 = null;
        zzfcj zzfcjVar = null;
        String strF3 = null;
        Bundle bundleB1 = null;
        Bundle bundleB2 = null;
        boolean zC0 = false;
        boolean zC1 = false;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    bundleB0 = al6.b0(i, parcel);
                    break;
                case 2:
                    versionInfoParcel = (VersionInfoParcel) al6.e0(parcel, i, VersionInfoParcel.CREATOR);
                    break;
                case 3:
                    applicationInfo = (ApplicationInfo) al6.e0(parcel, i, ApplicationInfo.CREATOR);
                    break;
                case 4:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 5:
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 6:
                    packageInfo = (PackageInfo) al6.e0(parcel, i, PackageInfo.CREATOR);
                    break;
                case 7:
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\b':
                default:
                    al6.T0(i, parcel);
                    break;
                case '\t':
                    strF2 = al6.f0(i, parcel);
                    break;
                case '\n':
                    zzfcjVar = (zzfcj) al6.e0(parcel, i, zzfcj.CREATOR);
                    break;
                case 11:
                    strF3 = al6.f0(i, parcel);
                    break;
                case '\f':
                    zC0 = al6.C0(i, parcel);
                    break;
                case '\r':
                    zC1 = al6.C0(i, parcel);
                    break;
                case 14:
                    bundleB1 = al6.b0(i, parcel);
                    break;
                case 15:
                    bundleB2 = al6.b0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbud(bundleB0, versionInfoParcel, applicationInfo, strF0, arrayListH0, packageInfo, strF1, strF2, zzfcjVar, strF3, zC0, zC1, bundleB1, bundleB2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbud[i];
    }
}
