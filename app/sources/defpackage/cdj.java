package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum cdj implements zen {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    cdj(int i) {
        this.b = i;
    }

    @Override // defpackage.zen
    public int getNumber() {
        return this.b;
    }
}
