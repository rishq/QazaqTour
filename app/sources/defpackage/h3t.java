package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h3t {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[r6q.values().length];
        try {
            iArr[r6q.ActivityPhotos.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[r6q.TrailDetails.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[r6q.UserProfilePhotos.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[r6q.PhotoStory.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
