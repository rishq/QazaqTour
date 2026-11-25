package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.braze.support.BrazeLogger;
import defpackage.ndx;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0005\u0007B5\b\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¨\u0006\u0017"}, d2 = {"Lbo/app/p0;", "", "", "toString", "Lbo/app/p0$b;", "a", "Lbo/app/w1;", "b", "Lbo/app/e5;", "c", "Lbo/app/z1;", DateTokenConverter.CONVERTER_KEY, "", "hashCode", "other", "", "equals", "commandType", "brazeEvent", "sessionId", "brazeRequest", "<init>", "(Lbo/app/p0$b;Lbo/app/w1;Lbo/app/e5;Lbo/app/z1;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class p0 {
    public static final a e = new a(null);
    public final b a;
    public final w1 b;
    public final e5 c;
    public final z1 d;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbo/app/p0$b;", "", "<init>", "(Ljava/lang/String;I)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public enum b {
        ADD_PENDING_BRAZE_EVENT,
        ADD_BRAZE_EVENT,
        FLUSH_PENDING_BRAZE_EVENTS,
        ADD_REQUEST
    }

    public /* synthetic */ p0(b bVar, w1 w1Var, e5 e5Var, z1 z1Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? null : w1Var, (i & 4) != 0 ? null : e5Var, (i & 8) != 0 ? null : z1Var);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final w1 getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final e5 getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final z1 getD() {
        return this.d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) other;
        return this.a == p0Var.a && Intrinsics.f(this.b, p0Var.b) && Intrinsics.f(this.c, p0Var.c) && Intrinsics.f(this.d, p0Var.d);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w1 w1Var = this.b;
        int iHashCode2 = (iHashCode + (w1Var == null ? 0 : w1Var.hashCode())) * 31;
        e5 e5Var = this.c;
        int iHashCode3 = (iHashCode2 + (e5Var == null ? 0 : e5Var.hashCode())) * 31;
        z1 z1Var = this.d;
        return iHashCode3 + (z1Var != null ? z1Var.hashCode() : 0);
    }

    public String toString() {
        return ndx.c("\n            commandType = " + this.a + "\n            brazeEvent = " + this.b + "\n            sessionId = " + this.c + "\n            brazeRequest = " + this.d + "\n        ");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¨\u0006\r"}, d2 = {"Lbo/app/p0$a;", "", "Lbo/app/w1;", "event", "Lbo/app/p0;", "a", "b", "Lbo/app/e5;", "sessionId", "Lbo/app/z1;", "request", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        /* JADX INFO: renamed from: bo.app.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class C0025a extends unh implements Function0<String> {
            public static final C0025a b = new C0025a();

            public C0025a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "There should be a session ID here";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p0 a(e5 sessionId) {
            if (sessionId == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, C0025a.b, 3, (Object) null);
            }
            return new p0(b.FLUSH_PENDING_BRAZE_EVENTS, null, sessionId, null, 10, null);
        }

        public final p0 b(w1 event) {
            event.getClass();
            return new p0(b.ADD_PENDING_BRAZE_EVENT, event, null, null, 12, null);
        }

        private a() {
        }

        public final p0 a(w1 event) {
            event.getClass();
            return new p0(b.ADD_BRAZE_EVENT, event, null, null, 12, null);
        }

        public final p0 a(z1 request) {
            request.getClass();
            return new p0(b.ADD_REQUEST, null, null, request, 6, null);
        }
    }

    private p0(b bVar, w1 w1Var, e5 e5Var, z1 z1Var) {
        this.a = bVar;
        this.b = w1Var;
        this.c = e5Var;
        this.d = z1Var;
    }
}
