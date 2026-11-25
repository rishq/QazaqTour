package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class q55 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[wdi.values().length];
        try {
            iArr[wdi.Accept.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[wdi.Block.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[wdi.Deny.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[wdi.Dismiss.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[wdi.Retract.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[wdi.RequestFollow.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[wdi.RequestFollowBack.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[wdi.Unfollow.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[wdi.Unblock.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[wdi.RemoveFollower.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        a = iArr;
        int[] iArr2 = new int[opd.values().length];
        try {
            iArr2[opd.Follow.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[opd.Unfollow.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr3 = new int[gr10.values().length];
        try {
            iArr3[gr10.Accept.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[gr10.Block.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[gr10.Deny.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[gr10.Dismiss.ordinal()] = 4;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr3[gr10.Retract.ordinal()] = 5;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[gr10.RequestFollow.ordinal()] = 6;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[gr10.RequestFollowBack.ordinal()] = 7;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr3[gr10.Unfollow.ordinal()] = 8;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr3[gr10.Unblock.ordinal()] = 9;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr3[gr10.RemoveFollower.ordinal()] = 10;
        } catch (NoSuchFieldError unused22) {
        }
        b = iArr3;
    }
}
