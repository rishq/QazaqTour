package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.internal.zzca;
import com.google.android.gms.wearable.internal.zzcg;
import com.google.android.gms.wearable.internal.zzdr;
import com.google.android.gms.wearable.internal.zzdv;
import com.google.android.gms.wearable.internal.zzeb;
import com.google.android.gms.wearable.internal.zzen;
import com.google.android.gms.wearable.internal.zzet;
import com.google.android.gms.wearable.internal.zzho;
import com.google.android.gms.wearable.internal.zzhy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mq30 extends dn30 implements IInterface {
    public mq30() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 4);
    }

    @Override // defpackage.dn30
    public final boolean C2(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw n830.g(parcel);
            case 3:
                zzho zzhoVar = (zzho) vq40.a(parcel, zzho.CREATOR);
                vq40.b(parcel);
                n3(zzhoVar);
                break;
            case 4:
                throw n830.g(parcel);
            case 5:
                throw n830.g(parcel);
            case 6:
                zzdr zzdrVar = (zzdr) vq40.a(parcel, zzdr.CREATOR);
                vq40.b(parcel);
                d4(zzdrVar);
                break;
            case 7:
                zzhy zzhyVar = (zzhy) vq40.a(parcel, zzhy.CREATOR);
                vq40.b(parcel);
                E3(zzhyVar);
                break;
            case 8:
                throw n830.g(parcel);
            case 9:
                throw n830.g(parcel);
            case 10:
                zzet zzetVar = (zzet) vq40.a(parcel, zzet.CREATOR);
                vq40.b(parcel);
                h4(zzetVar);
                break;
            case 11:
                Status status = (Status) vq40.a(parcel, Status.CREATOR);
                vq40.b(parcel);
                a4(status);
                break;
            case 12:
                throw n830.g(parcel);
            case 13:
                throw n830.g(parcel);
            case 14:
                throw n830.g(parcel);
            case 15:
                zzcg zzcgVar = (zzcg) vq40.a(parcel, zzcg.CREATOR);
                vq40.b(parcel);
                c4(zzcgVar);
                break;
            case 16:
                throw n830.g(parcel);
            case 17:
                throw n830.g(parcel);
            case 18:
                throw n830.g(parcel);
            case 19:
                zzca zzcaVar = (zzca) vq40.a(parcel, zzca.CREATOR);
                vq40.b(parcel);
                b4(zzcaVar);
                break;
            case 20:
                throw n830.g(parcel);
            case 21:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case 44:
            case 45:
            default:
                return false;
            case 22:
                zzeb zzebVar = (zzeb) vq40.a(parcel, zzeb.CREATOR);
                vq40.b(parcel);
                f4(zzebVar);
                break;
            case 23:
                zzdv zzdvVar = (zzdv) vq40.a(parcel, zzdv.CREATOR);
                vq40.b(parcel);
                e4(zzdvVar);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                throw n830.g(parcel);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                throw n830.g(parcel);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                throw n830.g(parcel);
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                throw n830.g(parcel);
            case 30:
                throw n830.g(parcel);
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                throw n830.g(parcel);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                throw n830.g(parcel);
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                throw n830.g(parcel);
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                zzen zzenVar = (zzen) vq40.a(parcel, zzen.CREATOR);
                vq40.b(parcel);
                g4(zzenVar);
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                throw n830.g(parcel);
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                throw n830.g(parcel);
            case 40:
                throw n830.g(parcel);
            case 41:
                throw n830.g(parcel);
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                throw n830.g(parcel);
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                throw n830.g(parcel);
            case 46:
                throw n830.g(parcel);
            case 47:
                throw n830.g(parcel);
            case 48:
                throw n830.g(parcel);
        }
        parcel2.writeNoException();
        return true;
    }

    public void E3(zzhy zzhyVar) {
        throw new UnsupportedOperationException();
    }

    public void a4(Status status) {
        throw new UnsupportedOperationException();
    }

    public void b4(zzca zzcaVar) {
        throw new UnsupportedOperationException();
    }

    public void c4(zzcg zzcgVar) {
        throw new UnsupportedOperationException();
    }

    public void d4(zzdr zzdrVar) {
        throw new UnsupportedOperationException();
    }

    public void e4(zzdv zzdvVar) {
        throw new UnsupportedOperationException();
    }

    public void f4(zzeb zzebVar) {
        throw new UnsupportedOperationException();
    }

    public void g4(zzen zzenVar) {
        throw new UnsupportedOperationException();
    }

    public void h4(zzet zzetVar) {
        throw new UnsupportedOperationException();
    }

    public void n3(zzho zzhoVar) {
        throw new UnsupportedOperationException();
    }
}
