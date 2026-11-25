package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lv6;", "", "", "Lv6$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "lists", "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class v6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("lists")
    private final List<a> lists;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lv6$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "b", "ownerId", "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("ownerId")
        private final Long ownerId;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getOwnerId() {
            return this.ownerId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.ownerId, aVar.ownerId);
        }

        public final int hashCode() {
            return ((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.ownerId != null ? this.ownerId.hashCode() : 0);
        }

        public final String toString() {
            return "ReturnedList(id=" + this.id + ", ownerId=" + this.ownerId + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLists() {
        return this.lists;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v6) && Intrinsics.f(this.lists, ((v6) obj).lists);
    }

    public final int hashCode() {
        if (this.lists == null) {
            return 0;
        }
        return this.lists.hashCode();
    }

    public final String toString() {
        return yjx.j("AcceptLinkInvitationApiModel(lists=", ")", this.lists);
    }
}
