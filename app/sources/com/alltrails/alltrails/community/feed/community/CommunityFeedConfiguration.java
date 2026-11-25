package com.alltrails.alltrails.community.feed.community;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cvt;
import defpackage.jg3;
import defpackage.rr4;
import defpackage.sh5;
import defpackage.si3;
import defpackage.u;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "Landroid/os/Parcelable;", "Timeline", "MyFeed", "Local", "ProfileFeed", "Single", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Local;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$MyFeed;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$ProfileFeed;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Single;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Timeline;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CommunityFeedConfiguration extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$MyFeed;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class MyFeed implements CommunityFeedConfiguration {
        public static final MyFeed b = new MyFeed();
        public static final Parcelable.Creator<MyFeed> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<MyFeed> {
            @Override // android.os.Parcelable.Creator
            public final MyFeed createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return MyFeed.b;
            }

            @Override // android.os.Parcelable.Creator
            public final MyFeed[] newArray(int i) {
                return new MyFeed[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$ProfileFeed;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ProfileFeed implements CommunityFeedConfiguration {
        public static final Parcelable.Creator<ProfileFeed> CREATOR = new a();
        public final long b;
        public final boolean c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<ProfileFeed> {
            @Override // android.os.Parcelable.Creator
            public final ProfileFeed createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ProfileFeed(parcel.readLong(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final ProfileFeed[] newArray(int i) {
                return new ProfileFeed[i];
            }
        }

        public ProfileFeed(long j, boolean z) {
            this.b = j;
            this.c = z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProfileFeed)) {
                return false;
            }
            ProfileFeed profileFeed = (ProfileFeed) obj;
            return this.b == profileFeed.b && this.c == profileFeed.c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + (Long.hashCode(this.b) * 31);
        }

        public final String toString() {
            StringBuilder sbV = rr4.v("ProfileFeed(userRemoteId=", this.b, ", isFirstParty=", this.c);
            sbV.append(")");
            return sbV.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Single;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Single implements CommunityFeedConfiguration {
        public static final Parcelable.Creator<Single> CREATOR = new a();
        public final long b;
        public final boolean c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Single> {
            @Override // android.os.Parcelable.Creator
            public final Single createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Single(parcel.readLong(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final Single[] newArray(int i) {
                return new Single[i];
            }
        }

        public Single(long j, boolean z) {
            this.b = j;
            this.c = z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Single)) {
                return false;
            }
            Single single = (Single) obj;
            return this.b == single.b && this.c == single.c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + (Long.hashCode(this.b) * 31);
        }

        public final String toString() {
            StringBuilder sbV = rr4.v("Single(userRemoteId=", this.b, ", isFirstParty=", this.c);
            sbV.append(")");
            return sbV.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Timeline;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Timeline implements CommunityFeedConfiguration {
        public static final Timeline b = new Timeline();
        public static final Parcelable.Creator<Timeline> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Timeline> {
            @Override // android.os.Parcelable.Creator
            public final Timeline createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Timeline.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Timeline[] newArray(int i) {
                return new Timeline[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration$Local;", "Lcom/alltrails/alltrails/community/feed/community/CommunityFeedConfiguration;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Local implements CommunityFeedConfiguration {
        public static final Parcelable.Creator<Local> CREATOR = new a();
        public final String b;
        public final boolean c;
        public final boolean d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Local> {
            @Override // android.os.Parcelable.Creator
            public final Local createFromParcel(Parcel parcel) {
                parcel.getClass();
                Parcelable.Creator<Local> creator = Local.CREATOR;
                String string = parcel.readString();
                if (string == null) {
                    string = null;
                }
                return new Local(string, cvt.C(parcel), cvt.C(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final Local[] newArray(int i) {
                return new Local[i];
            }
        }

        public /* synthetic */ Local(String str, boolean z, int i) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) == 0);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0016  */
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Local)) {
                return false;
            }
            Local local = (Local) obj;
            String str = local.b;
            String str2 = this.b;
            if (str2 == null) {
                if (str == null) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else if (str == null) {
                zEquals = false;
            } else {
                zEquals = str2.equals(str);
            }
            return zEquals && this.c == local.c && this.d == local.d;
        }

        public final int hashCode() {
            String str = this.b;
            return Boolean.hashCode(this.d) + jg3.b((str == null ? 0 : str.hashCode()) * 31, 31, this.c);
        }

        public final String toString() {
            String str = this.b;
            return u.m(")", sh5.r(this.c, "Local(feedLocationId=", str == null ? "null" : si3.P(str), ", showSearch=", ", nearby="), this.d);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            String str = this.b;
            if (str == null) {
                str = null;
            }
            parcel.writeString(str);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        }

        public Local(String str, boolean z, boolean z2) {
            this.b = str;
            this.c = z;
            this.d = z2;
        }
    }
}
