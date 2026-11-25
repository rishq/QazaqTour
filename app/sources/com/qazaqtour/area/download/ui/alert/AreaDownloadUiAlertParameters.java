package com.qazaqtour.area.download.ui.alert;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;
import defpackage.oz1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/qazaqtour/area/download/ui/alert/AreaDownloadUiAlertParameters;", "Lcom/qazaqtour/ui/alerts/domain/UiAlert$Parameters;", "Landroid/os/Parcelable;", "NavigateToAreas", "Lcom/qazaqtour/area/download/ui/alert/AreaDownloadUiAlertParameters$NavigateToAreas;", "area-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface AreaDownloadUiAlertParameters extends UiAlert$Parameters, Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/area/download/ui/alert/AreaDownloadUiAlertParameters$NavigateToAreas;", "Lcom/qazaqtour/area/download/ui/alert/AreaDownloadUiAlertParameters;", "area-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class NavigateToAreas implements AreaDownloadUiAlertParameters {
        public static final Parcelable.Creator<NavigateToAreas> CREATOR = new a();
        public final oz1 b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<NavigateToAreas> {
            @Override // android.os.Parcelable.Creator
            public final NavigateToAreas createFromParcel(Parcel parcel) {
                parcel.getClass();
                long j = parcel.readLong();
                String string = parcel.readString();
                if (string == null) {
                    string = "";
                }
                return new NavigateToAreas(new oz1(j, string));
            }

            @Override // android.os.Parcelable.Creator
            public final NavigateToAreas[] newArray(int i) {
                return new NavigateToAreas[i];
            }
        }

        public NavigateToAreas(oz1 oz1Var) {
            this.b = oz1Var;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NavigateToAreas) && this.b.equals(((NavigateToAreas) obj).b);
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "NavigateToAreas(areaAlertParameters=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            oz1 oz1Var = this.b;
            parcel.writeLong(oz1Var.a);
            parcel.writeString(oz1Var.b);
        }
    }
}
