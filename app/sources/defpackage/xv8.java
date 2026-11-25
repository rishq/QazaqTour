package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum xv8 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    xv8(int i) {
        this.b = i;
    }

    public static xv8 determineFrom(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int getId() {
        return this.b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.b);
    }
}
