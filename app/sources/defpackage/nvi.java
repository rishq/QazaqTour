package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lnvi;", "", "", "Lkvi;", "a", "Ljava/util/List;", "()Ljava/util/List;", "sessions", "", "b", "Ljava/lang/String;", "getResponseMessage", "()Ljava/lang/String;", "responseMessage", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class nvi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("sessions")
    private final List<kvi> sessions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(ContentType.Message.TYPE)
    private final String responseMessage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getSessions() {
        return this.sessions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nvi)) {
            return false;
        }
        nvi nviVar = (nvi) obj;
        return Intrinsics.f(this.sessions, nviVar.sessions) && Intrinsics.f(this.responseMessage, nviVar.responseMessage);
    }

    public final int hashCode() {
        return this.responseMessage.hashCode() + (this.sessions.hashCode() * 31);
    }

    public final String toString() {
        return "LiveShareSessionResponse(sessions=" + this.sessions + ", responseMessage=" + this.responseMessage + ")";
    }
}
