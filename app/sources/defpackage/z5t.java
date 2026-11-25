package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum z5t {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    public static final y5t Companion = new y5t();
    public final String b;

    z5t(String str) {
        this.b = str;
    }

    public final String getDescription() {
        return this.b;
    }

    public final boolean isIgnore() {
        return this == IGNORE;
    }

    public final boolean isWarning() {
        return this == WARN;
    }
}
