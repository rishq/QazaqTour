package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, d2 = {"Lzy9;", "", "", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "Lr15;", "b", "Lr15;", "getData", "()Lr15;", "data", "c", "getGroupType", "groupType", DateTokenConverter.CONVERTER_KEY, "getRelationId", "relationId", "QazaqTour:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class zy9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("data")
    private final r15 data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("group_type")
    private final String groupType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("relation_id")
    private final String relationId;

    public zy9(r15 r15Var, String str, String str2) {
        String type = bz9.REPORT.getType();
        type.getClass();
        str.getClass();
        str2.getClass();
        this.type = type;
        this.data = r15Var;
        this.groupType = str;
        this.relationId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy9)) {
            return false;
        }
        zy9 zy9Var = (zy9) obj;
        return Intrinsics.f(this.type, zy9Var.type) && Intrinsics.f(this.data, zy9Var.data) && Intrinsics.f(this.groupType, zy9Var.groupType) && Intrinsics.f(this.relationId, zy9Var.relationId);
    }

    public final int hashCode() {
        return this.relationId.hashCode() + fbu.a((this.data.hashCode() + (this.type.hashCode() * 31)) * 31, 31, this.groupType);
    }

    public final String toString() {
        String str = this.type;
        r15 r15Var = this.data;
        String str2 = this.groupType;
        String str3 = this.relationId;
        StringBuilder sb = new StringBuilder("EditItemRequest(type=");
        sb.append(str);
        sb.append(", data=");
        sb.append(r15Var);
        sb.append(", groupType=");
        return rr4.r(sb, str2, ", relationId=", str3, ")");
    }
}
