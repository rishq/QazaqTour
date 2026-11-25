package com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.model.MapIdentifier;
import defpackage.cy3;
import defpackage.jg3;
import defpackage.phd;
import defpackage.qlo;
import defpackage.u;
import defpackage.wra;
import defpackage.yra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsArgs;", "Landroid/os/Parcelable;", "MapDetailArgs", "MapTypeArgs", "InitialTab", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MapOptionsArgs implements Parcelable {
    public static final Parcelable.Creator<MapOptionsArgs> CREATOR = new a();
    public final boolean b;
    public final boolean c;
    public final MapDetailArgs d;
    public final MapTypeArgs e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final MapPageContext i;
    public final InitialTab j;
    public final boolean k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsArgs$InitialTab;", "Landroid/os/Parcelable;", "", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "BaseMap", "Conditions", "Extras", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class InitialTab implements Parcelable {
        public static final InitialTab BaseMap;
        public static final Parcelable.Creator<InitialTab> CREATOR;
        public static final InitialTab Conditions;
        public static final InitialTab Extras;
        public static final /* synthetic */ InitialTab[] b;
        public static final /* synthetic */ yra c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<InitialTab> {
            @Override // android.os.Parcelable.Creator
            public final InitialTab createFromParcel(Parcel parcel) {
                parcel.getClass();
                return InitialTab.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final InitialTab[] newArray(int i) {
                return new InitialTab[i];
            }
        }

        static {
            InitialTab initialTab = new InitialTab("BaseMap", 0);
            BaseMap = initialTab;
            InitialTab initialTab2 = new InitialTab("Conditions", 1);
            Conditions = initialTab2;
            InitialTab initialTab3 = new InitialTab("Extras", 2);
            Extras = initialTab3;
            InitialTab[] initialTabArr = {initialTab, initialTab2, initialTab3};
            b = initialTabArr;
            c = new yra(initialTabArr);
            CREATOR = new a();
        }

        public static wra getEntries() {
            return c;
        }

        public static InitialTab valueOf(String str) {
            return (InitialTab) Enum.valueOf(InitialTab.class, str);
        }

        public static InitialTab[] values() {
            return (InitialTab[]) b.clone();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            dest.getClass();
            dest.writeString(name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsArgs$MapDetailArgs;", "Landroid/os/Parcelable;", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapDetailArgs implements Parcelable {
        public static final Parcelable.Creator<MapDetailArgs> CREATOR = new a();
        public final boolean b;
        public final boolean c;
        public final List d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<MapDetailArgs> {
            @Override // android.os.Parcelable.Creator
            public final MapDetailArgs createFromParcel(Parcel parcel) {
                parcel.getClass();
                boolean z = parcel.readInt() != 0;
                boolean z2 = parcel.readInt() != 0;
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(qlo.valueOf(parcel.readString()));
                }
                return new MapDetailArgs(arrayList, z, z2);
            }

            @Override // android.os.Parcelable.Creator
            public final MapDetailArgs[] newArray(int i) {
                return new MapDetailArgs[i];
            }
        }

        public MapDetailArgs(List list, boolean z, boolean z2) {
            list.getClass();
            this.b = z;
            this.c = z2;
            this.d = list;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MapDetailArgs)) {
                return false;
            }
            MapDetailArgs mapDetailArgs = (MapDetailArgs) obj;
            return this.b == mapDetailArgs.b && this.c == mapDetailArgs.c && Intrinsics.f(this.d, mapDetailArgs.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c);
        }

        public final String toString() {
            return u.l(")", phd.e("MapDetailArgs(areTrailDetailsAvailable=", this.b, ", isNearbyTrailsDetailAvailable=", this.c, ", selectedOverlayTypes="), this.d);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b ? 1 : 0);
            parcel.writeInt(this.c ? 1 : 0);
            List list = this.d;
            parcel.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(((qlo) it.next()).name());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsArgs$MapTypeArgs;", "Landroid/os/Parcelable;", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapTypeArgs implements Parcelable {
        public static final Parcelable.Creator<MapTypeArgs> CREATOR = new a();
        public final MapIdentifier b;
        public final String c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<MapTypeArgs> {
            @Override // android.os.Parcelable.Creator
            public final MapTypeArgs createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new MapTypeArgs((MapIdentifier) parcel.readParcelable(MapTypeArgs.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final MapTypeArgs[] newArray(int i) {
                return new MapTypeArgs[i];
            }
        }

        public MapTypeArgs(MapIdentifier mapIdentifier, String str) {
            str.getClass();
            this.b = mapIdentifier;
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
            if (!(obj instanceof MapTypeArgs)) {
                return false;
            }
            MapTypeArgs mapTypeArgs = (MapTypeArgs) obj;
            return Intrinsics.f(this.b, mapTypeArgs.b) && Intrinsics.f(this.c, mapTypeArgs.c);
        }

        public final int hashCode() {
            MapIdentifier mapIdentifier = this.b;
            return this.c.hashCode() + ((mapIdentifier == null ? 0 : mapIdentifier.hashCode()) * 31);
        }

        public final String toString() {
            return "MapTypeArgs(mapIdentifier=" + this.b + ", currentLayerUID=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeParcelable(this.b, i);
            parcel.writeString(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<MapOptionsArgs> {
        @Override // android.os.Parcelable.Creator
        public final MapOptionsArgs createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            InitialTab initialTab;
            boolean z3;
            parcel.getClass();
            boolean z4 = false;
            boolean z5 = true;
            if (parcel.readInt() != 0) {
                z4 = true;
            }
            if (parcel.readInt() == 0) {
                z5 = z4;
            }
            MapDetailArgs mapDetailArgsCreateFromParcel = MapDetailArgs.CREATOR.createFromParcel(parcel);
            MapTypeArgs mapTypeArgsCreateFromParcel = MapTypeArgs.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                z = true;
                z2 = true;
            } else {
                z = z5;
                z2 = z4;
            }
            if (parcel.readInt() == 0) {
                z = z4;
            }
            if (parcel.readInt() == 0) {
                z = z4;
            }
            MapPageContext mapPageContextCreateFromParcel = MapPageContext.CREATOR.createFromParcel(parcel);
            InitialTab initialTabCreateFromParcel = parcel.readInt() == 0 ? null : InitialTab.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                InitialTab initialTab2 = initialTabCreateFromParcel;
                z3 = z;
                initialTab = initialTab2;
            } else {
                initialTab = initialTabCreateFromParcel;
                z3 = false;
            }
            return new MapOptionsArgs(z4, z5, mapDetailArgsCreateFromParcel, mapTypeArgsCreateFromParcel, z2, z, z, mapPageContextCreateFromParcel, initialTab, z3);
        }

        @Override // android.os.Parcelable.Creator
        public final MapOptionsArgs[] newArray(int i) {
            return new MapOptionsArgs[i];
        }
    }

    public MapOptionsArgs(boolean z, boolean z2, MapDetailArgs mapDetailArgs, MapTypeArgs mapTypeArgs, boolean z3, boolean z4, boolean z5, MapPageContext mapPageContext, InitialTab initialTab, boolean z6) {
        mapDetailArgs.getClass();
        mapTypeArgs.getClass();
        mapPageContext.getClass();
        this.b = z;
        this.c = z2;
        this.d = mapDetailArgs;
        this.e = mapTypeArgs;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = mapPageContext;
        this.j = initialTab;
        this.k = z6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapOptionsArgs)) {
            return false;
        }
        MapOptionsArgs mapOptionsArgs = (MapOptionsArgs) obj;
        return this.b == mapOptionsArgs.b && this.c == mapOptionsArgs.c && Intrinsics.f(this.d, mapOptionsArgs.d) && Intrinsics.f(this.e, mapOptionsArgs.e) && this.f == mapOptionsArgs.f && this.g == mapOptionsArgs.g && this.h == mapOptionsArgs.h && this.i == mapOptionsArgs.i && this.j == mapOptionsArgs.j && this.k == mapOptionsArgs.k;
    }

    public final int hashCode() {
        int iHashCode = (this.i.hashCode() + jg3.b(jg3.b(jg3.b((this.e.hashCode() + ((this.d.hashCode() + jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h)) * 31;
        InitialTab initialTab = this.j;
        return Boolean.hashCode(this.k) + ((iHashCode + (initialTab == null ? 0 : initialTab.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("MapOptionsArgs(isDownloadOnly=", this.b, ", isSelectionOnly=", this.c, ", mapDetailArgs=");
        sbE.append(this.d);
        sbE.append(", mapTypeArgs=");
        sbE.append(this.e);
        sbE.append(", is3dAvailableForPage=");
        cy3.r(", show3dOnlineDisclaimer=", ", ignoreConnectivity=", sbE, this.f, this.g);
        sbE.append(this.h);
        sbE.append(", mapPageContext=");
        sbE.append(this.i);
        sbE.append(", initialTab=");
        sbE.append(this.j);
        sbE.append(", supportsMultiSelectOverlays=");
        sbE.append(this.k);
        sbE.append(")");
        return sbE.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        this.d.writeToParcel(parcel, i);
        this.e.writeToParcel(parcel, i);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        this.i.writeToParcel(parcel, i);
        InitialTab initialTab = this.j;
        if (initialTab == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            initialTab.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.k ? 1 : 0);
    }
}
