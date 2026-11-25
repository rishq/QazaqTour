package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum jo {
    BANNER(0),
    INTERSTITIAL(1),
    REWARDED(2),
    REWARDED_INTERSTITIAL(3),
    NATIVE(4),
    APP_OPEN_AD(6);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    jo(int i) {
        this.b = i;
    }

    public static jo getAdFormat(int i) {
        for (jo joVar : values()) {
            if (joVar.getValue() == i) {
                return joVar;
            }
        }
        return null;
    }

    public int getValue() {
        return this.b;
    }
}
