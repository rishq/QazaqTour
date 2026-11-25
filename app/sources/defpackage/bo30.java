package defpackage;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bo30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String[] strArrG0 = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleB0 = null;
        int iG0 = 0;
        int iG1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strArrG0 = al6.g0(i, parcel);
            } else if (c == 2) {
                cursorWindowArr = (CursorWindow[]) al6.i0(parcel, i, CursorWindow.CREATOR);
            } else if (c == 3) {
                iG1 = al6.G0(i, parcel);
            } else if (c == 4) {
                bundleB0 = al6.b0(i, parcel);
            } else if (c != 1000) {
                al6.T0(i, parcel);
            } else {
                iG0 = al6.G0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        DataHolder dataHolder = new DataHolder(iG0, strArrG0, cursorWindowArr, iG1, bundleB0);
        dataHolder.d = new Bundle();
        int i2 = 0;
        while (true) {
            String[] strArr = dataHolder.c;
            if (i2 >= strArr.length) {
                break;
            }
            dataHolder.d.putInt(strArr[i2], i2);
            i2++;
        }
        CursorWindow[] cursorWindowArr2 = dataHolder.e;
        dataHolder.h = new int[cursorWindowArr2.length];
        int numRows = 0;
        for (int i3 = 0; i3 < cursorWindowArr2.length; i3++) {
            dataHolder.h[i3] = numRows;
            numRows += cursorWindowArr2[i3].getNumRows() - (numRows - cursorWindowArr2[i3].getStartPosition());
        }
        dataHolder.i = numRows;
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new DataHolder[i];
    }
}
