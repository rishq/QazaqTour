package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l7z {
    public static final long a = b3j.F(0, 0, 0, 0);
    public static final /* synthetic */ int b = 0;

    public static final int a(long j, huh huhVar) {
        if ((Long.MIN_VALUE & j) != 0 && huhVar != huh.Ltr) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int b(long j, huh huhVar) {
        if ((Long.MIN_VALUE & j) == 0 || huhVar == huh.Ltr) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int c(long j) {
        return ((int) (j >> 45)) & 32767;
    }

    public static final int d(long j) {
        return ((int) (j >> 15)) & 32767;
    }
}
