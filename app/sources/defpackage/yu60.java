package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yu60 implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        int i2 = getServiceRequest.b;
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = getServiceRequest.c;
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = getServiceRequest.d;
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(i4);
        jq6.y0(parcel, 4, getServiceRequest.e);
        jq6.v0(parcel, 5, getServiceRequest.f);
        jq6.B0(parcel, 6, getServiceRequest.g, i);
        jq6.t0(parcel, 7, getServiceRequest.h);
        jq6.x0(parcel, 8, getServiceRequest.i, i);
        jq6.B0(parcel, 10, getServiceRequest.j, i);
        jq6.B0(parcel, 11, getServiceRequest.k, i);
        boolean z = getServiceRequest.l;
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = getServiceRequest.m;
        jq6.D0(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = getServiceRequest.n;
        jq6.D0(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        jq6.y0(parcel, 15, getServiceRequest.o);
        jq6.F0(iE0, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Scope[] scopeArr = GetServiceRequest.p;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.q;
        Feature[] featureArr2 = featureArr;
        String strF0 = null;
        IBinder iBinderF0 = null;
        Account account = null;
        String strF1 = null;
        int iG0 = 0;
        int iG1 = 0;
        int iG2 = 0;
        boolean zC0 = false;
        int iG3 = 0;
        boolean zC1 = false;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 3:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 4:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 5:
                    iBinderF0 = al6.F0(i, parcel);
                    break;
                case 6:
                    scopeArr = (Scope[]) al6.i0(parcel, i, Scope.CREATOR);
                    break;
                case 7:
                    bundle = al6.b0(i, parcel);
                    break;
                case '\b':
                    account = (Account) al6.e0(parcel, i, Account.CREATOR);
                    break;
                case '\t':
                default:
                    al6.T0(i, parcel);
                    break;
                case '\n':
                    featureArr = (Feature[]) al6.i0(parcel, i, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) al6.i0(parcel, i, Feature.CREATOR);
                    break;
                case '\f':
                    zC0 = al6.C0(i, parcel);
                    break;
                case '\r':
                    iG3 = al6.G0(i, parcel);
                    break;
                case 14:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 15:
                    strF1 = al6.f0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new GetServiceRequest(iG0, iG1, iG2, strF0, iBinderF0, scopeArr, bundle, account, featureArr, featureArr2, zC0, iG3, zC1, strF1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
