package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f4t extends lwx implements Function2 {
    public k4t h;
    public els i;
    public double j;
    public double k;
    public double l;
    public double m;
    public int n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ k4t q;
    public final /* synthetic */ double r;
    public final /* synthetic */ double s;
    public final /* synthetic */ double t;
    public final /* synthetic */ double u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4t(k4t k4tVar, double d, double d2, double d3, double d4, Continuation continuation) {
        super(2, continuation);
        this.q = k4tVar;
        this.r = d;
        this.s = d2;
        this.t = d3;
        this.u = d4;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        f4t f4tVar = new f4t(this.q, this.r, this.s, this.t, this.u, continuation);
        f4tVar.p = obj;
        return f4tVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f4t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cc A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00da A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e6 A[Catch: all -> 0x002c, TRY_ENTER, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0111 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x011d A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:37:0x012b A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0021, B:19:0x00ae, B:20:0x00c6, B:22:0x00cc, B:24:0x00da, B:28:0x00e6, B:30:0x0119, B:32:0x011d, B:37:0x012b, B:39:0x012f, B:15:0x0077, B:46:0x0150, B:47:0x0163, B:29:0x0111, B:13:0x003c), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ac -> B:19:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
