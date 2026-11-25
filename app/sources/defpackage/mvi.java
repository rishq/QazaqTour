package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lmvi;", "", "", "Lcti;", "a", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "messages", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class mvi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("msg_objects")
    private final List<cti> messages;

    public mvi(List list) {
        list.getClass();
        this.messages = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mvi) && Intrinsics.f(this.messages, ((mvi) obj).messages);
    }

    public final int hashCode() {
        return this.messages.hashCode();
    }

    public final String toString() {
        return yjx.j("LiveShareSessionMessageCreateRequest(messages=", ")", this.messages);
    }
}
