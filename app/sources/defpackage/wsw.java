package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lwsw;", "", "", "a", "J", "getBegin", "()J", "begin", "b", "Ljava/lang/Long;", "getEnd", "()Ljava/lang/Long;", "end", "", "c", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lxsw;", DateTokenConverter.CONVERTER_KEY, "Lxsw;", "getType", "()Lxsw;", LinkHeader.Parameters.Type, "", "e", "Ljava/lang/Boolean;", "getLoaded", "()Ljava/lang/Boolean;", "loaded", "Lqsy;", "f", "Lqsy;", "getTileID", "()Lqsy;", "tileID", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@v39
public final /* data */ class wsw {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("begin")
    private final long begin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("end")
    private final Long end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final xsw type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("loaded")
    private final Boolean loaded;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("tile-id")
    private final qsy tileID;

    public wsw(long j, Long l, String str, xsw xswVar, Boolean bool, qsy qsyVar) {
        str.getClass();
        xswVar.getClass();
        this.begin = j;
        this.end = l;
        this.id = str;
        this.type = xswVar;
        this.loaded = bool;
        this.tileID = qsyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wsw)) {
            return false;
        }
        wsw wswVar = (wsw) obj;
        return this.begin == wswVar.begin && Intrinsics.f(this.end, wswVar.end) && Intrinsics.f(this.id, wswVar.id) && this.type == wswVar.type && Intrinsics.f(this.loaded, wswVar.loaded) && Intrinsics.f(this.tileID, wswVar.tileID);
    }

    public final int hashCode() {
        return ((((this.type.hashCode() + fbu.a(((Long.hashCode(this.begin) * 31) + (this.end == null ? 0 : this.end.hashCode())) * 31, 31, this.id)) * 31) + (this.loaded == null ? 0 : this.loaded.hashCode())) * 31) + (this.tileID != null ? this.tileID.hashCode() : 0);
    }

    public final String toString() {
        return "SourceDataLoadedEventData(begin=" + this.begin + ", end=" + this.end + ", id=" + this.id + ", type=" + this.type + ", loaded=" + this.loaded + ", tileID=" + this.tileID + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
