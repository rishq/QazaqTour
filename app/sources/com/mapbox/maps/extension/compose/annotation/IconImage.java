package com.mapbox.maps.extension.compose.annotation;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import defpackage.u;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mapbox/maps/extension/compose/annotation/IconImage;", "Landroid/os/Parcelable;", "extension-compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IconImage implements Parcelable {
    public static final Parcelable.Creator<IconImage> CREATOR = new a();
    public final String b;
    public final Bitmap c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<IconImage> {
        @Override // android.os.Parcelable.Creator
        public final IconImage createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new IconImage((Bitmap) parcel.readParcelable(IconImage.class.getClassLoader()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final IconImage[] newArray(int i) {
            return new IconImage[i];
        }
    }

    public IconImage(Bitmap bitmap, String str) {
        this.b = str;
        this.c = bitmap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IconImage)) {
            return false;
        }
        IconImage iconImage = (IconImage) obj;
        return Intrinsics.f(iconImage.b, this.b) && Intrinsics.f(iconImage.c, this.c);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IconImage(");
        String strValueOf = this.b;
        if (strValueOf == null) {
            strValueOf = String.valueOf(this.c);
        }
        return u.o(sb, strValueOf, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
    }
}
