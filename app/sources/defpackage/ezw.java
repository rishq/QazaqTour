package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum ezw {
    INFO("info"),
    DEBUG("debug"),
    WARNING("warning"),
    ERROR("error"),
    CRITICAL("critical");

    public final String b;

    ezw(String str) {
        this.b = str;
    }

    public final String getValue() {
        return this.b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
