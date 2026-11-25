package defpackage;

import android.net.Uri;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ov4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(x930 x930Var, sob sobVar, sbb sbbVar, wc5 wc5Var, psw pswVar, zks zksVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = x930Var;
        this.l = sobVar;
        this.m = sbbVar;
        this.n = wc5Var;
        this.o = pswVar;
        this.p = zksVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new ov4((bw4) this.l, continuation, (bw4) this.m);
            case 1:
                ov4 ov4Var = new ov4((x930) this.k, (sob) this.l, (sbb) this.m, (wc5) this.n, (psw) this.o, (zks) this.p, continuation);
                ov4Var.j = obj;
                return ov4Var;
            case 2:
                ov4 ov4Var2 = new ov4(this.n, this.o, this.p, continuation, (byte) 2);
                ov4Var2.m = obj;
                return ov4Var2;
            case 3:
                return new ov4(this.n, this.o, this.p, continuation, (byte) 3);
            case 4:
                return new ov4((htn) this.n, (Uri) this.j, (ResultEntryPoint) this.o, (String) this.p, continuation);
            case 5:
                ov4 ov4Var3 = new ov4(continuation, (ipo) this.l, (fa00) this.m, (ZonedDateTime) this.n, (qlo) this.o, (r78) this.p);
                ov4Var3.k = obj;
                return ov4Var3;
            case 6:
                return new ov4((List) this.o, (c0u) this.p, continuation);
            default:
                ov4 ov4Var4 = new ov4((ycd) this.l, (ycd) this.m, (AtomicReference) this.n, (add) this.o, (y3e) this.p, continuation);
                ov4Var4.j = obj;
                return ov4Var4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ov4) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ov4) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ov4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02da  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:127:0x0302  */
    /* JADX WARN: Code duplicated, block: B:129:0x0306  */
    /* JADX WARN: Code duplicated, block: B:130:0x0309  */
    /* JADX WARN: Code duplicated, block: B:132:0x030d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0317  */
    /* JADX WARN: Code duplicated, block: B:137:0x0324  */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:140:0x032b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0330  */
    /* JADX WARN: Code duplicated, block: B:143:0x0334  */
    /* JADX WARN: Code duplicated, block: B:147:0x033f  */
    /* JADX WARN: Code duplicated, block: B:151:0x036b A[PHI: r4 r13
  0x036b: PHI (r4v49 java.lang.Object) = (r4v44 java.lang.Object), (r4v55 java.lang.Object) binds: [B:149:0x0368, B:104:0x0261] A[DONT_GENERATE, DONT_INLINE]
  0x036b: PHI (r13v24 java.io.File) = (r13v22 java.io.File), (r13v25 java.io.File) binds: [B:149:0x0368, B:104:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x037f  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:256:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:257:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:259:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:260:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:262:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:263:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:265:0x05fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:267:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:268:0x0604  */
    /* JADX WARN: Code duplicated, block: B:271:0x060b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0633  */
    /* JADX WARN: Code duplicated, block: B:275:0x0638  */
    /* JADX WARN: Code duplicated, block: B:277:0x063c  */
    /* JADX WARN: Code duplicated, block: B:278:0x063f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0647  */
    /* JADX WARN: Code duplicated, block: B:282:0x064c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0650  */
    /* JADX WARN: Code duplicated, block: B:285:0x0653  */
    /* JADX WARN: Code duplicated, block: B:288:0x065b  */
    /* JADX WARN: Code duplicated, block: B:289:0x0660  */
    /* JADX WARN: Code duplicated, block: B:291:0x0664  */
    /* JADX WARN: Code duplicated, block: B:292:0x0667  */
    /* JADX WARN: Code duplicated, block: B:295:0x066f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0674  */
    /* JADX WARN: Code duplicated, block: B:298:0x0678  */
    /* JADX WARN: Code duplicated, block: B:299:0x067b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0683  */
    /* JADX WARN: Code duplicated, block: B:303:0x0688  */
    /* JADX WARN: Code duplicated, block: B:305:0x068c  */
    /* JADX WARN: Code duplicated, block: B:306:0x068f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:312:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:315:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:316:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:319:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:322:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:328:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:330:0x070a  */
    /* JADX WARN: Code duplicated, block: B:333:0x071f  */
    /* JADX WARN: Code duplicated, block: B:336:0x0729  */
    /* JADX WARN: Code duplicated, block: B:337:0x072d  */
    /* JADX WARN: Code duplicated, block: B:339:0x0738  */
    /* JADX WARN: Code duplicated, block: B:340:0x073a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0745  */
    /* JADX WARN: Code duplicated, block: B:352:0x075e  */
    /* JADX WARN: Code duplicated, block: B:353:0x0760  */
    /* JADX WARN: Code duplicated, block: B:356:0x076b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0784  */
    /* JADX WARN: Code duplicated, block: B:366:0x0786  */
    /* JADX WARN: Code duplicated, block: B:369:0x0791  */
    /* JADX WARN: Code duplicated, block: B:378:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:379:0x07af  */
    /* JADX WARN: Code duplicated, block: B:381:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:382:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:384:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:385:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:387:0x07be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:390:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:392:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:394:0x07da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:395:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:396:0x07df  */
    /* JADX WARN: Code duplicated, block: B:397:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:435:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:437:0x0904  */
    /* JADX WARN: Code duplicated, block: B:438:0x091f  */
    /* JADX WARN: Code duplicated, block: B:440:0x0932  */
    /* JADX WARN: Code duplicated, block: B:441:0x0935  */
    /* JADX WARN: Code duplicated, block: B:443:0x0938  */
    /* JADX WARN: Code duplicated, block: B:444:0x0950  */
    /* JADX WARN: Code duplicated, block: B:446:0x0963  */
    /* JADX WARN: Code duplicated, block: B:447:0x0966  */
    /* JADX WARN: Code duplicated, block: B:449:0x0969  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:451:0x0979  */
    /* JADX WARN: Code duplicated, block: B:452:0x097b  */
    /* JADX WARN: Code duplicated, block: B:455:0x0985  */
    /* JADX WARN: Code duplicated, block: B:459:0x099e  */
    /* JADX WARN: Code duplicated, block: B:460:0x09a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:461:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:464:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:466:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:468:0x09be  */
    /* JADX WARN: Code duplicated, block: B:46:0x011a  */
    /* JADX WARN: Code duplicated, block: B:471:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:479:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code duplicated, block: B:480:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:506:0x06e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x06cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:512:0x070d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0979 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x099b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:? A[LOOP:10: B:453:0x097f->B:539:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:63:0x0187, B:78:0x01d9, B:80:0x01e2, B:81:0x01ee, B:83:0x01f2, B:84:0x01f9, B:85:0x01fa, B:86:0x01ff, B:71:0x01a5, B:75:0x01c4), top: B:494:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:63:0x0187, B:78:0x01d9, B:80:0x01e2, B:81:0x01ee, B:83:0x01f2, B:84:0x01f9, B:85:0x01fa, B:86:0x01ff, B:71:0x01a5, B:75:0x01c4), top: B:494:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f2 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:63:0x0187, B:78:0x01d9, B:80:0x01e2, B:81:0x01ee, B:83:0x01f2, B:84:0x01f9, B:85:0x01fa, B:86:0x01ff, B:71:0x01a5, B:75:0x01c4), top: B:494:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fa A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:63:0x0187, B:78:0x01d9, B:80:0x01e2, B:81:0x01ee, B:83:0x01f2, B:84:0x01f9, B:85:0x01fa, B:86:0x01ff, B:71:0x01a5, B:75:0x01c4), top: B:494:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0238  */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x039d, code lost:
    
        if (r2.C6(r4, r13, r1, r6, true, r32) == r0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03b0, code lost:
    
        if (r2.send(defpackage.vqn.a, r32) == r0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
    
        if (defpackage.cn3.z(r0, r32) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x042d, code lost:
    
        if (r0.a(r32) == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f2, code lost:
    
        if (r12 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0818, code lost:
    
        if (r8.emit(r0, r32) == r1) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0244, code lost:
    
        if (r13.emit(defpackage.dno.a, r32) == r14) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [h3s] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r2v52, types: [byte, mil] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00f2 -> B:33:0x00f5). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 2642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(ycd ycdVar, ycd ycdVar2, AtomicReference atomicReference, add addVar, y3e y3eVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.l = ycdVar;
        this.m = ycdVar2;
        this.n = atomicReference;
        this.o = addVar;
        this.p = y3eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(htn htnVar, Uri uri, ResultEntryPoint resultEntryPoint, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.n = htnVar;
        this.j = uri;
        this.o = resultEntryPoint;
        this.p = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(bw4 bw4Var, Continuation continuation, bw4 bw4Var2) {
        super(2, continuation);
        this.h = (byte) 0;
        this.l = bw4Var;
        this.m = bw4Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov4(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = obj;
        this.o = obj2;
        this.p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(List list, c0u c0uVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.o = list;
        this.p = c0uVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(Continuation continuation, ipo ipoVar, fa00 fa00Var, ZonedDateTime zonedDateTime, qlo qloVar, r78 r78Var) {
        super(2, continuation);
        this.h = (byte) 5;
        this.l = ipoVar;
        this.m = fa00Var;
        this.n = zonedDateTime;
        this.o = qloVar;
        this.p = r78Var;
    }
}
