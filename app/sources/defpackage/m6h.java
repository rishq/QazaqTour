package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum m6h {
    NON_STABLE_DECLARED(false, false),
    STABLE_DECLARED(true, false),
    NON_STABLE_SYNTHESIZED(false, true),
    STABLE_SYNTHESIZED(true, true);

    public final boolean isStable;
    public final boolean isSynthesized;

    m6h(boolean z, boolean z2) {
        this.isStable = z;
        this.isSynthesized = z2;
    }

    public static m6h get(boolean z, boolean z2) {
        m6h m6hVar;
        if (z) {
            m6hVar = z2 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
        } else {
            m6hVar = z2 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
        }
        if (m6hVar != null) {
            return m6hVar;
        }
        k530.f("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        return null;
    }
}
