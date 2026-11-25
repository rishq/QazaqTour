package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.lj60;
import defpackage.rr4;
import defpackage.yj30;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new lj60();
    public static final yj30 f = new yj30(HttpConstants.CR);
    public final List b;
    public final String c;
    public final List d;
    public String e;

    public ActivityTransitionRequest(List list, String str, ArrayList arrayList, String str2) {
        cn1.y(list, "transitions can't be null");
        cn1.o("transitions can't be empty.", !list.isEmpty());
        TreeSet treeSet = new TreeSet(f);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            cn1.o(String.format("Found duplicated transition: %s.", activityTransition), treeSet.add(activityTransition));
        }
        this.b = Collections.unmodifiableList(list);
        this.c = str;
        this.d = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (al6.o0(this.b, activityTransitionRequest.b) && al6.o0(this.c, activityTransitionRequest.c) && al6.o0(this.e, activityTransitionRequest.e) && al6.o0(this.d, activityTransitionRequest.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.d;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.e;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.d);
        String str = this.e;
        int length = strValueOf.length();
        String str2 = this.c;
        int length2 = String.valueOf(str2).length();
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 12 + strValueOf2.length() + 18 + String.valueOf(str).length() + 1);
        rr4.B(sb, "ActivityTransitionRequest [mTransitions=", strValueOf, ", mTag='", str2);
        rr4.B(sb, "', mClients=", strValueOf2, ", mAttributionTag=", str);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cn1.x(parcel);
        int iE0 = jq6.E0(20293, parcel);
        jq6.C0(parcel, 1, this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.C0(parcel, 3, this.d);
        jq6.y0(parcel, 4, this.e);
        jq6.F0(iE0, parcel);
    }
}
