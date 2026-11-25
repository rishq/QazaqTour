package com.qazaqtour.qazaqtour.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.f0m;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"com/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$ShowWaypointContent", "Lf0m;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NavigatorAction$ShowWaypointContent extends f0m implements Parcelable {
    public static final Parcelable.Creator<NavigatorAction$ShowWaypointContent> CREATOR = new a();
    public final String b;
    public final long c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<NavigatorAction$ShowWaypointContent> {
        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$ShowWaypointContent createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NavigatorAction$ShowWaypointContent(parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$ShowWaypointContent[] newArray(int i) {
            return new NavigatorAction$ShowWaypointContent[i];
        }
    }

    public NavigatorAction$ShowWaypointContent(String str, long j) {
        str.getClass();
        this.b = str;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigatorAction$ShowWaypointContent)) {
            return false;
        }
        NavigatorAction$ShowWaypointContent navigatorAction$ShowWaypointContent = (NavigatorAction$ShowWaypointContent) obj;
        return Intrinsics.f(this.b, navigatorAction$ShowWaypointContent.b) && this.c == navigatorAction$ShowWaypointContent.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.c, "ShowWaypointContent(source=", this.b, ", waypointRemoteId=");
        sbT.append(")");
        return sbT.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
    }
}
