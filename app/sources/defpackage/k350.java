package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k350 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ArrayList arrayListJ0 = null;
        boolean z = false;
        Bundle bundleB0 = null;
        int iG0 = 0;
        long jH0 = 0;
        long jH1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                arrayListJ0 = al6.j0(parcel, i, DetectedActivity.CREATOR);
            } else if (c == 2) {
                jH0 = al6.H0(i, parcel);
            } else if (c == 3) {
                jH1 = al6.H0(i, parcel);
            } else if (c == 4) {
                iG0 = al6.G0(i, parcel);
            } else if (c != 5) {
                al6.T0(i, parcel);
            } else {
                bundleB0 = al6.b0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        ActivityRecognitionResult activityRecognitionResult = new ActivityRecognitionResult();
        cn1.o("Must have at least 1 detected activity", (arrayListJ0 == null || arrayListJ0.isEmpty()) ? false : true);
        if (jH0 > 0 && jH1 > 0) {
            z = true;
        }
        cn1.o("Must set times", z);
        activityRecognitionResult.b = arrayListJ0;
        activityRecognitionResult.c = jH0;
        activityRecognitionResult.d = jH1;
        activityRecognitionResult.e = iG0;
        activityRecognitionResult.f = bundleB0;
        return activityRecognitionResult;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ActivityRecognitionResult[i];
    }
}
