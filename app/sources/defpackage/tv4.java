package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tv4 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public Object i;
    public Object j;
    public Object k;
    public byte l;
    public Object m;
    public final /* synthetic */ Object n;
    public long o;
    public Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(erq erqVar, long j, k9d k9dVar, al0 al0Var, List list, op0 op0Var, Continuation continuation) {
        super(2, continuation);
        this.m = erqVar;
        this.o = j;
        this.n = k9dVar;
        this.j = al0Var;
        this.k = list;
        this.p = op0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new tv4((bw4) this.m, continuation, (bw4) obj2, this.o, (pw4) this.p);
            case 1:
                return new tv4((bw4) this.m, continuation, (bw4) obj2, this.o);
            case 2:
                tv4 tv4Var = new tv4((m7h) this.m, (yq7) obj2, (Function2) this.j, (jg7) this.p, continuation);
                tv4Var.k = obj;
                return tv4Var;
            case 3:
                return new tv4((erq) this.m, this.o, (k9d) obj2, (al0) this.j, (List) this.k, (op0) this.p, continuation);
            default:
                tv4 tv4Var2 = new tv4((String) obj2, (add) this.j, (tnt) this.p, this.o, continuation);
                tv4Var2.k = obj;
                return tv4Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((tv4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0229  */
    /* JADX WARN: Code duplicated, block: B:106:0x023b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0240  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0259  */
    /* JADX WARN: Code duplicated, block: B:115:0x025c  */
    /* JADX WARN: Code duplicated, block: B:116:0x025f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0263  */
    /* JADX WARN: Code duplicated, block: B:119:0x0266  */
    /* JADX WARN: Code duplicated, block: B:122:0x026d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0274  */
    /* JADX WARN: Code duplicated, block: B:126:0x027c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0287  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:160:0x033c A[LOOP:1: B:160:0x033c->B:322:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:164:0x035e  */
    /* JADX WARN: Code duplicated, block: B:231:0x04e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:234:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:238:0x0516  */
    /* JADX WARN: Code duplicated, block: B:240:0x0529  */
    /* JADX WARN: Code duplicated, block: B:248:0x0555 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x055c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x055e  */
    /* JADX WARN: Code duplicated, block: B:253:0x0561  */
    /* JADX WARN: Code duplicated, block: B:256:0x056f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0586  */
    /* JADX WARN: Code duplicated, block: B:265:0x0594  */
    /* JADX WARN: Code duplicated, block: B:271:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:272:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:274:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:275:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:277:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:278:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:280:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:281:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:284:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:285:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:287:0x05df  */
    /* JADX WARN: Code duplicated, block: B:288:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:290:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:291:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:293:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:295:0x0605  */
    /* JADX WARN: Code duplicated, block: B:296:0x0612  */
    /* JADX WARN: Code duplicated, block: B:298:0x0615  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:300:0x062e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0634  */
    /* JADX WARN: Code duplicated, block: B:303:0x064c  */
    /* JADX WARN: Code duplicated, block: B:305:0x0651  */
    /* JADX WARN: Code duplicated, block: B:306:0x0655  */
    /* JADX WARN: Code duplicated, block: B:308:0x065f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:310:0x0668  */
    /* JADX WARN: Code duplicated, block: B:325:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0581 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x05a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015d  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v12 java.lang.Object, still in use, count: 2, list:
          (r13v12 java.lang.Object) from 0x011f: PHI (r13 I:??) = (r13v9 java.lang.Object), (r13v12 java.lang.Object) binds: [B:49:0x011e, B:319:0x011f] A[DONT_GENERATE, DONT_INLINE]
          (r13v12 java.lang.Object) from 0x0113: CHECK_CAST (ilq) (r13v12 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 1676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, long j, pw4 pw4Var) {
        super(2, continuation);
        this.m = bw4Var;
        this.n = bw4Var2;
        this.o = j;
        this.p = pw4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(m7h m7hVar, yq7 yq7Var, Function2 function2, jg7 jg7Var, Continuation continuation) {
        super(2, continuation);
        this.m = m7hVar;
        this.n = yq7Var;
        this.j = function2;
        this.p = jg7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, long j) {
        super(2, continuation);
        this.m = bw4Var;
        this.n = bw4Var2;
        this.o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(String str, add addVar, tnt tntVar, long j, Continuation continuation) {
        super(2, continuation);
        this.n = str;
        this.j = addVar;
        this.p = tntVar;
        this.o = j;
    }
}
