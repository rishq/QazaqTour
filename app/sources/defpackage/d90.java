package defpackage;

import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d90 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d90(Object obj, Object obj2, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    private final Object b(Object obj) {
        int i;
        String strH;
        tfg tfgVarC0;
        boolean z;
        String str;
        String str2;
        Set set = (Set) this.i;
        ezx ezxVar = (ezx) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        wra entries = g1y.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (true) {
            l2y l2yVar = null;
            if (!it.hasNext()) {
                tfg tfgVarC1 = isg.c0(arrayList);
                boolean z2 = true;
                boolean z3 = (ezxVar == null || ezxVar.c != null) && !set.isEmpty();
                if (ezxVar != null) {
                    SimpleDateFormat simpleDateFormat = j2y.f;
                    azx azxVar = ezxVar.a;
                    Long l = ezxVar.c;
                    boolean z4 = azxVar instanceof zyx;
                    if (z4) {
                        int i2 = i2y.a[((zyx) azxVar).a.ordinal()];
                        if (i2 == 1) {
                            strH = "Skipped: Not Connected";
                        } else if (i2 == 2) {
                            strH = "Skipped: Not Authenticated";
                        } else if (i2 == 3) {
                            strH = "Skipped: Network Constrained";
                        } else {
                            if (i2 != 4) {
                                k530.a();
                                return null;
                            }
                            strH = "Skipped: Unknown";
                        }
                    } else {
                        if (!(azxVar instanceof yyx)) {
                            k530.a();
                            return null;
                        }
                        if (l == null) {
                            strH = "In Progress";
                        } else {
                            List list = ((yyx) azxVar).a;
                            if ((list instanceof Collection) && list.isEmpty()) {
                                i = 0;
                            } else {
                                Iterator it2 = list.iterator();
                                i = 0;
                                while (it2.hasNext()) {
                                    if (((dzx) it2.next()).b != czx.SUCCESS && (i = i + 1) < 0) {
                                        iz4.o();
                                        throw null;
                                    }
                                }
                            }
                            strH = i > 0 ? rr4.h(i, " Incomplete") : "Success";
                        }
                    }
                    String str3 = j2y.f.format(new Date(ezxVar.b));
                    str3.getClass();
                    String str4 = l != null ? String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(l.longValue() / 1000.0d)}, 1)) : "-";
                    if (z4) {
                        tfgVarC0 = isg.H(new m2y[0]);
                    } else {
                        if (!(azxVar instanceof yyx)) {
                            k530.a();
                            return null;
                        }
                        List<dzx> list2 = ((yyx) azxVar).a;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        for (dzx dzxVar : list2) {
                            String strZ = StringsKt.Z(dzxVar.a.getTaskName(), "SyncTask");
                            czx czxVar = dzxVar.b;
                            Long l2 = dzxVar.c;
                            if (l2 != null) {
                                z = true;
                                str = String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(l2.longValue() / 1000.0d)}, 1));
                            } else {
                                z = z2;
                                str = "-";
                            }
                            m2y m2yVar = new m2y(strZ, czxVar, str, dzxVar.d);
                            ArrayList arrayList3 = arrayList2;
                            arrayList3.add(m2yVar);
                            arrayList2 = arrayList3;
                            z2 = z;
                        }
                        tfgVarC0 = isg.c0(arrayList2);
                    }
                    l2yVar = new l2y(strH, str3, str4, tfgVarC0);
                }
                return new o2y(tfgVarC1, z3, l2yVar);
            }
            g1y g1yVar = (g1y) it.next();
            switch (k2y.a[g1yVar.ordinal()]) {
                case 1:
                    str2 = "Map";
                    break;
                case 2:
                    str2 = "List";
                    break;
                case 3:
                    str2 = "Review";
                    break;
                case 4:
                    str2 = "Live Share";
                    break;
                case 5:
                    str2 = "Trail Photo";
                    break;
                case 6:
                    str2 = "Me";
                    break;
                default:
                    k530.a();
                    return null;
            }
            arrayList.add(new n2y(g1yVar, str2, set.contains(g1yVar)));
        }
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                d90 d90Var = new d90((f90) obj4, (Continuation) obj3, (byte) 0);
                d90Var.i = (List) obj;
                d90Var.j = (x80) obj2;
                return d90Var.invokeSuspend(Unit.a);
            case 1:
                d90 d90Var2 = new d90((ky1) obj4, (Continuation) obj3, (byte) 1);
                d90Var2.i = (cw8) obj;
                d90Var2.j = (vie) obj2;
                return d90Var2.invokeSuspend(Unit.a);
            case 2:
                d90 d90Var3 = new d90((a42) obj4, (Continuation) obj3, (byte) 2);
                d90Var3.i = (Set) obj;
                d90Var3.j = (String) obj2;
                return d90Var3.invokeSuspend(Unit.a);
            case 3:
                d90 d90Var4 = new d90((qx4) obj4, (Continuation) obj3, (byte) 3);
                d90Var4.i = (mx4) obj;
                d90Var4.j = (Map) obj2;
                return d90Var4.invokeSuspend(Unit.a);
            case 4:
                d90 d90Var5 = new d90((la5) obj4, (Continuation) obj3, (byte) 4);
                d90Var5.i = (p0p) obj;
                d90Var5.j = (Set) obj2;
                return d90Var5.invokeSuspend(Unit.a);
            case 5:
                d90 d90Var6 = new d90((yq7) obj4, (Continuation) obj3, (byte) 5);
                d90Var6.i = (puq) obj;
                d90Var6.j = (f7w) obj2;
                return d90Var6.invokeSuspend(Unit.a);
            case 6:
                d90 d90Var7 = new d90((wq10) obj4, (Continuation) obj3, (byte) 6);
                d90Var7.i = (Integer) obj;
                d90Var7.j = (qyi) obj2;
                return d90Var7.invokeSuspend(Unit.a);
            case 7:
                d90 d90Var8 = new d90((vwh) obj4, (Continuation) obj3, (byte) 7);
                d90Var8.i = obj;
                d90Var8.j = obj2;
                return d90Var8.invokeSuspend(Unit.a);
            case 8:
                d90 d90Var9 = new d90((wph) this.j, (vie) obj4, (Continuation) obj3, (byte) 8);
                d90Var9.i = (Throwable) obj2;
                return d90Var9.invokeSuspend(Unit.a);
            case 9:
                d90 d90Var10 = new d90((Function1) this.j, (w5x) obj4, (Continuation) obj3, (byte) 9);
                d90Var10.i = (MapView) obj2;
                return d90Var10.invokeSuspend(Unit.a);
            case 10:
                d90 d90Var11 = new d90((tki) obj4, (Continuation) obj3, (byte) 10);
                d90Var11.i = (List) obj;
                d90Var11.j = (List) obj2;
                return d90Var11.invokeSuspend(Unit.a);
            case 11:
                d90 d90Var12 = new d90((uad) this.j, (w5x) obj4, (Continuation) obj3, (byte) 11);
                d90Var12.i = (MapView) obj2;
                return d90Var12.invokeSuspend(Unit.a);
            case 12:
                d90 d90Var13 = new d90((imi) obj4, (Continuation) obj3, (byte) 12);
                d90Var13.i = (tz00) obj;
                d90Var13.j = (Pair) obj2;
                return d90Var13.invokeSuspend(Unit.a);
            case 13:
                d90 d90Var14 = new d90((bnm) obj4, (Continuation) obj3, HttpConstants.CR);
                d90Var14.i = (quq) obj;
                d90Var14.j = (qnd) obj2;
                return d90Var14.invokeSuspend(Unit.a);
            case 14:
                d90 d90Var15 = new d90((drm) obj4, (Continuation) obj3, (byte) 14);
                d90Var15.i = (pp2) obj;
                d90Var15.j = (ym) obj2;
                return d90Var15.invokeSuspend(Unit.a);
            case 15:
                d90 d90Var16 = new d90((ipo) obj4, (Continuation) obj3, (byte) 15);
                d90Var16.i = (bno) obj;
                d90Var16.j = (u7s) obj2;
                return d90Var16.invokeSuspend(Unit.a);
            case 16:
                d90 d90Var17 = new d90((ipo) obj4, (Continuation) obj3, (byte) 16);
                d90Var17.i = (hno) obj;
                d90Var17.j = (rvp) obj2;
                return d90Var17.invokeSuspend(Unit.a);
            case 17:
                d90 d90Var18 = new d90((h1j) obj4, (Continuation) obj3, (byte) 17);
                d90Var18.i = (aie) obj;
                d90Var18.j = (aie) obj2;
                return d90Var18.invokeSuspend(Unit.a);
            case 18:
                d90 d90Var19 = new d90((kyo) obj4, (Continuation) obj3, (byte) 18);
                d90Var19.i = (ryo) obj;
                d90Var19.j = (ryo) obj2;
                return d90Var19.invokeSuspend(Unit.a);
            case 19:
                d90 d90Var20 = new d90((x8p) obj4, (Continuation) obj3, (byte) 19);
                d90Var20.i = (Set) obj;
                d90Var20.j = (String) obj2;
                return d90Var20.invokeSuspend(Unit.a);
            case 20:
                d90 d90Var21 = new d90((dl) obj4, (Continuation) obj3, (byte) 20);
                d90Var21.i = (bfl) obj;
                d90Var21.j = (t1u) obj2;
                return d90Var21.invokeSuspend(Unit.a);
            case 21:
                d90 d90Var22 = new d90((j2y) obj4, (Continuation) obj3, (byte) 21);
                d90Var22.i = (Set) obj;
                d90Var22.j = (ezx) obj2;
                return d90Var22.invokeSuspend(Unit.a);
            case 22:
                d90 d90Var23 = new d90((qkz) obj4, (Continuation) obj3, (byte) 22);
                d90Var23.i = (le8) obj;
                d90Var23.j = (Pair) obj2;
                return d90Var23.invokeSuspend(Unit.a);
            case 23:
                d90 d90Var24 = new d90((e710) obj4, (Continuation) obj3, (byte) 23);
                d90Var24.i = (ue3) obj;
                d90Var24.j = (p0p) obj2;
                return d90Var24.invokeSuspend(Unit.a);
            default:
                d90 d90Var25 = new d90((lb10) obj4, (Continuation) obj3, (byte) 24);
                d90Var25.i = (xd10) obj;
                d90Var25.j = (u7s) obj2;
                return d90Var25.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:444:0x0c7b  */
    /* JADX WARN: Code duplicated, block: B:531:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r11v34, types: [jdv] */
    /* JADX WARN: Type inference failed for: r11v53 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v130 java.lang.Object, still in use, count: 2, list:
          (r1v130 java.lang.Object) from 0x0044: PHI (r1 I:??) = (r1v127 java.lang.Object), (r1v130 java.lang.Object) binds: [B:12:0x0043, B:458:0x0044] A[DONT_GENERATE, DONT_INLINE]
          (r1v130 java.lang.Object) from 0x0038: CHECK_CAST (wd10) (r1v130 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 3330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d90.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d90(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = obj;
    }
}
