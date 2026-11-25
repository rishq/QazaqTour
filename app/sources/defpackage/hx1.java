package defpackage;

import android.location.Location;
import com.alltrails.alltrails.ui.navigator.a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hx1 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx1(Object obj, Continuation continuation, byte b) {
        super(4, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                hx1 hx1Var = new hx1((ky1) obj5, (Continuation) obj4, (byte) 0);
                hx1Var.i = (List) obj;
                hx1Var.j = (List) obj2;
                hx1Var.k = (List) obj3;
                return hx1Var.invokeSuspend(Unit.a);
            case 1:
                hx1 hx1Var2 = new hx1((quq) obj5, (Continuation) obj4, (byte) 1);
                hx1Var2.i = (Pair) obj;
                hx1Var2.j = (Map) obj2;
                hx1Var2.k = (Set) obj3;
                return hx1Var2.invokeSuspend(Unit.a);
            case 2:
                hx1 hx1Var3 = new hx1((s7f) obj5, (Continuation) obj4, (byte) 2);
                hx1Var3.i = (List) obj;
                hx1Var3.j = (p7f) obj2;
                hx1Var3.k = (Map) obj3;
                return hx1Var3.invokeSuspend(Unit.a);
            case 3:
                hx1 hx1Var4 = new hx1((vl40) obj5, (Continuation) obj4, (byte) 3);
                hx1Var4.i = (tfg) obj;
                hx1Var4.j = (Set) obj2;
                hx1Var4.k = (Set) obj3;
                return hx1Var4.invokeSuspend(Unit.a);
            case 4:
                hx1 hx1Var5 = new hx1((kbm) obj5, (Continuation) obj4, (byte) 4);
                hx1Var5.i = (b40) obj;
                hx1Var5.j = (Location) obj2;
                hx1Var5.k = (qnd) obj3;
                return hx1Var5.invokeSuspend(Unit.a);
            case 5:
                hx1 hx1Var6 = new hx1((a) obj5, (Continuation) obj4, (byte) 5);
                hx1Var6.i = (b40) obj;
                hx1Var6.j = (Location) obj2;
                hx1Var6.k = (qnd) obj3;
                return hx1Var6.invokeSuspend(Unit.a);
            case 6:
                hx1 hx1Var7 = new hx1((stt) obj5, (Continuation) obj4, (byte) 6);
                hx1Var7.k = (String) obj;
                hx1Var7.i = (List) obj2;
                hx1Var7.j = (List) obj3;
                return hx1Var7.invokeSuspend(Unit.a);
            case 7:
                hx1 hx1Var8 = new hx1((dl) obj5, (Continuation) obj4, (byte) 7);
                hx1Var8.i = (bfl) obj;
                hx1Var8.j = (t1u) obj2;
                hx1Var8.k = (Set) obj3;
                return hx1Var8.invokeSuspend(Unit.a);
            default:
                hx1 hx1Var9 = new hx1((p1w) obj5, (Continuation) obj4, (byte) 8);
                hx1Var9.i = (b40) obj;
                hx1Var9.j = (pe1) obj2;
                hx1Var9.k = (pyk) obj3;
                return hx1Var9.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0208  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217  */
    /* JADX WARN: Code duplicated, block: B:110:0x0228  */
    /* JADX WARN: Code duplicated, block: B:112:0x0243  */
    /* JADX WARN: Code duplicated, block: B:115:0x024e  */
    /* JADX WARN: Code duplicated, block: B:117:0x025c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0261  */
    /* JADX WARN: Code duplicated, block: B:120:0x0265  */
    /* JADX WARN: Code duplicated, block: B:122:0x026c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0276  */
    /* JADX WARN: Code duplicated, block: B:128:0x0294  */
    /* JADX WARN: Code duplicated, block: B:132:0x029c  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c7 A[LOOP:3: B:137:0x02c1->B:139:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:146:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:148:0x0301  */
    /* JADX WARN: Code duplicated, block: B:150:0x0305  */
    /* JADX WARN: Code duplicated, block: B:151:0x0308  */
    /* JADX WARN: Code duplicated, block: B:153:0x0313  */
    /* JADX WARN: Code duplicated, block: B:154:0x0316  */
    /* JADX WARN: Code duplicated, block: B:163:0x0333  */
    /* JADX WARN: Code duplicated, block: B:175:0x035c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0369  */
    /* JADX WARN: Code duplicated, block: B:205:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:208:0x040d  */
    /* JADX WARN: Code duplicated, block: B:217:0x042f  */
    /* JADX WARN: Code duplicated, block: B:227:0x0472  */
    /* JADX WARN: Code duplicated, block: B:239:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:307:0x0665  */
    /* JADX WARN: Code duplicated, block: B:309:0x066f  */
    /* JADX WARN: Code duplicated, block: B:312:0x067e  */
    /* JADX WARN: Code duplicated, block: B:315:0x0696  */
    /* JADX WARN: Code duplicated, block: B:318:0x069c  */
    /* JADX WARN: Code duplicated, block: B:321:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:322:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:325:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:326:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:328:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:361:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x0420 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[LOOP:6: B:206:0x0407->B:373:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x06f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0632 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r2v83, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v5 java.lang.Object, still in use, count: 2, list:
          (r9v5 java.lang.Object) from 0x0661: PHI (r9 I:??) = (r9v2 java.lang.Object), (r9v5 java.lang.Object) binds: [B:304:0x065f, B:390:0x0661] A[DONT_GENERATE, DONT_INLINE]
          (r9v5 java.lang.Object) from 0x0652: CHECK_CAST (bxs) (r9v5 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 1938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
