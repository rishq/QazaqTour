package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJD\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0005\u0010\u000eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010\f¨\u0006!"}, d2 = {"Lna9;", "", "", "name", "", "isConnected", "", "permissions", "activityPrivacyDefault", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)Lna9;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Z", "Ljava/util/List;", "getPermissions", "getActivityPrivacyDefault", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class na9 {

    @SerializedName("activityPrivacyDefault")
    private final String activityPrivacyDefault;

    @SerializedName("isConnected")
    private final boolean isConnected;

    @SerializedName("name")
    private final String name;

    @SerializedName("permissions")
    private final List<String> permissions;

    public /* synthetic */ na9(String str, boolean z, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ na9 copy$default(na9 na9Var, String str, boolean z, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = na9Var.name;
        }
        if ((i & 2) != 0) {
            z = na9Var.isConnected;
        }
        if ((i & 4) != 0) {
            list = na9Var.permissions;
        }
        if ((i & 8) != 0) {
            str2 = na9Var.activityPrivacyDefault;
        }
        return na9Var.copy(str, z, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final List<String> component3() {
        return this.permissions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActivityPrivacyDefault() {
        return this.activityPrivacyDefault;
    }

    public final na9 copy(String name, boolean isConnected, List<String> permissions, String activityPrivacyDefault) {
        return new na9(name, isConnected, permissions, activityPrivacyDefault);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof na9)) {
            return false;
        }
        na9 na9Var = (na9) other;
        return Intrinsics.f(this.name, na9Var.name) && this.isConnected == na9Var.isConnected && Intrinsics.f(this.permissions, na9Var.permissions) && Intrinsics.f(this.activityPrivacyDefault, na9Var.activityPrivacyDefault);
    }

    public final String getActivityPrivacyDefault() {
        return this.activityPrivacyDefault;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public int hashCode() {
        return ((jg3.b((this.name == null ? 0 : this.name.hashCode()) * 31, 31, this.isConnected) + (this.permissions == null ? 0 : this.permissions.hashCode())) * 31) + (this.activityPrivacyDefault != null ? this.activityPrivacyDefault.hashCode() : 0);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    public String toString() {
        String str = this.name;
        boolean z = this.isConnected;
        List<String> list = this.permissions;
        String str2 = this.activityPrivacyDefault;
        StringBuilder sbR = sh5.r(z, "DeviceIntegration(name=", str, ", isConnected=", ", permissions=");
        sbR.append(list);
        sbR.append(", activityPrivacyDefault=");
        sbR.append(str2);
        sbR.append(")");
        return sbR.toString();
    }

    public na9(String str, boolean z, List<String> list, String str2) {
        this.name = str;
        this.isConnected = z;
        this.permissions = list;
        this.activityPrivacyDefault = str2;
    }

    public na9() {
        this(null, false, null, null, 15, null);
    }
}
