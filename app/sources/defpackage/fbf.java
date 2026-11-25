package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0003\u0010\u000b¨\u0006\u0013"}, d2 = {"Lfbf;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "imgUrl", "Lfbf$a;", "Lfbf$a;", DateTokenConverter.CONVERTER_KEY, "()Lfbf$a;", "user", "createdAt", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class fbf {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("imgUrl")
    private final String imgUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("user")
    private final a user;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("createdAt")
    private final String createdAt;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lfbf$a;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", "()Ljava/lang/String;", "firstName", "c", "lastName", DateTokenConverter.CONVERTER_KEY, "uuid", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("firstName")
        private final String firstName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("lastName")
        private final String lastName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("uuid")
        private final String uuid;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.firstName, aVar.firstName) && Intrinsics.f(this.lastName, aVar.lastName) && Intrinsics.f(this.uuid, aVar.uuid);
        }

        public final int hashCode() {
            return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.uuid != null ? this.uuid.hashCode() : 0);
        }

        public final String toString() {
            Long l = this.id;
            String str = this.firstName;
            return rr4.r(hza.g("User(id=", l, ", firstName=", str, ", lastName="), this.lastName, ", uuid=", this.uuid, ")");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getUser() {
        return this.user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbf)) {
            return false;
        }
        fbf fbfVar = (fbf) obj;
        return Intrinsics.f(this.id, fbfVar.id) && Intrinsics.f(this.imgUrl, fbfVar.imgUrl) && Intrinsics.f(this.user, fbfVar.user) && Intrinsics.f(this.createdAt, fbfVar.createdAt);
    }

    public final int hashCode() {
        return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.imgUrl == null ? 0 : this.imgUrl.hashCode())) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.createdAt != null ? this.createdAt.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.id;
        String str = this.imgUrl;
        a aVar = this.user;
        String str2 = this.createdAt;
        StringBuilder sbG = hza.g("GuidePhotoApiModel(id=", l, ", imgUrl=", str, ", user=");
        sbG.append(aVar);
        sbG.append(", createdAt=");
        sbG.append(str2);
        sbG.append(")");
        return sbG.toString();
    }
}
