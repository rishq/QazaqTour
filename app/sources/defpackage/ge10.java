package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ge10 {
    public static final we1 f = new we1(0.0f);
    public final wd20 a;
    public long b = Long.MIN_VALUE;
    public we1 c = f;
    public boolean d;
    public float e;

    public ge10(te1 te1Var) {
        this.a = te1Var.a(szr.e);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x003a, PHI: r0 r2 r4 r13
  0x007d: PHI (r0v16 kotlin.jvm.functions.Function1) = (r0v9 kotlin.jvm.functions.Function1), (r0v17 kotlin.jvm.functions.Function1) binds: [B:29:0x0075, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r2v5 kotlin.jvm.functions.Function0) = (r2v3 kotlin.jvm.functions.Function0), (r2v6 kotlin.jvm.functions.Function0) binds: [B:29:0x0075, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r4v4 fe10) = (r4v2 fe10), (r4v5 fe10) binds: [B:29:0x0075, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:29:0x0075, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a8, B:30:0x007d, B:33:0x008b, B:38:0x00af, B:41:0x00ba), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a8, B:30:0x007d, B:33:0x008b, B:38:0x00af, B:41:0x00ba), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8 A[Catch: all -> 0x003a, PHI: r0 r2 r4 r13
  0x00a8: PHI (r0v17 kotlin.jvm.functions.Function1) = (r0v16 kotlin.jvm.functions.Function1), (r0v20 kotlin.jvm.functions.Function1) binds: [B:34:0x00a5, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r2v6 kotlin.jvm.functions.Function0) = (r2v5 kotlin.jvm.functions.Function0), (r2v8 kotlin.jvm.functions.Function0) binds: [B:34:0x00a5, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r4v5 fe10) = (r4v4 fe10), (r4v7 fe10) binds: [B:34:0x00a5, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r13v2 float) = (r13v1 float), (r13v4 float) binds: [B:34:0x00a5, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a8, B:30:0x007d, B:33:0x008b, B:38:0x00af, B:41:0x00ba), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00af A[Catch: all -> 0x003a, PHI: r0 r2 r4
  0x00af: PHI (r0v12 kotlin.jvm.functions.Function1) = (r0v16 kotlin.jvm.functions.Function1), (r0v17 kotlin.jvm.functions.Function1) binds: [B:32:0x008a, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r2v4 kotlin.jvm.functions.Function0) = (r2v5 kotlin.jvm.functions.Function0), (r2v6 kotlin.jvm.functions.Function0) binds: [B:32:0x008a, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r4v3 fe10) = (r4v4 fe10), (r4v5 fe10) binds: [B:32:0x008a, B:37:0x00ad] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a8, B:30:0x007d, B:33:0x008b, B:38:0x00af, B:41:0x00ba), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a8, B:30:0x007d, B:33:0x008b, B:38:0x00af, B:41:0x00ba), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a5 -> B:36:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.lr r17, defpackage.ga r18, defpackage.yk6 r19) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge10.a(lr, ga, yk6):java.lang.Object");
    }
}
