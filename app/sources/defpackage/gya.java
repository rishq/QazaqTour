package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gya extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public Object i;
    public byte j;
    public /* synthetic */ Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(ContentResolver contentResolver, Uri uri, e630 e630Var, sm3 sm3Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.l = contentResolver;
        this.m = uri;
        this.n = e630Var;
        this.p = sm3Var;
        this.k = context;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                gya gyaVar = new gya((iya) this.m, continuation);
                gyaVar.k = obj;
                return gyaVar;
            case 1:
                gya gyaVar2 = new gya((fil) this.n, (kil) this.o, (Function1) this.p, continuation, (byte) 1);
                gyaVar2.k = obj;
                return gyaVar2;
            case 2:
                gya gyaVar3 = new gya((gil) this.n, (lil) this.o, (Function1) this.p, continuation, (byte) 2);
                gyaVar3.k = obj;
                return gyaVar3;
            default:
                gya gyaVar4 = new gya((ContentResolver) this.l, (Uri) this.m, (e630) this.n, (sm3) this.p, (Context) this.k, continuation);
                gyaVar4.i = obj;
                return gyaVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gya) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((gya) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((gya) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gya) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0329  */
    /* JADX WARN: Code duplicated, block: B:165:0x033b A[Catch: all -> 0x02e8, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x035a  */
    /* JADX WARN: Code duplicated, block: B:168:0x035c A[Catch: all -> 0x02e8, PHI: r0 r3 r8 r9 r10 r11 r12
  0x035c: PHI (r0v35 lm3) = (r0v36 lm3), (r0v62 lm3) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r3v9 d3s) = (r3v11 d3s), (r3v24 d3s) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r8v12 char) = (r8v13 char), (r8v0 char) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r9v17 char) = (r9v18 char), (r9v0 char) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r10v12 byte) = (r10v13 byte), (r10v0 byte) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r11v6 iya) = (r11v8 iya), (r11v20 iya) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r12v6 to6) = (r12v8 to6), (r12v20 to6) binds: [B:166:0x0358, B:150:0x02e3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0364 A[Catch: all -> 0x02e8, TRY_ENTER, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x036c A[Catch: all -> 0x02e8, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0374  */
    /* JADX WARN: Code duplicated, block: B:178:0x0377 A[Catch: all -> 0x02e8, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x037d A[Catch: all -> 0x02e8, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x039e A[Catch: all -> 0x04d8, TRY_LEAVE, TryCatch #13 {all -> 0x04d8, blocks: (B:252:0x04ac, B:264:0x04e9, B:184:0x0398, B:186:0x039e, B:255:0x04b3, B:257:0x04b7, B:259:0x04bd, B:263:0x04e7, B:262:0x04dc), top: B:300:0x04ac }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:190:0x03be A[Catch: all -> 0x028a, CancellationException -> 0x028f, PHI: r0 r3 r4 r8 r9 r11 r12 r13 r14
  0x03be: PHI (r0v12 java.lang.Object) = (r0v34 java.lang.Object), (r0v63 java.lang.Object) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r3v7 ??) = (r3v78 ??), (r3v79 ??) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r4v4 java.lang.Object) = (r4v26 java.lang.Object), (r4v37 java.lang.Object) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r8v5 char) = (r8v11 char), (r8v0 char) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r9v5 char) = (r9v15 char), (r9v0 char) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r11v4 lm3) = (r11v5 lm3), (r11v22 lm3) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r12v4 d3s) = (r12v5 d3s), (r12v22 d3s) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r13v3 iya) = (r13v4 iya), (r13v29 iya) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE]
  0x03be: PHI (r14v3 to6) = (r14v4 to6), (r14v14 to6) binds: [B:188:0x03ba, B:148:0x02cf] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {all -> 0x028a, blocks: (B:136:0x0283, B:187:0x03a2, B:190:0x03be, B:193:0x03cb, B:144:0x02b0, B:147:0x02cc), top: B:289:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:192:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:193:0x03cb A[Catch: all -> 0x028a, CancellationException -> 0x028f, TRY_LEAVE, TryCatch #5 {all -> 0x028a, blocks: (B:136:0x0283, B:187:0x03a2, B:190:0x03be, B:193:0x03cb, B:144:0x02b0, B:147:0x02cc), top: B:289:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03e1 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:200:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:201:0x03e8 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TRY_LEAVE, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03f4 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TRY_ENTER, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0407 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0425 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:217:0x042d A[Catch: CancellationException -> 0x028f, all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0431 A[Catch: CancellationException -> 0x028f, all -> 0x0420, TRY_LEAVE, TryCatch #0 {all -> 0x0420, blocks: (B:195:0x03db, B:197:0x03e1, B:202:0x03eb, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:201:0x03e8), top: B:284:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0450  */
    /* JADX WARN: Code duplicated, block: B:226:0x0451 A[Catch: CancellationException -> 0x028f, all -> 0x045a, PHI: r3 r4 r11 r12 r13 r14
  0x0451: PHI (r3v6 ??) = (r3v80 ??), (r3v81 ??) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE]
  0x0451: PHI (r4v3 char) = (r4v15 char), (r4v38 char) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE]
  0x0451: PHI (r11v3 lm3) = (r11v4 lm3), (r11v24 lm3) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE]
  0x0451: PHI (r12v3 d3s) = (r12v4 d3s), (r12v24 d3s) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE]
  0x0451: PHI (r13v2 iya) = (r13v3 iya), (r13v31 iya) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE]
  0x0451: PHI (r14v2 to6) = (r14v3 to6), (r14v16 to6) binds: [B:224:0x044e, B:145:0x02b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {CancellationException -> 0x028f, blocks: (B:136:0x0283, B:240:0x048d, B:187:0x03a2, B:190:0x03be, B:193:0x03cb, B:195:0x03db, B:197:0x03e1, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:221:0x0437, B:223:0x0448, B:226:0x0451, B:231:0x045f, B:233:0x0476, B:239:0x0485, B:248:0x04a2, B:247:0x049f, B:249:0x04a3, B:201:0x03e8, B:144:0x02b0, B:147:0x02cc), top: B:289:0x025e, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x045f A[Catch: CancellationException -> 0x028f, all -> 0x045a, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x028f, blocks: (B:136:0x0283, B:240:0x048d, B:187:0x03a2, B:190:0x03be, B:193:0x03cb, B:195:0x03db, B:197:0x03e1, B:205:0x03f4, B:206:0x03f7, B:208:0x0407, B:210:0x0410, B:215:0x0425, B:217:0x042d, B:219:0x0431, B:221:0x0437, B:223:0x0448, B:226:0x0451, B:231:0x045f, B:233:0x0476, B:239:0x0485, B:248:0x04a2, B:247:0x049f, B:249:0x04a3, B:201:0x03e8, B:144:0x02b0, B:147:0x02cc), top: B:289:0x025e, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0485 A[Catch: CancellationException -> 0x028f, all -> 0x0483, TryCatch #1 {all -> 0x0483, blocks: (B:240:0x048d, B:233:0x0476, B:239:0x0485, B:248:0x04a2, B:247:0x049f, B:249:0x04a3), top: B:286:0x048d }] */
    /* JADX WARN: Code duplicated, block: B:254:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:255:0x04b3 A[Catch: all -> 0x04d8, TryCatch #13 {all -> 0x04d8, blocks: (B:252:0x04ac, B:264:0x04e9, B:184:0x0398, B:186:0x039e, B:255:0x04b3, B:257:0x04b7, B:259:0x04bd, B:263:0x04e7, B:262:0x04dc), top: B:300:0x04ac }] */
    /* JADX WARN: Code duplicated, block: B:257:0x04b7 A[Catch: all -> 0x04d8, TryCatch #13 {all -> 0x04d8, blocks: (B:252:0x04ac, B:264:0x04e9, B:184:0x0398, B:186:0x039e, B:255:0x04b3, B:257:0x04b7, B:259:0x04bd, B:263:0x04e7, B:262:0x04dc), top: B:300:0x04ac }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04bd A[Catch: all -> 0x04d8, TryCatch #13 {all -> 0x04d8, blocks: (B:252:0x04ac, B:264:0x04e9, B:184:0x0398, B:186:0x039e, B:255:0x04b3, B:257:0x04b7, B:259:0x04bd, B:263:0x04e7, B:262:0x04dc), top: B:300:0x04ac }] */
    /* JADX WARN: Code duplicated, block: B:262:0x04dc A[Catch: all -> 0x04d8, TryCatch #13 {all -> 0x04d8, blocks: (B:252:0x04ac, B:264:0x04e9, B:184:0x0398, B:186:0x039e, B:255:0x04b3, B:257:0x04b7, B:259:0x04bd, B:263:0x04e7, B:262:0x04dc), top: B:300:0x04ac }] */
    /* JADX WARN: Code duplicated, block: B:266:0x04f1 A[PHI: r4 r9 r11 r12 r13 r14
  0x04f1: PHI (r4v32 char) = (r4v22 char), (r4v34 char) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]
  0x04f1: PHI (r9v20 char) = (r9v16 char), (r9v22 char) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]
  0x04f1: PHI (r11v11 lm3) = (r11v5 lm3), (r11v13 lm3) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]
  0x04f1: PHI (r12v11 d3s) = (r12v5 d3s), (r12v13 d3s) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]
  0x04f1: PHI (r13v23 iya) = (r13v4 iya), (r13v24 iya) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]
  0x04f1: PHI (r14v9 to6) = (r14v4 to6), (r14v10 to6) binds: [B:273:0x0502, B:265:0x04ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:275:0x050b A[Catch: all -> 0x02e8, TRY_LEAVE, TryCatch #3 {all -> 0x02e8, blocks: (B:163:0x0333, B:165:0x033b, B:168:0x035c, B:171:0x0364, B:173:0x036c, B:175:0x0370, B:178:0x0377, B:180:0x037d, B:181:0x0386, B:182:0x0389, B:272:0x0501, B:275:0x050b, B:150:0x02e3, B:155:0x02fc, B:250:0x04a4, B:271:0x0500), top: B:289:0x025e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x04fc: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:1277), block:B:268:0x04fc */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [d3s] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x03c6 -> B:286:0x048d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x047c -> B:236:0x0481). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:239:0x0485 -> B:286:0x048d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:251:0x04ab -> B:300:0x04ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0094 -> B:19:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:273:0x0502 -> B:266:0x04f1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gya.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(iya iyaVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.m = iyaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gya(Enum r1, Object obj, Function1 function1, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = r1;
        this.o = obj;
        this.p = function1;
    }
}
