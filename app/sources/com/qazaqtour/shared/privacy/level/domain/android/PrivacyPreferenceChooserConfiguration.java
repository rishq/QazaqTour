package com.qazaqtour.shared.privacy.level.domain.android;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import defpackage.t7r;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration;", "Landroid/os/Parcelable;", "Default", "List", "Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration$Default;", "Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration$List;", "shared-privacy-level-domain-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface PrivacyPreferenceChooserConfiguration extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration$List;", "Landroid/os/Parcelable;", "Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration;", "shared-privacy-level-domain-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class List implements Parcelable, PrivacyPreferenceChooserConfiguration {
        public static final Parcelable.Creator<List> CREATOR = new a();
        public final PrivacyPreferenceType b;
        public final com.qazaqtour.invalid.localmunity.service.privacy.a c;
        public final Long d;
        public final t7r e;
        public final boolean f;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<List> {
            @Override // android.os.Parcelable.Creator
            public final List createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new List((PrivacyPreferenceType) parcel.readSerializable(), (com.qazaqtour.invalid.localmunity.service.privacy.a) parcel.readSerializable(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), t7r.valueOf(parcel.readString()), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final List[] newArray(int i) {
                return new List[i];
            }
        }

        public List(PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar, Long l, t7r t7rVar, boolean z) {
            privacyPreferenceType.getClass();
            aVar.getClass();
            t7rVar.getClass();
            this.b = privacyPreferenceType;
            this.c = aVar;
            this.d = l;
            this.e = t7rVar;
            this.f = z;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: I0, reason: from getter */
        public final Long getD() {
            return this.d;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: K0, reason: from getter */
        public final com.qazaqtour.invalid.localmunity.service.privacy.a getC() {
            return this.c;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: X, reason: from getter */
        public final t7r getE() {
            return this.e;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            return Intrinsics.f(this.b, list.b) && Intrinsics.f(this.c, list.c) && Intrinsics.f(this.d, list.d) && this.e == list.e && this.f == list.f;
        }

        public final int hashCode() {
            int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
            Long l = this.d;
            return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31);
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: r, reason: from getter */
        public final PrivacyPreferenceType getB() {
            return this.b;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("List(preference=");
            sb.append(this.b);
            sb.append(", currentLevel=");
            sb.append(this.c);
            sb.append(", contentId=");
            sb.append(this.d);
            sb.append(", submitAction=");
            sb.append(this.e);
            sb.append(", isCollaborative=");
            return u.m(")", sb, this.f);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeSerializable(this.b);
            parcel.writeSerializable(this.c);
            Long l = this.d;
            if (l == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l.longValue());
            }
            parcel.writeString(this.e.name());
            parcel.writeInt(this.f ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: I0 */
    Long getD();

    /* JADX INFO: renamed from: K0 */
    com.qazaqtour.invalid.localmunity.service.privacy.a getC();

    /* JADX INFO: renamed from: X */
    t7r getE();

    /* JADX INFO: renamed from: r */
    PrivacyPreferenceType getB();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration$Default;", "Landroid/os/Parcelable;", "Lcom/qazaqtour/shared/privacy/level/domain/android/PrivacyPreferenceChooserConfiguration;", "shared-privacy-level-domain-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Default implements Parcelable, PrivacyPreferenceChooserConfiguration {
        public static final Parcelable.Creator<Default> CREATOR = new a();
        public final PrivacyPreferenceType b;
        public final com.qazaqtour.invalid.localmunity.service.privacy.a c;
        public final Long d;
        public final t7r e;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Default> {
            @Override // android.os.Parcelable.Creator
            public final Default createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Default((PrivacyPreferenceType) parcel.readSerializable(), (com.qazaqtour.invalid.localmunity.service.privacy.a) parcel.readSerializable(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), t7r.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final Default[] newArray(int i) {
                return new Default[i];
            }
        }

        public Default(PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar, Long l, t7r t7rVar) {
            privacyPreferenceType.getClass();
            aVar.getClass();
            t7rVar.getClass();
            this.b = privacyPreferenceType;
            this.c = aVar;
            this.d = l;
            this.e = t7rVar;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: I0, reason: from getter */
        public final Long getD() {
            return this.d;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: K0, reason: from getter */
        public final com.qazaqtour.invalid.localmunity.service.privacy.a getC() {
            return this.c;
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: X, reason: from getter */
        public final t7r getE() {
            return this.e;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Default)) {
                return false;
            }
            Default r5 = (Default) obj;
            return Intrinsics.f(this.b, r5.b) && Intrinsics.f(this.c, r5.c) && Intrinsics.f(this.d, r5.d) && this.e == r5.e;
        }

        public final int hashCode() {
            int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
            Long l = this.d;
            return this.e.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
        }

        @Override // com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration
        /* JADX INFO: renamed from: r, reason: from getter */
        public final PrivacyPreferenceType getB() {
            return this.b;
        }

        public final String toString() {
            return "Default(preference=" + this.b + ", currentLevel=" + this.c + ", contentId=" + this.d + ", submitAction=" + this.e + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeSerializable(this.b);
            parcel.writeSerializable(this.c);
            Long l = this.d;
            if (l == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l.longValue());
            }
            parcel.writeString(this.e.name());
        }

        public /* synthetic */ Default(PrivacyPreferenceType privacyPreferenceType, com.qazaqtour.invalid.localmunity.service.privacy.a aVar, Long l) {
            this(privacyPreferenceType, aVar, l, t7r.Apply);
        }
    }
}
