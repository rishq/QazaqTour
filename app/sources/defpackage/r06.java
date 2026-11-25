package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class r06 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[u26.values().length];
        try {
            iArr[u26.BlockedBy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[u26.Blocking.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[u26.ContactOf.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[u26.FollowRequested.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[u26.FollowRequestedBy.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[u26.Following.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[u26.SuggestedFollow.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[u26.FollowedBy.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[u26.Dismissed.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[u26.IsContactOf.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[wdi.values().length];
        try {
            iArr2[wdi.Dismiss.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[wdi.RequestFollow.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[wdi.RequestFollowBack.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[wdi.Block.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr2[wdi.Unblock.ordinal()] = 5;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr2[wdi.Unfollow.ordinal()] = 6;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr2[wdi.Retract.ordinal()] = 7;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr2[wdi.Accept.ordinal()] = 8;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr2[wdi.Deny.ordinal()] = 9;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr2[wdi.RemoveFollower.ordinal()] = 10;
        } catch (NoSuchFieldError unused20) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
