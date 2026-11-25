package com.qazaqtour.shared.poi.ui.page;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.yjx;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007Ê\u0001\u0002\b\t¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/poi/ui/page/PoiPageType;", "Landroid/os/Parcelable;", "Explore", "ArFinder", "Navigator", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$ArFinder;", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$Explore;", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$Navigator;", "shared-poi-ui", "Lkotlinx/parcelize/Parcelize;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface PoiPageType extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$ArFinder;", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ArFinder implements PoiPageType {
        public static final ArFinder b = new ArFinder();
        public static final Parcelable.Creator<ArFinder> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<ArFinder> {
            @Override // android.os.Parcelable.Creator
            public final ArFinder createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return ArFinder.b;
            }

            @Override // android.os.Parcelable.Creator
            public final ArFinder[] newArray(int i) {
                return new ArFinder[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ArFinder);
        }

        public final int hashCode() {
            return -1494368169;
        }

        public final String toString() {
            return "ArFinder";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$Explore;", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Explore implements PoiPageType {
        public static final Explore b = new Explore();
        public static final Parcelable.Creator<Explore> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Explore> {
            @Override // android.os.Parcelable.Creator
            public final Explore createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Explore.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Explore[] newArray(int i) {
                return new Explore[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Explore);
        }

        public final int hashCode() {
            return -1136693773;
        }

        public final String toString() {
            return "Explore";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/shared/poi/ui/page/PoiPageType$Navigator;", "Lcom/qazaqtour/shared/poi/ui/page/PoiPageType;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Navigator implements PoiPageType {
        public static final Parcelable.Creator<Navigator> CREATOR = new a();
        public final boolean b;
        public final boolean c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Navigator> {
            @Override // android.os.Parcelable.Creator
            public final Navigator createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Navigator(parcel.readInt() != 0, parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final Navigator[] newArray(int i) {
                return new Navigator[i];
            }
        }

        public Navigator(boolean z, boolean z2) {
            this.b = z;
            this.c = z2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Navigator)) {
                return false;
            }
            Navigator navigator = (Navigator) obj;
            return this.b == navigator.b && this.c == navigator.c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + (Boolean.hashCode(this.b) * 31);
        }

        public final String toString() {
            return yjx.k("Navigator(isPoiOnTrail=", this.b, ", isNavigatorStarted=", this.c, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b ? 1 : 0);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }
}
