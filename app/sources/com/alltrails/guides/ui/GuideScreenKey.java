package com.alltrails.guides.ui;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000bÊ\u0001\u0002\b\r¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey;", "Landroid/os/Parcelable;", "Cover", "Main", "Content", "Trail", "Recommendations", "Lcom/alltrails/guides/ui/GuideScreenKey$Content;", "Lcom/alltrails/guides/ui/GuideScreenKey$Cover;", "Lcom/alltrails/guides/ui/GuideScreenKey$Main;", "Lcom/alltrails/guides/ui/GuideScreenKey$Recommendations;", "Lcom/alltrails/guides/ui/GuideScreenKey$Trail;", "guides-ui", "Lkotlinx/parcelize/Parcelize;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface GuideScreenKey extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey$Content;", "Lcom/alltrails/guides/ui/GuideScreenKey;", "guides-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Content implements GuideScreenKey {
        public static final Parcelable.Creator<Content> CREATOR = new a();
        public final int b;
        public final String c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Content> {
            @Override // android.os.Parcelable.Creator
            public final Content createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Content(parcel.readInt(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Content[] newArray(int i) {
                return new Content[i];
            }
        }

        public Content(int i, String str) {
            str.getClass();
            this.b = i;
            this.c = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            return this.b == content.b && Intrinsics.f(this.c, content.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + (Integer.hashCode(this.b) * 31);
        }

        public final String toString() {
            return "Content(itemIndex=" + this.b + ", analyticsTitle=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b);
            parcel.writeString(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey$Cover;", "Lcom/alltrails/guides/ui/GuideScreenKey;", "guides-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Cover implements GuideScreenKey {
        public static final Cover b = new Cover();
        public static final Parcelable.Creator<Cover> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Cover> {
            @Override // android.os.Parcelable.Creator
            public final Cover createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Cover.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Cover[] newArray(int i) {
                return new Cover[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Cover);
        }

        public final int hashCode() {
            return 1761081488;
        }

        public final String toString() {
            return "Cover";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey$Main;", "Lcom/alltrails/guides/ui/GuideScreenKey;", "guides-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Main implements GuideScreenKey {
        public static final Main b = new Main();
        public static final Parcelable.Creator<Main> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Main> {
            @Override // android.os.Parcelable.Creator
            public final Main createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Main.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Main[] newArray(int i) {
                return new Main[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Main);
        }

        public final int hashCode() {
            return 1581113792;
        }

        public final String toString() {
            return "Main";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey$Recommendations;", "Lcom/alltrails/guides/ui/GuideScreenKey;", "guides-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Recommendations implements GuideScreenKey {
        public static final Recommendations b = new Recommendations();
        public static final Parcelable.Creator<Recommendations> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Recommendations> {
            @Override // android.os.Parcelable.Creator
            public final Recommendations createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Recommendations.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Recommendations[] newArray(int i) {
                return new Recommendations[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Recommendations);
        }

        public final int hashCode() {
            return -888741517;
        }

        public final String toString() {
            return "Recommendations";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/guides/ui/GuideScreenKey$Trail;", "Lcom/alltrails/guides/ui/GuideScreenKey;", "guides-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Trail implements GuideScreenKey {
        public static final Parcelable.Creator<Trail> CREATOR = new a();
        public final int b;
        public final long c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Trail> {
            @Override // android.os.Parcelable.Creator
            public final Trail createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Trail(parcel.readInt(), parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final Trail[] newArray(int i) {
                return new Trail[i];
            }
        }

        public Trail(int i, long j) {
            this.b = i;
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
            if (!(obj instanceof Trail)) {
                return false;
            }
            Trail trail = (Trail) obj;
            return this.b == trail.b && this.c == trail.c;
        }

        public final int hashCode() {
            return Long.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
        }

        public final String toString() {
            return "Trail(itemIndex=" + this.b + ", remoteId=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b);
            parcel.writeLong(this.c);
        }
    }
}
