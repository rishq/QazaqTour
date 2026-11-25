package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum ag1 {
    NO_ARGUMENTS(3),
    UNLESS_EMPTY(2),
    ALWAYS_PARENTHESIZED(true, true);

    public final boolean b;
    public final boolean c;

    /* synthetic */ ag1(int i) {
        this((i & 1) == 0, false);
    }

    public final boolean getIncludeAnnotationArguments() {
        return this.b;
    }

    public final boolean getIncludeEmptyAnnotationArguments() {
        return this.c;
    }

    ag1(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }
}
