package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lu6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(mu6 mu6Var, ku6 ku6Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.l = mu6Var;
        this.n = ku6Var;
        this.q = str;
        this.r = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (b) {
            case 0:
                return new lu6((mu6) this.l, (ku6) this.n, (String) obj3, (String) obj2, continuation);
            case 1:
                lu6 lu6Var = new lu6((ka7) obj3, (a) obj2, continuation);
                lu6Var.p = obj;
                return lu6Var;
            case 2:
                lu6 lu6Var2 = new lu6(this.p, obj3, obj2, continuation, (byte) 2);
                lu6Var2.o = obj;
                return lu6Var2;
            case 3:
                return new lu6(this.p, obj3, obj2, continuation, (byte) 3);
            default:
                return new lu6((TrailDetailsActivity) obj3, (String) this.o, (vlz) obj2, continuation);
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
        return ((lu6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0293 A[PHI: r0 r1 r2 r3 r4
  0x0293: PHI (r0v85 b40) = (r0v78 b40), (r0v89 b40) binds: [B:155:0x0441, B:100:0x0290] A[DONT_GENERATE, DONT_INLINE]
  0x0293: PHI (r1v77 t60) = (r1v72 t60), (r1v81 t60) binds: [B:155:0x0441, B:100:0x0290] A[DONT_GENERATE, DONT_INLINE]
  0x0293: PHI (r2v69 un2) = (r2v62 un2), (r2v72 un2) binds: [B:155:0x0441, B:100:0x0290] A[DONT_GENERATE, DONT_INLINE]
  0x0293: PHI (r3v54 r7s) = (r3v49 r7s), (r3v57 r7s) binds: [B:155:0x0441, B:100:0x0290] A[DONT_GENERATE, DONT_INLINE]
  0x0293: PHI (r4v43 e7s) = (r4v40 e7s), (r4v46 e7s) binds: [B:155:0x0441, B:100:0x0290] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x02f5 A[PHI: r0 r1 r2 r3 r4
  0x02f5: PHI (r0v61 t60) = (r0v56 t60), (r0v65 t60) binds: [B:135:0x03b3, B:110:0x02f2] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r1v61 b40) = (r1v54 b40), (r1v65 b40) binds: [B:135:0x03b3, B:110:0x02f2] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r2v52 un2) = (r2v48 un2), (r2v55 un2) binds: [B:135:0x03b3, B:110:0x02f2] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r3v41 r7s) = (r3v36 r7s), (r3v44 r7s) binds: [B:135:0x03b3, B:110:0x02f2] A[DONT_GENERATE, DONT_INLINE]
  0x02f5: PHI (r4v33 e7s) = (r4v30 e7s), (r4v36 e7s) binds: [B:135:0x03b3, B:110:0x02f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0373 A[Catch: all -> 0x0259, TryCatch #9 {all -> 0x0259, blocks: (B:91:0x0254, B:171:0x04a7, B:96:0x026a, B:168:0x048b, B:100:0x0290, B:158:0x0446, B:161:0x0453, B:103:0x02b1, B:152:0x0422, B:154:0x042f, B:106:0x02c6, B:146:0x03fd, B:148:0x0401, B:110:0x02f2, B:137:0x03b7, B:113:0x030d, B:131:0x0393, B:134:0x03a1, B:116:0x0321, B:125:0x0366, B:127:0x0373, B:119:0x0335, B:122:0x0341, B:140:0x03d3, B:142:0x03db, B:164:0x046e), top: B:303:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x038e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0390  */
    /* JADX WARN: Code duplicated, block: B:133:0x039c  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0401 A[Catch: all -> 0x0259, TryCatch #9 {all -> 0x0259, blocks: (B:91:0x0254, B:171:0x04a7, B:96:0x026a, B:168:0x048b, B:100:0x0290, B:158:0x0446, B:161:0x0453, B:103:0x02b1, B:152:0x0422, B:154:0x042f, B:106:0x02c6, B:146:0x03fd, B:148:0x0401, B:110:0x02f2, B:137:0x03b7, B:113:0x030d, B:131:0x0393, B:134:0x03a1, B:116:0x0321, B:125:0x0366, B:127:0x0373, B:119:0x0335, B:122:0x0341, B:140:0x03d3, B:142:0x03db, B:164:0x046e), top: B:303:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x041c  */
    /* JADX WARN: Code duplicated, block: B:151:0x041e  */
    /* JADX WARN: Code duplicated, block: B:153:0x042b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0443  */
    /* JADX WARN: Code duplicated, block: B:158:0x0446 A[Catch: all -> 0x0259, TryCatch #9 {all -> 0x0259, blocks: (B:91:0x0254, B:171:0x04a7, B:96:0x026a, B:168:0x048b, B:100:0x0290, B:158:0x0446, B:161:0x0453, B:103:0x02b1, B:152:0x0422, B:154:0x042f, B:106:0x02c6, B:146:0x03fd, B:148:0x0401, B:110:0x02f2, B:137:0x03b7, B:113:0x030d, B:131:0x0393, B:134:0x03a1, B:116:0x0321, B:125:0x0366, B:127:0x0373, B:119:0x0335, B:122:0x0341, B:140:0x03d3, B:142:0x03db, B:164:0x046e), top: B:303:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0451  */
    /* JADX WARN: Code duplicated, block: B:163:0x046d  */
    /* JADX WARN: Code duplicated, block: B:176:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:178:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:272:0x06e6 A[Catch: all -> 0x0631, TryCatch #6 {all -> 0x0631, blocks: (B:248:0x062a, B:285:0x0753, B:254:0x0644, B:281:0x0712, B:269:0x06d7, B:270:0x06e0, B:272:0x06e6, B:276:0x06f7, B:278:0x06fb, B:282:0x0715, B:266:0x06b6), top: B:299:0x0613 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x06fb A[Catch: all -> 0x0631, TryCatch #6 {all -> 0x0631, blocks: (B:248:0x062a, B:285:0x0753, B:254:0x0644, B:281:0x0712, B:269:0x06d7, B:270:0x06e0, B:272:0x06e6, B:276:0x06f7, B:278:0x06fb, B:282:0x0715, B:266:0x06b6), top: B:299:0x0613 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0711  */
    /* JADX WARN: Code duplicated, block: B:282:0x0715 A[Catch: all -> 0x0631, TryCatch #6 {all -> 0x0631, blocks: (B:248:0x062a, B:285:0x0753, B:254:0x0644, B:281:0x0712, B:269:0x06d7, B:270:0x06e0, B:272:0x06e6, B:276:0x06f7, B:278:0x06fb, B:282:0x0715, B:266:0x06b6), top: B:299:0x0613 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e2 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:26:0x00c7, B:28:0x00e2, B:34:0x00f4, B:37:0x0108, B:39:0x010c, B:46:0x013c, B:47:0x0141, B:36:0x0105, B:20:0x009c, B:22:0x00a5, B:48:0x0142, B:49:0x0147), top: B:292:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:319:0x06f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:26:0x00c7, B:28:0x00e2, B:34:0x00f4, B:37:0x0108, B:39:0x010c, B:46:0x013c, B:47:0x0141, B:36:0x0105, B:20:0x009c, B:22:0x00a5, B:48:0x0142, B:49:0x0147), top: B:292:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0105 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:26:0x00c7, B:28:0x00e2, B:34:0x00f4, B:37:0x0108, B:39:0x010c, B:46:0x013c, B:47:0x0141, B:36:0x0105, B:20:0x009c, B:22:0x00a5, B:48:0x0142, B:49:0x0147), top: B:292:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010c A[Catch: Exception -> 0x00ef, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ef, blocks: (B:26:0x00c7, B:28:0x00e2, B:34:0x00f4, B:37:0x0108, B:39:0x010c, B:46:0x013c, B:47:0x0141, B:36:0x0105, B:20:0x009c, B:22:0x00a5, B:48:0x0142, B:49:0x0147), top: B:292:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:46:0x013c A[Catch: Exception -> 0x00ef, TRY_ENTER, TryCatch #1 {Exception -> 0x00ef, blocks: (B:26:0x00c7, B:28:0x00e2, B:34:0x00f4, B:37:0x0108, B:39:0x010c, B:46:0x013c, B:47:0x0141, B:36:0x0105, B:20:0x009c, B:22:0x00a5, B:48:0x0142, B:49:0x0147), top: B:292:0x009c }] */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04a3, code lost:
    
        if (r0.f(r1, null, null, r4, r26) == r10) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05ba, code lost:
    
        if (r2.b(r6, r26) == r12) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x074f, code lost:
    
        if (r2 == r0) goto L284;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:282:0x0715, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [mil] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [eaz] */
    /* JADX WARN: Type inference failed for: r3v24, types: [eaz] */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [ofy] */
    /* JADX WARN: Type inference failed for: r4v20, types: [ofy] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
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
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(ka7 ka7Var, a aVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.q = ka7Var;
        this.r = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(TrailDetailsActivity trailDetailsActivity, String str, vlz vlzVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.q = trailDetailsActivity;
        this.o = str;
        this.r = vlzVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu6(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
