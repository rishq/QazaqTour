package com.google.android.gms.auth.blockstore;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.al6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        byte[] bArrC0 = null;
        String strF0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                bArrC0 = al6.c0(i, parcel);
            } else if (c != 2) {
                al6.T0(i, parcel);
            } else {
                strF0 = al6.f0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new RetrieveBytesResponse.BlockstoreData(strF0, bArrC0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RetrieveBytesResponse.BlockstoreData[i];
    }
}
