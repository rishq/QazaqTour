package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class w2m {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[uhs.values().length];
        try {
            iArr[uhs.KeepScreenOn.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[uhs.TurnByTurn.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[uhs.AutoPause.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[uhs.WrongTurnAlert.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[uhs.AudioAlerts.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
