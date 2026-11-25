package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lqrt;", "", "Lbmt$e$b;", "a", "Lbmt$e$b;", "getType", "()Lbmt$e$b;", LinkHeader.Parameters.Type, "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class qrt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final bmt.e.b type;

    public qrt(int i) {
        bmt.e.b bVar = bmt.e.b.Upvote;
        bVar.getClass();
        this.type = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qrt) && this.type == ((qrt) obj).type;
    }

    public final int hashCode() {
        return this.type.hashCode();
    }

    public final String toString() {
        return "ReviewVoteRequest(type=" + this.type + ")";
    }

    public qrt() {
        this(0);
    }
}
