package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.np50;
import defpackage.rr4;
import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new np50();
    public final int b;
    public final int c;
    public final long d;

    public ActivityTransitionEvent(int i, int i2, long j) {
        ActivityTransition.Z(i2);
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public final int Z() {
        return this.b;
    }

    public final int e0() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.b == activityTransitionEvent.b && this.c == activityTransitionEvent.c && this.d == activityTransitionEvent.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.d)});
    }

    public final String toString() {
        int i = this.b;
        StringBuilder sb = new StringBuilder(rr4.q(new StringBuilder(String.valueOf(i).length() + 13), "ActivityType ", i));
        sb.append(ServerSentEventKt.SPACE);
        int i2 = this.c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 15);
        sb2.append("TransitionType ");
        sb2.append(i2);
        sb.append(sb2.toString());
        sb.append(ServerSentEventKt.SPACE);
        long j = this.d;
        StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 21);
        sb3.append("ElapsedRealTimeNanos ");
        sb3.append(j);
        sb.append(sb3.toString());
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
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(this.d);
        jq6.F0(iE0, parcel);
    }
}
