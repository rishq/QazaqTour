package defpackage;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gh10 extends lwx implements Function2 {
    public Serializable h;
    public Object i;
    public Object j;
    public Serializable k;
    public y1x l;
    public long m;
    public int n;
    public byte o;
    public /* synthetic */ Object p;
    public final /* synthetic */ e6x q;
    public final /* synthetic */ ch10 r;
    public final /* synthetic */ els s;
    public final /* synthetic */ dls t;
    public final /* synthetic */ hh10 u;
    public final /* synthetic */ igu v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh10(e6x e6xVar, ch10 ch10Var, els elsVar, dls dlsVar, hh10 hh10Var, igu iguVar, Continuation continuation) {
        super(2, continuation);
        this.q = e6xVar;
        this.r = ch10Var;
        this.s = elsVar;
        this.t = dlsVar;
        this.u = hh10Var;
        this.v = iguVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        gh10 gh10Var = new gh10(this.q, this.r, this.s, this.t, this.u, this.v, continuation);
        gh10Var.p = obj;
        return gh10Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f2 A[Catch: all -> 0x00ca, Exception -> 0x0466, TRY_LEAVE, TryCatch #12 {Exception -> 0x0466, blocks: (B:100:0x02ea, B:102:0x02f2), top: B:248:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0358  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a2 A[Catch: all -> 0x0413, Exception -> 0x0419, TRY_LEAVE, TryCatch #38 {Exception -> 0x0419, all -> 0x0413, blocks: (B:124:0x039a, B:126:0x03a2), top: B:282:0x039a }] */
    /* JADX WARN: Code duplicated, block: B:128:0x03c2 A[Catch: all -> 0x038c, Exception -> 0x0392, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x038c, blocks: (B:117:0x0388, B:128:0x03c2, B:130:0x03d8), top: B:268:0x0388 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x0404 A[PHI: r0 r1
  0x0404: PHI (r0v10 java.lang.Object) = (r0v14 java.lang.Object), (r0v80 java.lang.Object) binds: [B:219:0x0549, B:141:0x0402] A[DONT_GENERATE, DONT_INLINE]
  0x0404: PHI (r1v21 java.io.File) = (r1v25 java.io.File), (r1v71 java.io.File) binds: [B:219:0x0549, B:141:0x0402] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x0421  */
    /* JADX WARN: Code duplicated, block: B:268:0x0388 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b0 A[Catch: all -> 0x0030, Exception -> 0x0491, TRY_ENTER, TryCatch #6 {all -> 0x0030, blocks: (B:7:0x0024, B:217:0x0528, B:90:0x0296, B:95:0x02b6, B:171:0x0454, B:174:0x045f, B:94:0x02b0, B:84:0x0273, B:86:0x027b, B:88:0x0290), top: B:239:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00d2: MOVE (r28 I:??[long, double]) = (r11 I:??[long, double]) (LINE:211), block:B:32:0x00cf */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00d6: MOVE (r7 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:215), block:B:32:0x00cf */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0054: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:85), block:B:15:0x0054 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00d4: MOVE (r12 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:213), block:B:32:0x00cf */
    /* JADX WARN: Type inference failed for: r0v27, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v55, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3, types: [els, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r14v4, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22, types: [els] */
    /* JADX WARN: Type inference failed for: r1v3, types: [els] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68, types: [els] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0358 -> B:23:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 1402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh10.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
