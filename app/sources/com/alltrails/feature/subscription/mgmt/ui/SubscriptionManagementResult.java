package com.alltrails.feature.subscription.mgmt.ui;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult;", "Landroid/os/Parcelable;", "None", "DismissedOnLoadFailure", "com/alltrails/feature/subscription/mgmt/ui/a", "Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult$DismissedOnLoadFailure;", "Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult$None;", "feature-subscription-mgmt-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface SubscriptionManagementResult extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult$DismissedOnLoadFailure;", "Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult;", "feature-subscription-mgmt-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class DismissedOnLoadFailure implements SubscriptionManagementResult {
        public static final DismissedOnLoadFailure b = new DismissedOnLoadFailure();
        public static final Parcelable.Creator<DismissedOnLoadFailure> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<DismissedOnLoadFailure> {
            @Override // android.os.Parcelable.Creator
            public final DismissedOnLoadFailure createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return DismissedOnLoadFailure.b;
            }

            @Override // android.os.Parcelable.Creator
            public final DismissedOnLoadFailure[] newArray(int i) {
                return new DismissedOnLoadFailure[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DismissedOnLoadFailure);
        }

        public final int hashCode() {
            return 2085720660;
        }

        public final String toString() {
            return "DismissedOnLoadFailure";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult$None;", "Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementResult;", "feature-subscription-mgmt-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class None implements SubscriptionManagementResult {
        public static final None b = new None();
        public static final Parcelable.Creator<None> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<None> {
            @Override // android.os.Parcelable.Creator
            public final None createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return None.b;
            }

            @Override // android.os.Parcelable.Creator
            public final None[] newArray(int i) {
                return new None[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 942945104;
        }

        public final String toString() {
            return "None";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
