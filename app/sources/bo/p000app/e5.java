package bo.p000app;

import com.braze.models.IPutIntoJson;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007HÖ\u0003¨\u0006\u0010"}, d2 = {"Lbo/app/e5;", "Lcom/braze/models/IPutIntoJson;", "", "toString", "e", "", "hashCode", "", "other", "", "equals", "Ljava/util/UUID;", "sessionIdUuid", "<init>", "(Ljava/util/UUID;)V", "a", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class e5 implements IPutIntoJson<String> {
    public static final a d = new a(null);
    private final UUID b;
    private final String c;

    public e5(UUID uuid) {
        uuid.getClass();
        this.b = uuid;
        String string = uuid.toString();
        string.getClass();
        this.c = string;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
    public String getKey() {
        return this.c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof e5) && Intrinsics.f(this.b, ((e5) other).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\b"}, d2 = {"Lbo/app/e5$a;", "", "Lbo/app/e5;", "a", "", "sessionId", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e5 a(String sessionId) {
            sessionId.getClass();
            UUID uuidFromString = UUID.fromString(sessionId);
            uuidFromString.getClass();
            return new e5(uuidFromString);
        }

        private a() {
        }

        public final e5 a() {
            UUID uuidRandomUUID = UUID.randomUUID();
            uuidRandomUUID.getClass();
            return new e5(uuidRandomUUID);
        }
    }
}
