package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class dov {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[eov.values().length];
        try {
            iArr[eov.Hiking.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[eov.MountainBiking.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[eov.OffRoadDriving.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[eov.RoadBiking.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[eov.ScenicDriving.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[eov.Walking.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[eov.Running.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[eov.TrailRunning.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[eov.Backpacking.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[eov.Camping.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[eov.BikeTouring.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[eov.Unknown.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        a = iArr;
    }
}
