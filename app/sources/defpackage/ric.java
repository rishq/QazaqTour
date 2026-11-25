package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ric {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[af0.values().length];
        try {
            iArr[af0.Feed.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[af0.LocationFeed.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[af0.MyPosts.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[af0.IndividualFirstPartyPost.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[af0.IndividualThirdPartyPost.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[af0.ThirdPartyProfilePosts.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[af0.Unknown.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
    }
}
