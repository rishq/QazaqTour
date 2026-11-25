package com.qazaqtour.explore.header.ui;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.h18;
import defpackage.jg3;
import defpackage.p73;
import defpackage.sh5;
import defpackage.y9a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/explore/header/ui/ExploreHeaderViewState;", "Landroid/os/Parcelable;", "Lp73;", "explore-header-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ExploreHeaderViewState implements Parcelable, p73 {
    public static final Parcelable.Creator<ExploreHeaderViewState> CREATOR = new a();
    public static final ExploreHeaderViewState j = new ExploreHeaderViewState("", false, 0, true, false, 0.0f, false, y9a.b);
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final float g;
    public final boolean h;
    public final List i;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ExploreHeaderViewState> {
        @Override // android.os.Parcelable.Creator
        public final ExploreHeaderViewState createFromParcel(Parcel parcel) {
            boolean z;
            parcel.getClass();
            String string = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z = z2;
            }
            return new ExploreHeaderViewState(string, z2, i, z, z, parcel.readFloat(), parcel.readInt() != 0 ? z : false, parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final ExploreHeaderViewState[] newArray(int i) {
            return new ExploreHeaderViewState[i];
        }
    }

    public ExploreHeaderViewState(String str, boolean z, int i, boolean z2, boolean z3, float f, boolean z4, List list) {
        str.getClass();
        list.getClass();
        this.b = str;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = z3;
        this.g = f;
        this.h = z4;
        this.i = list;
    }

    public static ExploreHeaderViewState c(ExploreHeaderViewState exploreHeaderViewState, String str, boolean z, int i, boolean z2, boolean z3, float f, boolean z4, List list, int i2) {
        if ((i2 & 1) != 0) {
            str = exploreHeaderViewState.b;
        }
        String str2 = str;
        if ((i2 & 2) != 0) {
            z = exploreHeaderViewState.c;
        }
        boolean z5 = z;
        if ((i2 & 4) != 0) {
            i = exploreHeaderViewState.d;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z2 = exploreHeaderViewState.e;
        }
        boolean z6 = z2;
        if ((i2 & 16) != 0) {
            z3 = exploreHeaderViewState.f;
        }
        boolean z7 = z3;
        if ((i2 & 32) != 0) {
            f = exploreHeaderViewState.g;
        }
        float f2 = f;
        boolean z8 = (i2 & 64) != 0 ? exploreHeaderViewState.h : z4;
        List list2 = (i2 & 128) != 0 ? exploreHeaderViewState.i : list;
        exploreHeaderViewState.getClass();
        str2.getClass();
        list2.getClass();
        return new ExploreHeaderViewState(str2, z5, i3, z6, z7, f2, z8, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExploreHeaderViewState)) {
            return false;
        }
        ExploreHeaderViewState exploreHeaderViewState = (ExploreHeaderViewState) obj;
        return Intrinsics.f(this.b, exploreHeaderViewState.b) && this.c == exploreHeaderViewState.c && this.d == exploreHeaderViewState.d && this.e == exploreHeaderViewState.e && this.f == exploreHeaderViewState.f && Float.compare(this.g, exploreHeaderViewState.g) == 0 && this.h == exploreHeaderViewState.h && Intrinsics.f(this.i, exploreHeaderViewState.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + jg3.b(h18.b(jg3.b(jg3.b(d6e.a(this.d, jg3.b(this.b.hashCode() * 31, 31, this.c), 31), 31, this.e), 31, this.f), this.g, 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.c, "ExploreHeaderViewState(searchText=", this.b, ", isFocused=", ", filterButtonCount=");
        sbR.append(this.d);
        sbR.append(", filterChipsVisibility=");
        sbR.append(this.e);
        sbR.append(", isInMoreMapMode=");
        sbR.append(this.f);
        sbR.append(", searchResultsBottomSheetExpandedRatio=");
        sbR.append(this.g);
        sbR.append(", isClearBoundaryButtonVisible=");
        sbR.append(this.h);
        sbR.append(", selectedSearchCategoryFilterIds=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeFloat(this.g);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeStringList(this.i);
    }
}
