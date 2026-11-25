package com.qazaqtour.qazaqtour.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.f0m;
import defpackage.f7w;
import defpackage.v2m;
import defpackage.zcm;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"com/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$RequestSheetAtState", "Lf0m;", "Lv2m;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NavigatorAction$RequestSheetAtState extends f0m implements v2m, Parcelable {
    public static final Parcelable.Creator<NavigatorAction$RequestSheetAtState> CREATOR = new a();
    public final f7w b;
    public final zcm c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<NavigatorAction$RequestSheetAtState> {
        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$RequestSheetAtState createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NavigatorAction$RequestSheetAtState(f7w.valueOf(parcel.readString()), zcm.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$RequestSheetAtState[] newArray(int i) {
            return new NavigatorAction$RequestSheetAtState[i];
        }
    }

    public NavigatorAction$RequestSheetAtState(f7w f7wVar, zcm zcmVar) {
        f7wVar.getClass();
        zcmVar.getClass();
        this.b = f7wVar;
        this.c = zcmVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigatorAction$RequestSheetAtState)) {
            return false;
        }
        NavigatorAction$RequestSheetAtState navigatorAction$RequestSheetAtState = (NavigatorAction$RequestSheetAtState) obj;
        return this.b == navigatorAction$RequestSheetAtState.b && this.c == navigatorAction$RequestSheetAtState.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "RequestSheetAtState(state=" + this.b + ", fullscreenTrigger=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b.name());
        parcel.writeString(this.c.name());
    }

    public /* synthetic */ NavigatorAction$RequestSheetAtState(f7w f7wVar) {
        this(f7wVar, zcm.None);
    }
}
