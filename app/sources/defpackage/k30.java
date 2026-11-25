package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b%\u0010\u000f¨\u0006&"}, d2 = {"Lk30;", "Lm30;", "", "bitfieldPosition", "", "description", "displayPriority", "name", LinkHeader.Parameters.Type, "uid", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lk30;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getBitfieldPosition", "Ljava/lang/String;", "getDescription", "getDisplayPriority", "getName", "getType", "getUid", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class k30 implements m30 {

    @SerializedName("bitfieldPosition")
    private final Integer bitfieldPosition;

    @SerializedName("description")
    private final String description;

    @SerializedName("displayPriority")
    private final Integer displayPriority;

    @SerializedName("name")
    private final String name;

    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    @SerializedName("uid")
    private final String uid;

    public k30(Integer num, String str, Integer num2, String str2, String str3, String str4) {
        this.bitfieldPosition = num;
        this.description = str;
        this.displayPriority = num2;
        this.name = str2;
        this.type = str3;
        this.uid = str4;
    }

    public static /* synthetic */ k30 copy$default(k30 k30Var, Integer num, String str, Integer num2, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = k30Var.bitfieldPosition;
        }
        if ((i & 2) != 0) {
            str = k30Var.description;
        }
        if ((i & 4) != 0) {
            num2 = k30Var.displayPriority;
        }
        if ((i & 8) != 0) {
            str2 = k30Var.name;
        }
        if ((i & 16) != 0) {
            str3 = k30Var.type;
        }
        if ((i & 32) != 0) {
            str4 = k30Var.uid;
        }
        String str5 = str3;
        String str6 = str4;
        return k30Var.copy(num, str, num2, str2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getBitfieldPosition() {
        return this.bitfieldPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDisplayPriority() {
        return this.displayPriority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final k30 copy(Integer bitfieldPosition, String description, Integer displayPriority, String name, String type, String uid) {
        return new k30(bitfieldPosition, description, displayPriority, name, type, uid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof k30)) {
            return false;
        }
        k30 k30Var = (k30) other;
        return Intrinsics.f(this.bitfieldPosition, k30Var.bitfieldPosition) && Intrinsics.f(this.description, k30Var.description) && Intrinsics.f(this.displayPriority, k30Var.displayPriority) && Intrinsics.f(this.name, k30Var.name) && Intrinsics.f(this.type, k30Var.type) && Intrinsics.f(this.uid, k30Var.uid);
    }

    public final Integer getBitfieldPosition() {
        return this.bitfieldPosition;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getDisplayPriority() {
        return this.displayPriority;
    }

    public final String getName() {
        return this.name;
    }

    @Override // defpackage.m30
    public String getType() {
        return this.type;
    }

    @Override // defpackage.m30
    public String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return ((((((((((this.bitfieldPosition == null ? 0 : this.bitfieldPosition.hashCode()) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.displayPriority == null ? 0 : this.displayPriority.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.uid != null ? this.uid.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.bitfieldPosition;
        String str = this.description;
        Integer num2 = this.displayPriority;
        String str2 = this.name;
        String str3 = this.type;
        String str4 = this.uid;
        StringBuilder sb = new StringBuilder("Obstacle(bitfieldPosition=");
        sb.append(num);
        sb.append(", description=");
        sb.append(str);
        sb.append(", displayPriority=");
        h18.r(sb, num2, ", name=", str2, ", type=");
        return rr4.r(sb, str3, ", uid=", str4, ")");
    }
}
