package com.qazaqtour.qazaqtour.ui.homepage;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bk;
import defpackage.myh;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "Landroid/os/Parcelable;", "Default", "InputMode", "HybridMapResults", "HybridSplitResults", "HybridListResults", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$Default;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridListResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridMapResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridSplitResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$InputMode;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class HomepageState implements Parcelable {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$Default;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Default extends HomepageState {
        public static final Default c = new Default();
        public static final Parcelable.Creator<Default> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Default> {
            @Override // android.os.Parcelable.Creator
            public final Default createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Default.c;
            }

            @Override // android.os.Parcelable.Creator
            public final Default[] newArray(int i) {
                return new Default[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        public final int hashCode() {
            return 1811655811;
        }

        public final String toString() {
            return "Default";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridListResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class HybridListResults extends HomepageState {
        public static final HybridListResults c = new HybridListResults();
        public static final Parcelable.Creator<HybridListResults> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<HybridListResults> {
            @Override // android.os.Parcelable.Creator
            public final HybridListResults createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return HybridListResults.c;
            }

            @Override // android.os.Parcelable.Creator
            public final HybridListResults[] newArray(int i) {
                return new HybridListResults[i];
            }
        }

        @Override // com.qazaqtour.qazaqtour.ui.homepage.HomepageState
        public final boolean a() {
            return true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HybridListResults);
        }

        public final int hashCode() {
            return 366064030;
        }

        public final String toString() {
            return "HybridListResults";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridMapResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class HybridMapResults extends HomepageState {
        public static final HybridMapResults c = new HybridMapResults();
        public static final Parcelable.Creator<HybridMapResults> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<HybridMapResults> {
            @Override // android.os.Parcelable.Creator
            public final HybridMapResults createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return HybridMapResults.c;
            }

            @Override // android.os.Parcelable.Creator
            public final HybridMapResults[] newArray(int i) {
                return new HybridMapResults[i];
            }
        }

        @Override // com.qazaqtour.qazaqtour.ui.homepage.HomepageState
        public final boolean a() {
            return true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HybridMapResults);
        }

        public final int hashCode() {
            return 487503380;
        }

        public final String toString() {
            return "HybridMapResults";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$HybridSplitResults;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class HybridSplitResults extends HomepageState {
        public static final HybridSplitResults c = new HybridSplitResults();
        public static final Parcelable.Creator<HybridSplitResults> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<HybridSplitResults> {
            @Override // android.os.Parcelable.Creator
            public final HybridSplitResults createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return HybridSplitResults.c;
            }

            @Override // android.os.Parcelable.Creator
            public final HybridSplitResults[] newArray(int i) {
                return new HybridSplitResults[i];
            }
        }

        @Override // com.qazaqtour.qazaqtour.ui.homepage.HomepageState
        public final boolean a() {
            return true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HybridSplitResults);
        }

        public final int hashCode() {
            return -1503424490;
        }

        public final String toString() {
            return "HybridSplitResults";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    static {
        myh.b(new bk((byte) 20));
    }

    public boolean a() {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState$InputMode;", "Lcom/qazaqtour/qazaqtour/ui/homepage/HomepageState;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class InputMode extends HomepageState {
        public static final Parcelable.Creator<InputMode> CREATOR = new a();
        public final HomepageState c;
        public final String d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<InputMode> {
            @Override // android.os.Parcelable.Creator
            public final InputMode createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new InputMode((HomepageState) parcel.readParcelable(InputMode.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final InputMode[] newArray(int i) {
                return new InputMode[i];
            }
        }

        public InputMode(HomepageState homepageState, String str) {
            str.getClass();
            this.c = homepageState;
            this.d = str;
        }

        @Override // com.qazaqtour.qazaqtour.ui.homepage.HomepageState
        public final boolean a() {
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InputMode)) {
                return false;
            }
            InputMode inputMode = (InputMode) obj;
            return Intrinsics.f(this.c, inputMode.c) && Intrinsics.f(this.d, inputMode.d);
        }

        public final int hashCode() {
            HomepageState homepageState = this.c;
            return this.d.hashCode() + ((homepageState == null ? 0 : homepageState.hashCode()) * 31);
        }

        public final String toString() {
            return "InputMode(previousState=" + this.c + ", searchString=" + this.d + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeParcelable(this.c, i);
            parcel.writeString(this.d);
        }

        public /* synthetic */ InputMode(HomepageState homepageState) {
            this(homepageState, "");
        }
    }
}
