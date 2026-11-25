package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mnl implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ mnl(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object b(Object obj, Continuation continuation) {
        ccm ccmVar;
        if (continuation instanceof ccm) {
            ccmVar = (ccm) continuation;
            int i = ccmVar.i;
            if ((i & Level.ALL_INT) != 0) {
                ccmVar.i = i - Level.ALL_INT;
            } else {
                ccmVar = new ccm(this, continuation);
            }
        } else {
            ccmVar = new ccm(this, continuation);
        }
        Object obj2 = ccmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ccmVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            if (((cpx) obj) != null) {
                ccmVar.i = 1;
                if (this.c.emit(obj, ccmVar) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object d(Object obj, Continuation continuation) {
        ecm ecmVar;
        if (continuation instanceof ecm) {
            ecmVar = (ecm) continuation;
            int i = ecmVar.i;
            if ((i & Level.ALL_INT) != 0) {
                ecmVar.i = i - Level.ALL_INT;
            } else {
                ecmVar = new ecm(this, continuation);
            }
        } else {
            ecmVar = new ecm(this, continuation);
        }
        Object obj2 = ecmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ecmVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            if (((Boolean) obj).booleanValue()) {
                ecmVar.i = 1;
                if (this.c.emit(obj, ecmVar) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0199  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0221  */
    /* JADX WARN: Code duplicated, block: B:150:0x0227  */
    /* JADX WARN: Code duplicated, block: B:158:0x023b  */
    /* JADX WARN: Code duplicated, block: B:164:0x024f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0296  */
    /* JADX WARN: Code duplicated, block: B:184:0x0299  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:191:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:194:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:198:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:211:0x0305  */
    /* JADX WARN: Code duplicated, block: B:219:0x031b  */
    /* JADX WARN: Code duplicated, block: B:235:0x035d  */
    /* JADX WARN: Code duplicated, block: B:257:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:282:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:298:0x0449  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0494  */
    /* JADX WARN: Code duplicated, block: B:344:0x04db  */
    /* JADX WARN: Code duplicated, block: B:363:0x051a  */
    /* JADX WARN: Code duplicated, block: B:382:0x0566  */
    /* JADX WARN: Code duplicated, block: B:398:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:416:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:432:0x0629  */
    /* JADX WARN: Code duplicated, block: B:456:0x0679  */
    /* JADX WARN: Code duplicated, block: B:472:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:492:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:508:0x073c  */
    /* JADX WARN: Code duplicated, block: B:529:0x078d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:530:0x078f  */
    /* JADX WARN: Code duplicated, block: B:531:0x0794  */
    /* JADX WARN: Code duplicated, block: B:533:0x079c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:547:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:565:0x080c  */
    /* JADX WARN: Code duplicated, block: B:581:0x084f  */
    /* JADX WARN: Code duplicated, block: B:599:0x0890  */
    /* JADX WARN: Code duplicated, block: B:615:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:631:0x0915  */
    /* JADX WARN: Code duplicated, block: B:647:0x0956  */
    /* JADX WARN: Code duplicated, block: B:665:0x099b  */
    /* JADX WARN: Code duplicated, block: B:685:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:711:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0245 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:? A[LOOP:4: B:162:0x0249->B:725:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0115, code lost:
    
        if ((r11 instanceof defpackage.mn9) != false) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [x8g] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v75 */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instruction units count: 2640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mnl.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ mnl(add addVar, Object obj, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
