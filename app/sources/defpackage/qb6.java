package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qb6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public long j;
    public /* synthetic */ Object k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(m4w m4wVar, e6x e6xVar, dls dlsVar, dls dlsVar2, long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 8;
        this.k = m4wVar;
        this.l = e6xVar;
        this.m = dlsVar;
        this.n = dlsVar2;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                qb6 qb6Var = new qb6((rb6) this.l, (ge10) this.m, (rl3) obj2, this.j, continuation);
                qb6Var.k = obj;
                return qb6Var;
            case 1:
                return new qb6((q3c) this.k, this.j, (lqq) this.l, (i43) this.m, (List) obj2, continuation, (byte) 1);
            case 2:
                return new qb6((jpi) this.k, this.j, (mb20) this.l, (Integer) this.m, (String) obj2, continuation, (byte) 2);
            case 3:
                qb6 qb6Var2 = new qb6((b1l) this.m, (enm) obj2, this.j, continuation);
                qb6Var2.k = obj;
                return qb6Var2;
            case 4:
                qb6 qb6Var3 = new qb6((qke) this.l, this.j, (j39) this.m, (z2s) obj2, continuation);
                qb6Var3.k = obj;
                return qb6Var3;
            case 5:
                qb6 qb6Var4 = new qb6((c0u) obj2, continuation);
                qb6Var4.k = obj;
                return qb6Var4;
            case 6:
                return new qb6((b9y) this.k, (String) this.l, (String) this.m, this.j, (String) obj2, continuation);
            case 7:
                return new qb6((unm) this.k, this.j, (wnd) this.l, (lr10) this.m, (Function1) obj2, continuation, (byte) 7);
            default:
                return new qb6((m4w) this.k, (e6x) this.l, (dls) this.m, (dls) obj2, this.j, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qb6) create((lak) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qb6) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qb6) create((wzt) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0307  */
    /* JADX WARN: Code duplicated, block: B:128:0x0394  */
    /* JADX WARN: Code duplicated, block: B:130:0x039a  */
    /* JADX WARN: Code duplicated, block: B:234:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2 A[PHI: r1
  0x00a2: PHI (r1v34 jr10) = (r1v28 jr10), (r1v29 jr10) binds: [B:25:0x00a0, B:28:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [tmm] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [wmm] */
    /* JADX WARN: Type inference failed for: r28v2 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        CancellationException cancellationException;
        Object obj2;
        gqa gqaVar;
        fqa fqaVar;
        tmm tmmVar;
        ?? r21;
        ?? r28;
        wmm wmmVar;
        Continuation continuation;
        Object xmmVar;
        long jQ;
        Iterator it;
        Object objA;
        Object value;
        Object objC;
        Object gpdVar;
        jr10 jr10Var;
        byte b = this.h;
        byte b2 = 2;
        int i = 0;
        Object obj3 = this.n;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                rb6 rb6Var = (rb6) this.l;
                il3 il3Var = rb6Var.u;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (z) {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        try {
                            hzg.W(obj);
                        } catch (Throwable th) {
                            th = th;
                            cancellationException = null;
                            rb6Var.x = false;
                            il3Var.a(cancellationException);
                            rb6Var.v = false;
                            throw th;
                        }
                        break;
                    } else {
                        hzg.W(obj);
                        m7h m7hVarU = cn3.U(((to6) this.k).getCoroutineContext());
                        try {
                            rb6Var.x = true;
                            uzu uzuVar = rb6Var.q;
                            fil filVar = fil.Default;
                            pb6 pb6Var = new pb6((ge10) this.m, rb6Var, (rl3) obj3, this.j, m7hVarU, null);
                            this.i = true;
                            if (uzuVar.f(filVar, pb6Var, this) == vo6Var) {
                                return vo6Var;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cancellationException = null;
                            rb6Var.x = false;
                            il3Var.a(cancellationException);
                            rb6Var.v = false;
                            throw th;
                        }
                    }
                    il3Var.b();
                    rb6Var.x = false;
                    il3Var.a(null);
                    rb6Var.v = false;
                    return Unit.a;
                } catch (CancellationException e) {
                    cancellationException = e;
                    try {
                        throw cancellationException;
                    } catch (Throwable th3) {
                        th = th3;
                        rb6Var.x = false;
                        il3Var.a(cancellationException);
                        rb6Var.v = false;
                        throw th;
                    }
                }
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    int i2 = q3c.V2;
                    if (((q3c) this.k).N6(this.j, (lqq) this.l, (i43) this.m, (List) obj3, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA2 = ((jpi) this.k).D.a(this.j, (mb20) this.l, (Integer) this.m, (String) obj3, this);
                    return objA2 == vo6Var3 ? vo6Var3 : objA2;
                }
                if (z3) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                lak lakVar = (lak) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ArrayList arrayList = (ArrayList) this.l;
                    hzg.W(obj);
                    return arrayList;
                }
                hzg.W(obj);
                b1l b1lVar = (b1l) this.m;
                lakVar.getClass();
                b1lVar.getClass();
                List list = lakVar.a;
                ArrayList<xmm> arrayList2 = new ArrayList();
                for (Object obj4 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        ?? r14 = continuation2;
                        iz4.p();
                        throw r14;
                    }
                    iak iakVar = (iak) obj4;
                    smm smmVar = tmm.Companion;
                    String str = iakVar.c;
                    hak hakVar = iakVar.b;
                    hak hakVar2 = iakVar.a;
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -618857213) {
                        if (iHashCode != 77144454) {
                            if (iHashCode == 109760975 && lowerCase.equals("steep")) {
                                tmmVar = tmm.Steep;
                                r21 = tmmVar;
                            } else {
                                r21 = continuation2;
                            }
                        } else if (lowerCase.equals("very_steep")) {
                            tmmVar = tmm.VerySteep;
                            r21 = tmmVar;
                        } else {
                            r21 = continuation2;
                        }
                    } else if (lowerCase.equals("moderate")) {
                        tmmVar = tmm.Moderate;
                        r21 = tmmVar;
                    } else {
                        r21 = continuation2;
                    }
                    vmm vmmVar = wmm.Companion;
                    String lowerCase2 = iakVar.f.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase2.equals("ascent")) {
                        wmmVar = wmm.Ascent;
                    } else {
                        if (lowerCase2.equals("descent")) {
                            wmmVar = wmm.Descent;
                        } else {
                            r28 = continuation2;
                        }
                        if (r21 != 0 || r28 == 0) {
                            continuation = continuation2;
                            xmmVar = continuation;
                        } else {
                            double dN = b1lVar.n();
                            Continuation continuation3 = continuation2;
                            double d = ((double) hakVar2.b) * dN;
                            double d2 = ((double) hakVar.b) * dN;
                            String strValueOf = String.valueOf(i);
                            strValueOf.getClass();
                            continuation = continuation3;
                            xmmVar = new xmm(strValueOf, r21, iakVar.d, iakVar.e, new umm(hakVar2.b, d, b1l.k(b1lVar, ta20.V(d, b1lVar))), new umm(hakVar.b, d2, b1l.k(b1lVar, ta20.V(d2, b1lVar))), r28);
                        }
                        if (xmmVar != null) {
                            arrayList2.add(xmmVar);
                        }
                        i = i3;
                        continuation2 = continuation;
                    }
                    r28 = wmmVar;
                    if (r21 != 0) {
                        continuation = continuation2;
                        xmmVar = continuation;
                    } else {
                        continuation = continuation2;
                        xmmVar = continuation;
                    }
                    if (xmmVar != null) {
                        arrayList2.add(xmmVar);
                    }
                    i = i3;
                    continuation2 = continuation;
                }
                enm enmVar = (enm) obj3;
                long j = this.j;
                this.k = continuation2;
                this.l = arrayList2;
                this.i = true;
                if (arrayList2.isEmpty()) {
                    obj2 = Unit.a;
                } else {
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    for (xmm xmmVar2 : arrayList2) {
                        String str2 = xmmVar2.a;
                        int i4 = b7m.a[xmmVar2.g.ordinal()];
                        if (i4 != 1) {
                            if (i4 == 2) {
                                gqaVar = gqa.Descent;
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        gqaVar = gqa.Ascent;
                        gqa gqaVar2 = gqaVar;
                        int i5 = b7m.b[xmmVar2.b.ordinal()];
                        if (i5 == 1) {
                            fqaVar = fqa.Moderate;
                        } else if (i5 == 2) {
                            fqaVar = fqa.Steep;
                        } else {
                            if (i5 != 3) {
                                k530.a();
                                return null;
                            }
                            fqaVar = fqa.VerySteep;
                        }
                        long j2 = j;
                        arrayList3.add(new hqa(str2, j2, gqaVar2, fqaVar, xmmVar2.c, xmmVar2.d, xmmVar2.e.a, xmmVar2.f.a));
                        j = j2;
                    }
                    dc8 dc8Var = enmVar.c;
                    Object objY0 = khg.y0(dc8Var.a, new bc8(dc8Var, arrayList3, null, (byte) 1), this);
                    vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                    obj2 = objY0;
                    if (objY0 != vo6Var5) {
                        obj2 = Unit.a;
                    }
                    if (obj2 != vo6Var5) {
                        obj2 = Unit.a;
                    }
                }
                return obj2 == vo6Var4 ? vo6Var4 : arrayList2;
            case 4:
                qke qkeVar = (qke) this.l;
                long j3 = this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    fs8 fs8Var = (fs8) this.k;
                    dls dlsVar = new dls();
                    long j4 = qkeVar.a;
                    dlsVar.b = j4;
                    ue1 ue1Var = new ue1(szr.j, new z1o(j4), new xe1(ge20.d(j3), ge20.e(j3)), 56);
                    ch8 ch8Var = new ch8(new c6j((j39) this.m));
                    t2s t2sVar = new t2s(qkeVar, dlsVar, fs8Var, (z2s) obj3, this.j);
                    this.i = true;
                    if (cn3.s(ue1Var, ch8Var, false, t2sVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                c0u c0uVar = (c0u) obj3;
                wzt wztVar = (wzt) this.k;
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    jQ = wu9.q(((duy) c0uVar.g).a(), cv9.SECONDS);
                    it = wztVar.a.iterator();
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jQ = this.j;
                    it = (Iterator) this.m;
                    c0u c0uVar2 = (c0u) this.l;
                    hzg.W(obj);
                    c0uVar = c0uVar2;
                }
                while (it.hasNext()) {
                    azt aztVarA = ((f0u) it.next()).a();
                    dc8 dc8Var2 = c0uVar.d;
                    ArrayList arrayListG0 = x9j.g0(aztVarA, jQ);
                    this.k = null;
                    this.l = c0uVar;
                    this.m = it;
                    this.j = jQ;
                    this.i = true;
                    Object objY1 = khg.y0(dc8Var2.a, new bc8(dc8Var2, arrayListG0, continuation2, b2), this);
                    if (objY1 != vo6.COROUTINE_SUSPENDED) {
                        objY1 = Unit.a;
                    }
                    if (objY1 == obj5) {
                        return obj5;
                    }
                }
                return Unit.a;
            case 6:
                String str3 = (String) this.m;
                b9y b9yVar = (b9y) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    r6y r6yVar = b9yVar.i;
                    String str4 = (String) this.l;
                    this.i = true;
                    objA = r6yVar.a(str4, str3, this);
                    if (objA == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                long j5 = this.j;
                String str5 = (String) obj3;
                Throwable thB = gct.b(objA);
                if (thB == null) {
                    ln1.f0(a930.G(b9yVar), null, null, new wc1(b9yVar, j5, null, (byte) 16), 3);
                    e6x e6xVar = b9yVar.w;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, new v6y(true, new uoy(R.string.tagalong_accept_tag_title, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str5)}, 1)), R.drawable.ic_high_five)));
                    b9yVar.D6(new o7y(str3));
                } else {
                    tfj.h(b9yVar.f.a(), "TagalongViewModel", "Error accepting tagalong invite for map " + j5 + ", " + thB, null, null, null, 28);
                    b9yVar.F6();
                }
                return Unit.a;
            case 7:
                unm unmVar = (unm) this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    tgt tgtVar = (tgt) unmVar.c;
                    long j6 = this.j;
                    wnd wndVar = (wnd) this.l;
                    lr10 lr10Var = (lr10) this.m;
                    this.i = true;
                    objC = tgtVar.c(j6, wndVar, lr10Var, this);
                    if (objC == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                z26 z26Var = (z26) objC;
                ((wr10) unmVar.d).a(this.j, false);
                Function1 function1 = (Function1) obj3;
                z26Var.getClass();
                if (z26Var instanceof y26) {
                    List list2 = ((y26) z26Var).a.c;
                    jr10 jr10Var2 = jr10.FollowRequested;
                    if (!list2.contains(jr10Var2)) {
                        jr10Var2 = jr10.Following;
                        jr10Var = list2.contains(jr10Var2) ? jr10Var2 : null;
                    }
                    int i6 = jr10Var == null ? -1 : ipd.a[jr10Var.ordinal()];
                    gpdVar = i6 != 1 ? i6 != 2 ? new gpd(R.string.unfollowed, false) : new gpd(R.string.follow_requested, false) : new gpd(R.string.following, true);
                } else {
                    if (!(z26Var instanceof x26)) {
                        k530.a();
                        return null;
                    }
                    gpdVar = fpd.a;
                }
                function1.invoke(gpdVar);
                return Unit.a;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    m4w m4wVar = (m4w) this.k;
                    fh10 fh10Var = new fh10((e6x) this.l, (dls) this.m, (dls) obj3, this.j);
                    this.i = true;
                    if (m4w.m(m4wVar, fh10Var, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(qke qkeVar, long j, j39 j39Var, z2s z2sVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.l = qkeVar;
        this.j = j;
        this.m = j39Var;
        this.n = z2sVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(b1l b1lVar, enm enmVar, long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.m = b1lVar;
        this.n = enmVar;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(c0u c0uVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 5;
        this.n = c0uVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(rb6 rb6Var, ge10 ge10Var, rl3 rl3Var, long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.l = rb6Var;
        this.m = ge10Var;
        this.n = rl3Var;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(b9y b9yVar, String str, String str2, long j, String str3, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.k = b9yVar;
        this.l = str;
        this.m = str2;
        this.j = j;
        this.n = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qb6(Object obj, long j, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
        this.l = obj2;
        this.m = obj3;
        this.n = obj4;
    }
}
