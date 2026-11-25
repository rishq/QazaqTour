package com.alltrails.alltrails.community.feedpages.tabs;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.alltrails.R;
import defpackage.cvt;
import defpackage.si3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab;", "Landroid/os/Parcelable;", "CommunityFeed", "FollowingFeed", "MyPosts", "You", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$CommunityFeed;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$FollowingFeed;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$MyPosts;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$You;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CommunityTab extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$CommunityFeed;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class CommunityFeed implements CommunityTab {
        public static final Parcelable.Creator<CommunityFeed> CREATOR = new a();
        public final String b;
        public final boolean c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<CommunityFeed> {
            @Override // android.os.Parcelable.Creator
            public final CommunityFeed createFromParcel(Parcel parcel) {
                parcel.getClass();
                Parcelable.Creator<CommunityFeed> creator = CommunityFeed.CREATOR;
                String string = parcel.readString();
                if (string == null) {
                    string = null;
                }
                return new CommunityFeed(string, cvt.C(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final CommunityFeed[] newArray(int i) {
                return new CommunityFeed[i];
            }
        }

        public CommunityFeed(String str, boolean z) {
            this.b = str;
            this.c = z;
        }

        @Override // com.alltrails.alltrails.community.feedpages.tabs.CommunityTab
        public final int a0() {
            return R.string.community;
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
            if (!(obj instanceof CommunityFeed)) {
                return false;
            }
            CommunityFeed communityFeed = (CommunityFeed) obj;
            String str = communityFeed.b;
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
            return zEquals && this.c == communityFeed.c;
        }

        public final int hashCode() {
            String str = this.b;
            return Boolean.hashCode(this.c) + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            String str = this.b;
            return "CommunityFeed(feedLocationId=" + (str == null ? "null" : si3.P(str)) + ", showSearch=" + this.c + ")";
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
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$FollowingFeed;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FollowingFeed implements CommunityTab {
        public static final FollowingFeed b = new FollowingFeed();
        public static final Parcelable.Creator<FollowingFeed> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<FollowingFeed> {
            @Override // android.os.Parcelable.Creator
            public final FollowingFeed createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return FollowingFeed.b;
            }

            @Override // android.os.Parcelable.Creator
            public final FollowingFeed[] newArray(int i) {
                return new FollowingFeed[i];
            }
        }

        @Override // com.alltrails.alltrails.community.feedpages.tabs.CommunityTab
        public final int a0() {
            return R.string.following_feed;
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
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$MyPosts;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class MyPosts implements CommunityTab {
        public static final MyPosts b = new MyPosts();
        public static final Parcelable.Creator<MyPosts> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<MyPosts> {
            @Override // android.os.Parcelable.Creator
            public final MyPosts createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return MyPosts.b;
            }

            @Override // android.os.Parcelable.Creator
            public final MyPosts[] newArray(int i) {
                return new MyPosts[i];
            }
        }

        @Override // com.alltrails.alltrails.community.feedpages.tabs.CommunityTab
        public final int a0() {
            return R.string.my_posts;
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
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab$You;", "Lcom/alltrails/alltrails/community/feedpages/tabs/CommunityTab;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class You implements CommunityTab {
        public static final You b = new You();
        public static final Parcelable.Creator<You> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<You> {
            @Override // android.os.Parcelable.Creator
            public final You createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return You.b;
            }

            @Override // android.os.Parcelable.Creator
            public final You[] newArray(int i) {
                return new You[i];
            }
        }

        @Override // com.alltrails.alltrails.community.feedpages.tabs.CommunityTab
        public final int a0() {
            return R.string.you;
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

    int a0();
}
