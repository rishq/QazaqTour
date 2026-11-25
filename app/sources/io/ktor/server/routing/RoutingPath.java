package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.ebu;
import defpackage.fmt;
import defpackage.p1d;
import defpackage.y9a;
import defpackage.zlv;
import io.ktor.http.CodecsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/ktor/server/routing/RoutingPath;", "", "", "Lio/ktor/server/routing/RoutingPathSegment;", "parts", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getParts", "()Ljava/util/List;", "Companion", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingPath {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RoutingPath root = new RoutingPath(y9a.b);
    private final List<RoutingPathSegment> parts;

    private RoutingPath(List<RoutingPathSegment> list) {
        this.parts = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$0(RoutingPathSegment routingPathSegment) {
        routingPathSegment.getClass();
        return routingPathSegment.getValue();
    }

    public final List<RoutingPathSegment> getParts() {
        return this.parts;
    }

    public String toString() {
        return CollectionsKt.b0(this.parts, "/", null, null, new fmt((byte) 10), 30);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/server/routing/RoutingPath$Companion;", "", "<init>", "()V", "", "path", "Lio/ktor/server/routing/RoutingPath;", "parse", "(Ljava/lang/String;)Lio/ktor/server/routing/RoutingPath;", "root", "Lio/ktor/server/routing/RoutingPath;", "getRoot", "()Lio/ktor/server/routing/RoutingPath;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parse$lambda$0(String str) {
            str.getClass();
            return str.length() > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RoutingPathSegment parse$lambda$1(String str) {
            str.getClass();
            return (StringsKt.M(str, CoreConstants.CURLY_LEFT) && StringsKt.M(str, CoreConstants.CURLY_RIGHT)) ? new RoutingPathSegment(str, RoutingPathSegmentKind.Parameter) : new RoutingPathSegment(CodecsKt.decodeURLPart$default(str, 0, 0, null, 7, null), RoutingPathSegmentKind.Constant);
        }

        public final RoutingPath getRoot() {
            return RoutingPath.root;
        }

        public final RoutingPath parse(String path) {
            path.getClass();
            return path.equals("/") ? getRoot() : new RoutingPath(zlv.r(zlv.o(new p1d(StringsKt.d0(path, new String[]{"/"}), true, new ebu((byte) 0)), new ebu((byte) 1))), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ RoutingPath(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }
}
