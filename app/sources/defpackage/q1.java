package defpackage;

import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public long j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(ijy ijyVar, long j, njy njyVar, hjy hjyVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 15;
        this.k = ijyVar;
        this.j = j;
        this.l = njyVar;
        this.m = hjyVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:107:0x0207  */
    /* JADX WARN: Code duplicated, block: B:111:0x0212  */
    /* JADX WARN: Code duplicated, block: B:116:0x0225  */
    /* JADX WARN: Code duplicated, block: B:117:0x0228  */
    /* JADX WARN: Code duplicated, block: B:120:0x0230  */
    /* JADX WARN: Code duplicated, block: B:122:0x0243  */
    /* JADX WARN: Code duplicated, block: B:123:0x0246  */
    /* JADX WARN: Code duplicated, block: B:125:0x024a  */
    /* JADX WARN: Code duplicated, block: B:126:0x024d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0253  */
    /* JADX WARN: Code duplicated, block: B:131:0x0266  */
    /* JADX WARN: Code duplicated, block: B:132:0x0269  */
    /* JADX WARN: Code duplicated, block: B:134:0x026d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x0276  */
    /* JADX WARN: Code duplicated, block: B:140:0x027a  */
    /* JADX WARN: Code duplicated, block: B:144:0x028b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0054 A[PHI: r5 r8
  0x0054: PHI (r5v1 java.lang.Object) = (r5v14 java.lang.Object), (r5v17 java.lang.Object) binds: [B:12:0x0050, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x0054: PHI (r8v1 kotlin.coroutines.Continuation) = (r8v26 kotlin.coroutines.Continuation), (r8v25 kotlin.coroutines.Continuation) binds: [B:12:0x0050, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179 A[LOOP:1: B:38:0x00ca->B:75:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad A[LOOP:0: B:27:0x008d->B:81:0x01ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01db  */
    /* JADX WARN: Code duplicated, block: B:96:0x01df  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e8  */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0284, code lost:
    
        if (defpackage.cn1.J(r8, r45) == r4) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [jy00] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1, types: [vie] */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x0284 -> B:143:0x0287). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r46) {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1.b(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new q1(this.l, this.j, obj2, continuation, (byte) 0);
            case 1:
                return new q1((byte) 1, this.j, (AreaDownloadWorker) this.k, (rie) this.l, (List) obj2, continuation);
            case 2:
                return new q1((yq7) obj2, this.j, continuation, (byte) 2);
            case 3:
                q1 q1Var = new q1((lgb) obj2, this.j, continuation, (byte) 3);
                q1Var.l = obj;
                return q1Var;
            case 4:
                q1 q1Var2 = new q1(this.l, obj2, this.j, continuation, (byte) 4);
                q1Var2.k = obj;
                return q1Var2;
            case 5:
                q1 q1Var3 = new q1((idf) obj2, this.j, continuation, (byte) 5);
                q1Var3.l = obj;
                return q1Var3;
            case 6:
                return new q1(this.l, obj2, this.j, continuation, (byte) 6);
            case 7:
                return new q1((jri) this.l, (gvi) obj2, continuation);
            case 8:
                q1 q1Var4 = new q1((jnn) obj2, this.j, continuation, (byte) 8);
                q1Var4.l = obj;
                return q1Var4;
            case 9:
                return new q1((qon) obj2, this.j, continuation, (byte) 9);
            case 10:
                return new q1(this.l, this.j, obj2, continuation, (byte) 10);
            case 11:
                return new q1((hmq) obj2, this.j, continuation, (byte) 11);
            case 12:
                q1 q1Var5 = new q1((hmq) obj2, this.j, continuation, (byte) 12);
                q1Var5.l = obj;
                return q1Var5;
            case 13:
                q1 q1Var6 = new q1((ast) obj2, this.j, continuation, HttpConstants.CR);
                q1Var6.l = obj;
                return q1Var6;
            case 14:
                q1 q1Var7 = new q1(this.l, this.j, obj2, continuation, (byte) 14);
                q1Var7.k = obj;
                return q1Var7;
            case 15:
                return new q1((ijy) this.k, this.j, (njy) this.l, (hjy) obj2, continuation);
            case 16:
                return new q1(this.l, this.j, obj2, continuation, (byte) 16);
            case 17:
                q1 q1Var8 = new q1((fvz) obj2, this.j, continuation, (byte) 17);
                q1Var8.l = obj;
                return q1Var8;
            case 18:
                q1 q1Var9 = new q1((xs4) obj2, this.j, continuation, (byte) 18);
                q1Var9.l = obj;
                return q1Var9;
            case 19:
                q1 q1Var10 = new q1(this.l, obj2, this.j, continuation, (byte) 19);
                q1Var10.k = obj;
                return q1Var10;
            case 20:
                return new q1((byte) 20, this.j, (cls) this.k, (by00) this.l, (String) obj2, continuation);
            default:
                q1 q1Var11 = new q1(this.l, obj2, this.j, continuation, (byte) 21);
                q1Var11.k = obj;
                return q1Var11;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((q1) create((etq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((q1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((q1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:218:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:221:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:222:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:227:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:435:0x0964  */
    /* JADX WARN: Code duplicated, block: B:99:0x0210  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0218, code lost:
    
        if (r2.a(r1, r34) == r4) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0260, code lost:
    
        if (((defpackage.njy) r34.l).a((defpackage.hjy) r2, r34) == r0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02c9, code lost:
    
        if (r4.emit(r2, r34) == r6) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02db, code lost:
    
        if (r4.emit(r1, r34) == r6) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03c1, code lost:
    
        if (r0.emit(r3, r34) == r4) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0435, code lost:
    
        if (r1 == r10) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x054b, code lost:
    
        if (r0 == r4) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bf, code lost:
    
        if (r6.emit(r0, r34) == r12) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0663, code lost:
    
        if (r1 == r6) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x067d, code lost:
    
        if (r0.c(r1, r34) == r6) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x06fa, code lost:
    
        if (r1 == r0) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x07be, code lost:
    
        if (defpackage.hb1.b(r0, r1, r2, r9, r34, 4) == r11) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0813, code lost:
    
        if (r0.emit(r1, r34) == r4) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0887, code lost:
    
        if (defpackage.uq50.B(r4, r0, r34) == r6) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x08ed, code lost:
    
        if (r4.emit(r1, r34) == r6) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011f, code lost:
    
        if (defpackage.isi.Y(5000, r9, r34) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0a19, code lost:
    
        if (kotlin.Unit.a == r7) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0a7d, code lost:
    
        if (r2.a(r1, r34) == r0) goto L486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016d, code lost:
    
        if (r0.emit(r2, r34) == r4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b7, code lost:
    
        if (r0.emit(r1, r34) == r4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fd, code lost:
    
        if (r2.a(r6, r34) == r4) goto L101;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x009f, please report this as an issue */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws com.qazaqtour.infra.network.offline.NoConnectionException {
        /*
            Method dump skipped, instruction units count: 2738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(jri jriVar, gvi gviVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.l = jriVar;
        this.m = gviVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(byte b, long j, Object obj, Object obj2, Object obj3, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = j;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(Object obj, Object obj2, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.j = j;
    }
}
