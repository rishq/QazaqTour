package com.alltrails.alltrails.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.coi;
import defpackage.f0m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"com/alltrails/alltrails/ui/navigator/NavigatorAction$EnsureRecordingOnLanding", "Lf0m;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NavigatorAction$EnsureRecordingOnLanding extends f0m implements Parcelable {
    public static final Parcelable.Creator<NavigatorAction$EnsureRecordingOnLanding> CREATOR = new a();
    public final Long b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<NavigatorAction$EnsureRecordingOnLanding> {
        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$EnsureRecordingOnLanding createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NavigatorAction$EnsureRecordingOnLanding(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$EnsureRecordingOnLanding[] newArray(int i) {
            return new NavigatorAction$EnsureRecordingOnLanding[i];
        }
    }

    public NavigatorAction$EnsureRecordingOnLanding(Long l) {
        this.b = l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NavigatorAction$EnsureRecordingOnLanding) && Intrinsics.f(this.b, ((NavigatorAction$EnsureRecordingOnLanding) obj).b);
    }

    public final int hashCode() {
        Long l = this.b;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return coi.f(this.b, "EnsureRecordingOnLanding(trailId=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Long l = this.b;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
