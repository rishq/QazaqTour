package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.cy3;
import defpackage.hza;
import defpackage.jq6;
import defpackage.k350;
import defpackage.s2j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new k350();
    public ArrayList b;
    public long c;
    public long d;
    public int e;
    public Bundle f;

    public static boolean M0(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!M0(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i = 0; i < length; i++) {
                            if (al6.o0(Array.get(obj, i), Array.get(obj2, i))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static ActivityRecognitionResult Z(Intent intent) {
        Bundle extras;
        ActivityRecognitionResult activityRecognitionResult;
        if (n0(intent) && (extras = intent.getExtras()) != null) {
            Object obj = extras.get("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
            if (obj instanceof byte[]) {
                activityRecognitionResult = (ActivityRecognitionResult) s2j.S((byte[]) obj, CREATOR);
            } else if (obj instanceof ActivityRecognitionResult) {
                activityRecognitionResult = (ActivityRecognitionResult) obj;
            } else {
                activityRecognitionResult = null;
            }
        } else {
            activityRecognitionResult = null;
        }
        if (activityRecognitionResult != null) {
            return activityRecognitionResult;
        }
        ArrayList arrayListP0 = p0(intent);
        if (arrayListP0 == null || arrayListP0.isEmpty()) {
            return null;
        }
        return (ActivityRecognitionResult) arrayListP0.get(arrayListP0.size() - 1);
    }

    public static boolean n0(Intent intent) {
        if (intent == null) {
            return false;
        }
        if (intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT")) {
            return true;
        }
        ArrayList arrayListP0 = p0(intent);
        return (arrayListP0 == null || arrayListP0.isEmpty()) ? false : true;
    }

    public static ArrayList p0(Intent intent) {
        if (intent == null || !intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST")) {
            return null;
        }
        Parcelable.Creator<ActivityRecognitionResult> creator = CREATOR;
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST");
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(s2j.S((byte[]) arrayList.get(i), creator));
        }
        return arrayList2;
    }

    public final List e0() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
        return this.c == activityRecognitionResult.c && this.d == activityRecognitionResult.d && this.e == activityRecognitionResult.e && al6.o0(this.b, activityRecognitionResult.b) && M0(this.f, activityRecognitionResult.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.c), Long.valueOf(this.d), Integer.valueOf(this.e), this.b, this.f});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        long j = this.c;
        long j2 = this.d;
        int length = strValueOf.length();
        StringBuilder sb = new StringBuilder(length + 59 + String.valueOf(j).length() + 24 + String.valueOf(j2).length() + 1);
        cy3.s(sb, "ActivityRecognitionResult [probableActivities=", strValueOf, ", timeMillis=");
        sb.append(j);
        return hza.c(j2, ", elapsedRealtimeMillis=", "]", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.C0(parcel, 1, this.b);
        long j = this.c;
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.d;
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(j2);
        int i2 = this.e;
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(i2);
        jq6.t0(parcel, 5, this.f);
        jq6.F0(iE0, parcel);
    }
}
