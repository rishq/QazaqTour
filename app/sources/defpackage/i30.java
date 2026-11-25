package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b$\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r¨\u0006&"}, d2 = {"Li30;", "Lm30;", "", "description", "name", "uid", "", "bitfieldPosition", "displayPriority", LinkHeader.Parameters.Type, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Li30;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getName", "getUid", "Ljava/lang/Integer;", "getBitfieldPosition", "getDisplayPriority", "getType", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class i30 implements m30 {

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

    public /* synthetic */ i30(String str, String str2, String str3, Integer num, Integer num2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ i30 copy$default(i30 i30Var, String str, String str2, String str3, Integer num, Integer num2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = i30Var.description;
        }
        if ((i & 2) != 0) {
            str2 = i30Var.name;
        }
        if ((i & 4) != 0) {
            str3 = i30Var.uid;
        }
        if ((i & 8) != 0) {
            num = i30Var.bitfieldPosition;
        }
        if ((i & 16) != 0) {
            num2 = i30Var.displayPriority;
        }
        if ((i & 32) != 0) {
            str4 = i30Var.type;
        }
        Integer num3 = num2;
        String str5 = str4;
        return i30Var.copy(str, str2, str3, num, num3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBitfieldPosition() {
        return this.bitfieldPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDisplayPriority() {
        return this.displayPriority;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final i30 copy(String description, String name, String uid, Integer bitfieldPosition, Integer displayPriority, String type) {
        return new i30(description, name, uid, bitfieldPosition, displayPriority, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i30)) {
            return false;
        }
        i30 i30Var = (i30) other;
        return Intrinsics.f(this.description, i30Var.description) && Intrinsics.f(this.name, i30Var.name) && Intrinsics.f(this.uid, i30Var.uid) && Intrinsics.f(this.bitfieldPosition, i30Var.bitfieldPosition) && Intrinsics.f(this.displayPriority, i30Var.displayPriority) && Intrinsics.f(this.type, i30Var.type);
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
        return ((((((((((this.description == null ? 0 : this.description.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.uid == null ? 0 : this.uid.hashCode())) * 31) + (this.bitfieldPosition == null ? 0 : this.bitfieldPosition.hashCode())) * 31) + (this.displayPriority == null ? 0 : this.displayPriority.hashCode())) * 31) + (this.type != null ? this.type.hashCode() : 0);
    }

    public String toString() {
        String str = this.description;
        String str2 = this.name;
        String str3 = this.uid;
        Integer num = this.bitfieldPosition;
        Integer num2 = this.displayPriority;
        String str4 = this.type;
        StringBuilder sbW = rr4.w("ConditionOption(description=", str, ", name=", str2, ", uid=");
        h18.u(sbW, str3, ", bitfieldPosition=", num, ", displayPriority=");
        sbW.append(num2);
        sbW.append(", type=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public i30(String str, String str2, String str3, Integer num, Integer num2, String str4) {
        this.description = str;
        this.name = str2;
        this.uid = str3;
        this.bitfieldPosition = num;
        this.displayPriority = num2;
        this.type = str4;
    }
}
