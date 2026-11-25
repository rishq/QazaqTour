package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lk5k;", "", "", "a", "J", "getBegin", "()J", "begin", "b", "Ljava/lang/Long;", "getEnd", "()Ljava/lang/Long;", "end", "Lj5k;", "c", "Lj5k;", "getType", "()Lj5k;", LinkHeader.Parameters.Type, "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", ContentType.Message.TYPE, "e", "getSourceId", "sourceId", "Lqsy;", "f", "Lqsy;", "getTileId", "()Lqsy;", "tileId", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@v39
public final /* data */ class k5k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("begin")
    private final long begin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("end")
    private final Long end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final j5k type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(ContentType.Message.TYPE)
    private final String message;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("source-id")
    private final String sourceId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("tile-id")
    private final qsy tileId;

    public k5k(long j, Long l, j5k j5kVar, String str, String str2, qsy qsyVar) {
        j5kVar.getClass();
        str.getClass();
        this.begin = j;
        this.end = l;
        this.type = j5kVar;
        this.message = str;
        this.sourceId = str2;
        this.tileId = qsyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5k)) {
            return false;
        }
        k5k k5kVar = (k5k) obj;
        return this.begin == k5kVar.begin && Intrinsics.f(this.end, k5kVar.end) && this.type == k5kVar.type && Intrinsics.f(this.message, k5kVar.message) && Intrinsics.f(this.sourceId, k5kVar.sourceId) && Intrinsics.f(this.tileId, k5kVar.tileId);
    }

    public final int hashCode() {
        return ((fbu.a((this.type.hashCode() + (((Long.hashCode(this.begin) * 31) + (this.end == null ? 0 : this.end.hashCode())) * 31)) * 31, 31, this.message) + (this.sourceId == null ? 0 : this.sourceId.hashCode())) * 31) + (this.tileId != null ? this.tileId.hashCode() : 0);
    }

    public final String toString() {
        return "MapLoadingErrorEventData(begin=" + this.begin + ", end=" + this.end + ", type=" + this.type + ", message=" + this.message + ", sourceId=" + this.sourceId + ", tileId=" + this.tileId + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
