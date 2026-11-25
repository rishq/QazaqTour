package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class qau {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[pau.values().length];
        try {
            iArr[pau.Hike.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pau.RoadBike.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pau.MountainBike.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pau.ScenicDrive.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[pau.OffroadDrive.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
