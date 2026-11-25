package com.alltrails.alltrails.community.connections.integrations.permission;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.k530;
import defpackage.we0;
import defpackage.ye0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig;", "Landroid/os/Parcelable;", "Contacts", "Facebook", "Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig$Contacts;", "Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig$Facebook;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ConnectionIntegrationsFragmentConfig extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig$Contacts;", "Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig;", "Landroid/os/Parcelable;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Contacts implements ConnectionIntegrationsFragmentConfig, Parcelable {
        public static final Parcelable.Creator<Contacts> CREATOR = new a();
        public final we0 b;
        public final Uri c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Contacts> {
            @Override // android.os.Parcelable.Creator
            public final Contacts createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Contacts(we0.valueOf(parcel.readString()), (Uri) parcel.readParcelable(Contacts.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final Contacts[] newArray(int i) {
                return new Contacts[i];
            }
        }

        public Contacts(we0 we0Var, Uri uri) {
            we0Var.getClass();
            this.b = we0Var;
            this.c = uri;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Contacts)) {
                return false;
            }
            Contacts contacts = (Contacts) obj;
            return this.b == contacts.b && Intrinsics.f(this.c, contacts.c);
        }

        public final int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            Uri uri = this.c;
            return iHashCode + (uri == null ? 0 : uri.hashCode());
        }

        public final String toString() {
            return "Contacts(analyticsLocation=" + this.b + ", pickedContactsUri=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b.name());
            parcel.writeParcelable(this.c, i);
        }

        @Override // com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig
        /* JADX INFO: renamed from: z, reason: from getter */
        public final we0 getB() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig$Facebook;", "Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectionIntegrationsFragmentConfig;", "Landroid/os/Parcelable;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Facebook implements ConnectionIntegrationsFragmentConfig, Parcelable {
        public static final Parcelable.Creator<Facebook> CREATOR = new a();
        public final we0 b;
        public final String c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Facebook> {
            @Override // android.os.Parcelable.Creator
            public final Facebook createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Facebook(we0.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Facebook[] newArray(int i) {
                return new Facebook[i];
            }
        }

        public Facebook(we0 we0Var, String str) {
            we0Var.getClass();
            this.b = we0Var;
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
            if (!(obj instanceof Facebook)) {
                return false;
            }
            Facebook facebook = (Facebook) obj;
            return this.b == facebook.b && Intrinsics.f(this.c, facebook.c);
        }

        public final int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            String str = this.c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "Facebook(analyticsLocation=" + this.b + ", token=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b.name());
            parcel.writeString(this.c);
        }

        @Override // com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig
        /* JADX INFO: renamed from: z, reason: from getter */
        public final we0 getB() {
            return this.b;
        }
    }

    default ye0 T0() {
        if (this instanceof Contacts) {
            return ye0.PhoneContacts;
        }
        if (this instanceof Facebook) {
            return ye0.Facebook;
        }
        k530.a();
        return null;
    }

    /* JADX INFO: renamed from: z */
    we0 getB();
}
