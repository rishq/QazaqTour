package com.qazaqtour.qazaqtour.ui.user.profile.photo;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.jg3;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/profile/photo/ProfilePhotoConfiguration;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ProfilePhotoConfiguration implements Parcelable {
    public static final Parcelable.Creator<ProfilePhotoConfiguration> CREATOR = new a();
    public final long b;
    public final boolean c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ProfilePhotoConfiguration> {
        @Override // android.os.Parcelable.Creator
        public final ProfilePhotoConfiguration createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ProfilePhotoConfiguration(parcel.readLong(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final ProfilePhotoConfiguration[] newArray(int i) {
            return new ProfilePhotoConfiguration[i];
        }
    }

    public ProfilePhotoConfiguration(long j, String str, boolean z) {
        this.b = j;
        this.c = z;
        this.d = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfilePhotoConfiguration)) {
            return false;
        }
        ProfilePhotoConfiguration profilePhotoConfiguration = (ProfilePhotoConfiguration) obj;
        return this.b == profilePhotoConfiguration.b && this.c == profilePhotoConfiguration.c && Intrinsics.f(this.d, profilePhotoConfiguration.d);
    }

    public final int hashCode() {
        int iB = jg3.b(Long.hashCode(this.b) * 31, 31, this.c);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.q(rr4.v("ProfilePhotoConfiguration(userRemoteId=", this.b, ", isFirstParty=", this.c), ", userUuid=", this.d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeString(this.d);
    }
}
