package defpackage;

import android.content.Context;
import com.mapbox.common.location.DeviceLocationProvider;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class so8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public long i;
    public byte j;
    public Object k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(ys00 ys00Var, long j, Context context, l8i l8iVar, olw olwVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 8;
        this.k = ys00Var;
        this.i = j;
        this.l = context;
        this.m = l8iVar;
        this.n = olwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                so8 so8Var = new so8((Context) this.l, (DeviceLocationProvider) this.m, (ap8) obj2, continuation);
                so8Var.k = obj;
                return so8Var;
            case 1:
                so8 so8Var2 = new so8(this.m, obj2, continuation, (byte) 1);
                so8Var2.k = obj;
                return so8Var2;
            case 2:
                so8 so8Var3 = new so8((byte) 2, this.i, (m45) this.l, (lvw) this.m, (kpc) obj2, continuation);
                so8Var3.k = obj;
                return so8Var3;
            case 3:
                return new so8(this.m, obj2, continuation, (byte) 3);
            case 4:
                return new so8((syj) this.l, this.i, (oxe) this.m, (Function1) obj2, continuation);
            case 5:
                return new so8((jnn) obj2, this.i, continuation);
            case 6:
                so8 so8Var4 = new so8(this.m, this.i, obj2, continuation, (byte) 6);
                so8Var4.k = obj;
                return so8Var4;
            case 7:
                so8 so8Var5 = new so8(this.m, this.i, obj2, continuation, (byte) 7);
                so8Var5.l = obj;
                return so8Var5;
            case 8:
                return new so8((ys00) this.k, this.i, (Context) this.l, (l8i) this.m, (olw) obj2, continuation);
            case 9:
                so8 so8Var6 = new so8(this.i, (euw) this.m, (isi) obj2, continuation);
                so8Var6.k = obj;
                return so8Var6;
            default:
                so8 so8Var7 = new so8((byte) 10, this.i, (g830) this.l, (pee) this.m, (c2r) obj2, continuation);
                so8Var7.k = obj;
                return so8Var7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((so8) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((so8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((so8) create((ec00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((so8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((so8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((so8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((so8) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((so8) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((so8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((so8) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((so8) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0282  */
    /* JADX WARN: Code duplicated, block: B:129:0x0292  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d6 A[PHI: r6
  0x02d6: PHI (r6v24 java.lang.Object) = (r6v23 java.lang.Object), (r6v26 java.lang.Object) binds: [B:134:0x02d2, B:117:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x02da  */
    /* JADX WARN: Code duplicated, block: B:140:0x02de  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:149:0x030b  */
    /* JADX WARN: Code duplicated, block: B:152:0x031b  */
    /* JADX WARN: Code duplicated, block: B:154:0x031d A[PHI: r4
  0x031d: PHI (r4v38 pyi) = (r4v35 pyi), (r4v44 pyi) binds: [B:148:0x0309, B:153:0x031c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:157:0x035e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0363  */
    /* JADX WARN: Code duplicated, block: B:162:0x0375 A[PHI: r0
  0x0375: PHI (r0v90 java.lang.Object) = (r0v81 java.lang.Object), (r0v97 java.lang.Object) binds: [B:160:0x0372, B:113:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x037d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0478  */
    /* JADX WARN: Code duplicated, block: B:215:0x047c  */
    /* JADX WARN: Code duplicated, block: B:216:0x047f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0484  */
    /* JADX WARN: Code duplicated, block: B:220:0x0492  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:226:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:232:0x0504  */
    /* JADX WARN: Code duplicated, block: B:235:0x0509  */
    /* JADX WARN: Code duplicated, block: B:238:0x050f  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:267:0x05be  */
    /* JADX WARN: Code duplicated, block: B:269:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:274:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:276:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:278:0x0606  */
    /* JADX WARN: Code duplicated, block: B:279:0x0675  */
    /* JADX WARN: Code duplicated, block: B:281:0x0679  */
    /* JADX WARN: Code duplicated, block: B:282:0x0684  */
    /* JADX WARN: Code duplicated, block: B:284:0x0688  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:364:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:377:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:79:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0192  */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0208, code lost:
    
        if (r0.b(r39.i, (android.content.Context) r39.l, (defpackage.l8i) r39.m, (defpackage.olw) r8, r39) == r7) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x035b, code lost:
    
        if (defpackage.uq50.r(r13, r0, r39) == r7) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0396, code lost:
    
        if (r3.send(r0, r39) == r7) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03f2, code lost:
    
        if (r6.emit(r0, r39) == r7) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x05ac, code lost:
    
        if (r9 == r4) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x05df, code lost:
    
        if (r1 == r4) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x072b, code lost:
    
        if (r4.e(r0, r39) == r1) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        if (r2.emit(r0, r39) == r13) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x07aa, code lost:
    
        if (r0 == r3) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0848, code lost:
    
        if (r3.e0(r4, r39) == r1) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x08cf, code lost:
    
        if (defpackage.hzg.f(r4, r2, r39) == r1) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x08ea, code lost:
    
        if (defpackage.cn1.I(r2, r39) == r1) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01b5, code lost:
    
        if (r3.emit(r1, r39) == r4) goto L89;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x0606, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r25v1, types: [b40] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:369:0x08ea -> B:372:0x08ee). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(long j, euw euwVar, isi isiVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 9;
        this.i = j;
        this.m = euwVar;
        this.n = isiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(syj syjVar, long j, oxe oxeVar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.l = syjVar;
        this.i = j;
        this.m = oxeVar;
        this.n = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(jnn jnnVar, long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 5;
        this.n = jnnVar;
        this.i = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so8(byte b, long j, Object obj, Object obj2, Object obj3, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.i = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(Context context, DeviceLocationProvider deviceLocationProvider, ap8 ap8Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.l = context;
        this.m = deviceLocationProvider;
        this.n = ap8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so8(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.i = j;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so8(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.n = obj2;
    }
}
