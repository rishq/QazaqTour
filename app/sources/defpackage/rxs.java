package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rxs extends lwx implements Function2 {
    public Throwable h;
    public int i;
    public byte j;
    public final /* synthetic */ qxs k;
    public final /* synthetic */ Context l;
    public final /* synthetic */ nlj m;
    public final /* synthetic */ uhl n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxs(qxs qxsVar, Context context, nlj nljVar, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.k = qxsVar;
        this.l = context;
        this.m = nljVar;
        this.n = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new rxs(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((rxs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[PHI: r0 r3 r13
  0x006a: PHI (r0v4 int) = (r0v14 int), (r0v15 int) binds: [B:22:0x0068, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r3v3 java.lang.Throwable) = (r3v5 java.lang.Throwable), (r3v6 java.lang.Throwable) binds: [B:22:0x0068, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r13v14 'this' rxs) = (r13v17 'this' rxs), (r13v18 'this' rxs) binds: [B:22:0x0068, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x00e4, blocks: (B:26:0x007b, B:29:0x0084), top: B:85:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf A[Catch: all -> 0x00db, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00db, blocks: (B:40:0x00a3, B:41:0x00ad, B:44:0x00bf, B:47:0x00cd, B:53:0x00d7, B:42:0x00ae, B:46:0x00c1), top: B:93:0x00a3, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1 A[Catch: all -> 0x00d4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:42:0x00ae, B:46:0x00c1), top: B:87:0x00ae, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:93:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxs.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
