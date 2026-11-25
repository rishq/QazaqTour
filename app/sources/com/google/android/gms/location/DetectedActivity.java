package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.as60;
import defpackage.cn1;
import defpackage.jq6;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class DetectedActivity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new as60();
    public final int b;
    public final int c;

    public DetectedActivity(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public final int Z() {
        return this.c;
    }

    public final int e0() {
        int i = this.b;
        if (i > 23 || i < 0) {
            return 4;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.b == detectedActivity.b && this.c == detectedActivity.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        String string;
        int iE0 = e0();
        if (iE0 == 0) {
            string = "IN_VEHICLE";
        } else if (iE0 == 1) {
            string = "ON_BICYCLE";
        } else if (iE0 == 2) {
            string = "ON_FOOT";
        } else if (iE0 == 3) {
            string = "STILL";
        } else if (iE0 == 4) {
            string = "UNKNOWN";
        } else if (iE0 == 5) {
            string = "TILTING";
        } else if (iE0 == 7) {
            string = "WALKING";
        } else if (iE0 == 8) {
            string = "RUNNING";
        } else if (iE0 != 16) {
            string = iE0 != 17 ? Integer.toString(iE0) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        int length = String.valueOf(string).length();
        int i = this.c;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + length + 36 + 1);
        sb.append("DetectedActivity [type=");
        sb.append(string);
        sb.append(", confidence=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cn1.x(parcel);
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.F0(iE0, parcel);
    }
}
