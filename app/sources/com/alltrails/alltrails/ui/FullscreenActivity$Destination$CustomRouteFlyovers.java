package com.alltrails.alltrails.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverArgs;
import defpackage.f3e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"com/alltrails/alltrails/ui/FullscreenActivity$Destination$CustomRouteFlyovers", "Lf3e;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class FullscreenActivity$Destination$CustomRouteFlyovers extends f3e implements Parcelable {
    public static final Parcelable.Creator<FullscreenActivity$Destination$CustomRouteFlyovers> CREATOR = new a();
    public final FlyoverArgs b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<FullscreenActivity$Destination$CustomRouteFlyovers> {
        @Override // android.os.Parcelable.Creator
        public final FullscreenActivity$Destination$CustomRouteFlyovers createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FullscreenActivity$Destination$CustomRouteFlyovers((FlyoverArgs) parcel.readParcelable(FullscreenActivity$Destination$CustomRouteFlyovers.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final FullscreenActivity$Destination$CustomRouteFlyovers[] newArray(int i) {
            return new FullscreenActivity$Destination$CustomRouteFlyovers[i];
        }
    }

    public FullscreenActivity$Destination$CustomRouteFlyovers(FlyoverArgs flyoverArgs) {
        flyoverArgs.getClass();
        this.b = flyoverArgs;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FlyoverArgs getB() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FullscreenActivity$Destination$CustomRouteFlyovers) && Intrinsics.f(this.b, ((FullscreenActivity$Destination$CustomRouteFlyovers) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CustomRouteFlyovers(args=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.b, i);
    }
}
