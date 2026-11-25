package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lqsy;", "", "", "a", "J", "getZoom", "()J", "zoom", "b", "getX", "x", "c", "getY", "y", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@v39
public final /* data */ class qsy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("z")
    private final long zoom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("x")
    private final long x;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("y")
    private final long y;

    public qsy(long j, long j2, long j3) {
        this.zoom = j;
        this.x = j2;
        this.y = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsy)) {
            return false;
        }
        qsy qsyVar = (qsy) obj;
        return this.zoom == qsyVar.zoom && this.x == qsyVar.x && this.y == qsyVar.y;
    }

    public final int hashCode() {
        return Long.hashCode(this.y) + u.b(Long.hashCode(this.zoom) * 31, 31, this.x);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TileID(zoom=");
        sb.append(this.zoom);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        return u.n(sb, this.y, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
