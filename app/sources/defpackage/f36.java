package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f36 {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends f36 {
        private final long userId;

        public a(long j) {
            super(null);
            this.userId = j;
        }

        public static /* synthetic */ a copy$default(a aVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = aVar.userId;
            }
            return aVar.copy(j);
        }

        public final long component1() {
            return this.userId;
        }

        public final a copy(long j) {
            return new a(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.userId == ((a) obj).userId;
        }

        public final long getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return Long.hashCode(this.userId);
        }

        public String toString() {
            return d6e.j(this.userId, "Error(userId=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b extends f36 {
        private final long userId;

        public b(long j) {
            super(null);
            this.userId = j;
        }

        public static /* synthetic */ b copy$default(b bVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = bVar.userId;
            }
            return bVar.copy(j);
        }

        public final long component1() {
            return this.userId;
        }

        public final b copy(long j) {
            return new b(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.userId == ((b) obj).userId;
        }

        public final long getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return Long.hashCode(this.userId);
        }

        public String toString() {
            return d6e.j(this.userId, "Load(userId=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class c extends f36 {
        private final uz5 connection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(uz5 uz5Var) {
            super(null);
            uz5Var.getClass();
            this.connection = uz5Var;
        }

        public static /* synthetic */ c copy$default(c cVar, uz5 uz5Var, int i, Object obj) {
            if ((i & 1) != 0) {
                uz5Var = cVar.connection;
            }
            return cVar.copy(uz5Var);
        }

        public final uz5 component1() {
            return this.connection;
        }

        public final c copy(uz5 uz5Var) {
            uz5Var.getClass();
            return new c(uz5Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.f(this.connection, ((c) obj).connection);
        }

        public final uz5 getConnection() {
            return this.connection;
        }

        public int hashCode() {
            return this.connection.hashCode();
        }

        public String toString() {
            return "Patch(connection=" + this.connection + ")";
        }
    }

    public /* synthetic */ f36(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final long getUserRemoteId() {
        if (this instanceof c) {
            return ((c) this).getConnection().getUser().getRemoteId();
        }
        if (this instanceof b) {
            return ((b) this).getUserId();
        }
        if (this instanceof a) {
            return ((a) this).getUserId();
        }
        k530.a();
        return 0L;
    }

    private f36() {
    }
}
