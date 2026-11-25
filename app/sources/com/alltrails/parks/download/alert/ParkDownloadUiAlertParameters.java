package com.alltrails.parks.download.alert;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import defpackage.e9j;
import defpackage.php;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters;", "Lcom/alltrails/ui/alerts/domain/UiAlert$Parameters;", "Landroid/os/Parcelable;", "NavigateToPark", "GeneralError", "OutOfDeviceStorageError", "OutOfTileStorageError", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$GeneralError;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$NavigateToPark;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$OutOfDeviceStorageError;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$OutOfTileStorageError;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ParkDownloadUiAlertParameters extends UiAlert$Parameters, Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$GeneralError;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class GeneralError implements ParkDownloadUiAlertParameters {
        public static final Parcelable.Creator<GeneralError> CREATOR = new a();
        public final php b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<GeneralError> {
            @Override // android.os.Parcelable.Creator
            public final GeneralError createFromParcel(Parcel parcel) {
                parcel.getClass();
                Parcelable.Creator<GeneralError> creator = GeneralError.CREATOR;
                return (GeneralError) new NavigateToPark(e9j.Q(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final GeneralError[] newArray(int i) {
                return new GeneralError[i];
            }
        }

        public GeneralError(php phpVar) {
            this.b = phpVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GeneralError) && this.b.equals(((GeneralError) obj).b);
        }

        @Override // com.alltrails.parks.download.alert.ParkDownloadUiAlertParameters
        /* JADX INFO: renamed from: f, reason: from getter */
        public final php getB() {
            return this.b;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "GeneralError(parkParameters=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            e9j.T(parcel, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$NavigateToPark;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class NavigateToPark implements ParkDownloadUiAlertParameters {
        public static final Parcelable.Creator<NavigateToPark> CREATOR = new a();
        public final php b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<NavigateToPark> {
            @Override // android.os.Parcelable.Creator
            public final NavigateToPark createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new NavigateToPark(e9j.Q(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final NavigateToPark[] newArray(int i) {
                return new NavigateToPark[i];
            }
        }

        public NavigateToPark(php phpVar) {
            this.b = phpVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NavigateToPark) && this.b.equals(((NavigateToPark) obj).b);
        }

        @Override // com.alltrails.parks.download.alert.ParkDownloadUiAlertParameters
        /* JADX INFO: renamed from: f, reason: from getter */
        public final php getB() {
            return this.b;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "NavigateToPark(parkParameters=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            e9j.T(parcel, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$OutOfDeviceStorageError;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class OutOfDeviceStorageError implements ParkDownloadUiAlertParameters {
        public static final Parcelable.Creator<OutOfDeviceStorageError> CREATOR = new a();
        public final php b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<OutOfDeviceStorageError> {
            @Override // android.os.Parcelable.Creator
            public final OutOfDeviceStorageError createFromParcel(Parcel parcel) {
                parcel.getClass();
                Parcelable.Creator<OutOfDeviceStorageError> creator = OutOfDeviceStorageError.CREATOR;
                return (OutOfDeviceStorageError) new NavigateToPark(e9j.Q(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final OutOfDeviceStorageError[] newArray(int i) {
                return new OutOfDeviceStorageError[i];
            }
        }

        public OutOfDeviceStorageError(php phpVar) {
            this.b = phpVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OutOfDeviceStorageError) && this.b.equals(((OutOfDeviceStorageError) obj).b);
        }

        @Override // com.alltrails.parks.download.alert.ParkDownloadUiAlertParameters
        /* JADX INFO: renamed from: f, reason: from getter */
        public final php getB() {
            return this.b;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "OutOfDeviceStorageError(parkParameters=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            e9j.T(parcel, this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters$OutOfTileStorageError;", "Lcom/alltrails/parks/download/alert/ParkDownloadUiAlertParameters;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class OutOfTileStorageError implements ParkDownloadUiAlertParameters {
        public static final Parcelable.Creator<OutOfTileStorageError> CREATOR = new a();
        public final php b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<OutOfTileStorageError> {
            @Override // android.os.Parcelable.Creator
            public final OutOfTileStorageError createFromParcel(Parcel parcel) {
                parcel.getClass();
                Parcelable.Creator<OutOfTileStorageError> creator = OutOfTileStorageError.CREATOR;
                return (OutOfTileStorageError) new NavigateToPark(e9j.Q(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final OutOfTileStorageError[] newArray(int i) {
                return new OutOfTileStorageError[i];
            }
        }

        public OutOfTileStorageError(php phpVar) {
            this.b = phpVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OutOfTileStorageError) && this.b.equals(((OutOfTileStorageError) obj).b);
        }

        @Override // com.alltrails.parks.download.alert.ParkDownloadUiAlertParameters
        /* JADX INFO: renamed from: f, reason: from getter */
        public final php getB() {
            return this.b;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "OutOfTileStorageError(parkParameters=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            e9j.T(parcel, this.b);
        }
    }

    /* JADX INFO: renamed from: f */
    php getB();
}
