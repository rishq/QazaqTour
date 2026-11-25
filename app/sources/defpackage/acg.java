package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class acg {
    public static final a Companion;
    private static final acg None;
    private final long entityId;
    private final p6q entityType;

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new a(defaultConstructorMarker);
        None = new acg(p6q.NONE, v9q.m658constructorimpl(0L), defaultConstructorMarker);
    }

    private acg(p6q p6qVar, long j) {
        p6qVar.getClass();
        this.entityType = p6qVar;
        this.entityId = j;
    }

    /* JADX INFO: renamed from: copy-rhBdv2s$default, reason: not valid java name */
    public static /* synthetic */ acg m14copyrhBdv2s$default(acg acgVar, p6q p6qVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            p6qVar = acgVar.entityType;
        }
        if ((i & 2) != 0) {
            j = acgVar.entityId;
        }
        return acgVar.m16copyrhBdv2s(p6qVar, j);
    }

    public final p6q component1() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component2-niHc3yM, reason: not valid java name */
    public final long m15component2niHc3yM() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: copy-rhBdv2s, reason: not valid java name */
    public final acg m16copyrhBdv2s(p6q p6qVar, long j) {
        p6qVar.getClass();
        return new acg(p6qVar, j, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acg)) {
            return false;
        }
        acg acgVar = (acg) obj;
        return this.entityType == acgVar.entityType && v9q.m660equalsimpl0(this.entityId, acgVar.entityId);
    }

    /* JADX INFO: renamed from: getEntityId-niHc3yM, reason: not valid java name */
    public final long m17getEntityIdniHc3yM() {
        return this.entityId;
    }

    public final p6q getEntityType() {
        return this.entityType;
    }

    public int hashCode() {
        return v9q.m661hashCodeimpl(this.entityId) + (this.entityType.hashCode() * 31);
    }

    public String toString() {
        return "ImageMetadata(entityType=" + this.entityType + ", entityId=" + v9q.m662toStringimpl(this.entityId) + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final acg getNone() {
            return acg.None;
        }

        private a() {
        }
    }

    public /* synthetic */ acg(p6q p6qVar, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(p6qVar, j);
    }
}
