package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\b\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Lx9q;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "Lx9q$b;", "b", "Lx9q$b;", DateTokenConverter.CONVERTER_KEY, "()Lx9q$b;", "user", "Lx9q$a;", "c", "Lx9q$a;", "()Lx9q$a;", "metadata", "", "Ljava/lang/String;", "()Ljava/lang/String;", "thumbHash", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class x9q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user")
    private final b user;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("metadata")
    private final a metadata;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("thumbHash")
    private final String thumbHash;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lx9q$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "cursor", "created", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("cursor")
        private final String cursor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("created")
        private final String created;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCreated() {
            return this.created;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.cursor, aVar.cursor) && Intrinsics.f(this.created, aVar.created);
        }

        public final int hashCode() {
            return ((this.cursor == null ? 0 : this.cursor.hashCode()) * 31) + (this.created != null ? this.created.hashCode() : 0);
        }

        public final String toString() {
            return u.k("Metadata(cursor=", this.cursor, ", created=", this.created, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\n¨\u0006\u0011"}, d2 = {"Lx9q$b;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", "()Ljava/lang/String;", "firstName", "c", "lastName", DateTokenConverter.CONVERTER_KEY, "getUuid", "uuid", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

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

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.id, bVar.id) && Intrinsics.f(this.firstName, bVar.firstName) && Intrinsics.f(this.lastName, bVar.lastName) && Intrinsics.f(this.uuid, bVar.uuid);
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
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getThumbHash() {
        return this.thumbHash;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getUser() {
        return this.user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9q)) {
            return false;
        }
        x9q x9qVar = (x9q) obj;
        return Intrinsics.f(this.id, x9qVar.id) && Intrinsics.f(this.user, x9qVar.user) && Intrinsics.f(this.metadata, x9qVar.metadata) && Intrinsics.f(this.thumbHash, x9qVar.thumbHash);
    }

    public final int hashCode() {
        return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.thumbHash != null ? this.thumbHash.hashCode() : 0);
    }

    public final String toString() {
        return "PhotoResponse(id=" + this.id + ", user=" + this.user + ", metadata=" + this.metadata + ", thumbHash=" + this.thumbHash + ")";
    }
}
