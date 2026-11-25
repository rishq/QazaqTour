package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzo;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d070 implements Parcelable.Creator<zzo> {
    @Override // android.os.Parcelable.Creator
    public final zzo createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        Boolean boolValueOf = null;
        ArrayList arrayListH0 = null;
        String strF7 = null;
        String strF8 = null;
        String strF9 = null;
        long jH0 = 0;
        long jH1 = 0;
        long jH2 = 0;
        long jH3 = 0;
        long jH4 = 0;
        long jH5 = 0;
        long jH6 = 0;
        boolean zC0 = true;
        boolean zC1 = true;
        boolean zC2 = false;
        int iG0 = 0;
        boolean zC3 = false;
        boolean zC4 = false;
        int iG1 = 0;
        long jH7 = -2147483648L;
        String strF10 = "";
        String strF11 = strF10;
        String strF12 = strF11;
        String strF13 = strF12;
        int iG2 = 100;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 3:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 4:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 6:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 7:
                    jH1 = al6.H0(i, parcel);
                    break;
                case '\b':
                    strF4 = al6.f0(i, parcel);
                    break;
                case '\t':
                    zC0 = al6.C0(i, parcel);
                    break;
                case '\n':
                    zC2 = al6.C0(i, parcel);
                    break;
                case 11:
                    jH7 = al6.H0(i, parcel);
                    break;
                case '\f':
                    strF5 = al6.f0(i, parcel);
                    break;
                case '\r':
                    jH2 = al6.H0(i, parcel);
                    break;
                case 14:
                    jH3 = al6.H0(i, parcel);
                    break;
                case 15:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 16:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 17:
                case 20:
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                default:
                    al6.T0(i, parcel);
                    break;
                case 18:
                    zC3 = al6.C0(i, parcel);
                    break;
                case 19:
                    strF6 = al6.f0(i, parcel);
                    break;
                case 21:
                    int iI0 = al6.I0(i, parcel);
                    if (iI0 != 0) {
                        al6.b1(parcel, iI0, 4);
                        boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case 22:
                    jH4 = al6.H0(i, parcel);
                    break;
                case 23:
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 24:
                    strF7 = al6.f0(i, parcel);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    strF10 = al6.f0(i, parcel);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    strF11 = al6.f0(i, parcel);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    strF8 = al6.f0(i, parcel);
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    zC4 = al6.C0(i, parcel);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    jH5 = al6.H0(i, parcel);
                    break;
                case 30:
                    iG2 = al6.G0(i, parcel);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    strF12 = al6.f0(i, parcel);
                    break;
                case ' ':
                    iG1 = al6.G0(i, parcel);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    jH6 = al6.H0(i, parcel);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    strF9 = al6.f0(i, parcel);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    strF13 = al6.f0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzo(strF0, strF1, strF2, strF3, jH0, jH1, strF4, zC0, zC2, jH7, strF5, jH2, jH3, iG0, zC1, zC3, strF6, boolValueOf, jH4, arrayListH0, strF7, strF10, strF11, strF8, zC4, jH5, iG2, strF12, iG1, jH6, strF9, strF13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo[] newArray(int i) {
        return new zzo[i];
    }
}
