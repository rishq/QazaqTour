package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dpu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dpu(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.j = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[Catch: Exception -> 0x002a, PHI: r12
  0x0083: PHI (r12v10 java.lang.Object) = (r12v9 java.lang.Object), (r12v0 java.lang.Object) binds: [B:30:0x0080, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x002a, blocks: (B:9:0x0025, B:38:0x0097, B:15:0x0033, B:32:0x0083, B:34:0x0089, B:39:0x009d, B:18:0x003f, B:29:0x0074, B:19:0x0043, B:25:0x0063, B:22:0x004a), top: B:44:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0089 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:9:0x0025, B:38:0x0097, B:15:0x0033, B:32:0x0083, B:34:0x0089, B:39:0x009d, B:18:0x003f, B:29:0x0074, B:19:0x0043, B:25:0x0063, B:22:0x004a), top: B:44:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #0 {Exception -> 0x002a, blocks: (B:9:0x0025, B:38:0x0097, B:15:0x0033, B:32:0x0083, B:34:0x0089, B:39:0x009d, B:18:0x003f, B:29:0x0074, B:19:0x0043, B:25:0x0063, B:22:0x004a), top: B:44:0x0011 }] */
    private final Object b(Object obj) {
        t60 t60Var;
        cl00 cl00Var;
        b40 b40Var;
        vhl vhlVar;
        oo9 oo9Var = oo9.i;
        cl00 cl00Var2 = (cl00) this.l;
        e6x e6xVar = cl00Var2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        try {
            if (b == 0) {
                hzg.W(obj);
                vpn vpnVar = new vpn(new jnu(cl00Var2.g, HttpConstants.CR), (byte) 21);
                this.i = (byte) 1;
                obj = cn3.M(vpnVar, this);
                if (obj == vo6Var) {
                }
                return vo6Var;
            }
            if (b == 1) {
                hzg.W(obj);
            } else {
                if (b == 2) {
                    t60Var = (t60) this.j;
                    cl00Var = (cl00) this.k;
                    hzg.W(obj);
                    this.k = null;
                    this.j = null;
                    this.i = (byte) 3;
                    obj = cl00Var.c(t60Var, (b40) obj, this);
                    if (obj == vo6Var) {
                        b40Var = (b40) obj;
                        if (b40Var instanceof n5n) {
                            e6xVar.m(null, oo9Var);
                        } else {
                            this.k = null;
                            this.j = e6xVar;
                            this.i = (byte) 4;
                            obj = cl00Var2.a(b40Var, this);
                            if (obj != vo6Var) {
                                vhlVar = e6xVar;
                            }
                        }
                        return Unit.a;
                    }
                    return vo6Var;
                }
                if (b == 3) {
                    hzg.W(obj);
                    b40Var = (b40) obj;
                    if (b40Var instanceof n5n) {
                        this.k = null;
                        this.j = e6xVar;
                        this.i = (byte) 4;
                        obj = cl00Var2.a(b40Var, this);
                        if (obj != vo6Var) {
                            vhlVar = e6xVar;
                        }
                        return vo6Var;
                    }
                    e6xVar.m(null, oo9Var);
                    return Unit.a;
                }
                if (b != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vhlVar = (vhl) this.j;
                hzg.W(obj);
            }
            ((e6x) vhlVar).l(obj);
            return Unit.a;
            t60Var = (t60) obj;
            this.k = cl00Var2;
            this.j = t60Var;
            this.i = (byte) 2;
            obj = cl00Var2.b(t60Var);
            if (obj != vo6Var) {
                cl00Var = cl00Var2;
                this.k = null;
                this.j = null;
                this.i = (byte) 3;
                obj = cl00Var.c(t60Var, (b40) obj, this);
                if (obj == vo6Var) {
                    b40Var = (b40) obj;
                    if (b40Var instanceof n5n) {
                        this.k = null;
                        this.j = e6xVar;
                        this.i = (byte) 4;
                        obj = cl00Var2.a(b40Var, this);
                        if (obj != vo6Var) {
                            vhlVar = e6xVar;
                            ((e6x) vhlVar).l(obj);
                        }
                    } else {
                        e6xVar.m(null, oo9Var);
                    }
                    return Unit.a;
                }
            }
            return vo6Var;
        } catch (Exception e) {
            y.b("TrailSourceUseCaseImpl", "Failed to get downloaded maps", e);
            e6xVar.m(null, oo9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    private final Object e(Object obj) throws Throwable {
        un00 un00Var;
        Object objC;
        kzn kznVar;
        ReentrantLock reentrantLock;
        jzn[] jznVarArr;
        jzn jznVar;
        kzn kznVar2;
        ReentrantLock reentrantLock2;
        boolean z;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        boolean z2 = false;
        boolean z3 = true;
        if (b == 0) {
            hzg.W(obj);
            un00Var = (un00) this.j;
            this.j = un00Var;
            this.i = (byte) 1;
            objC = un00Var.c(this);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (b != 1) {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            reentrantLock2 = (ReentrantLock) this.k;
            kznVar2 = (kzn) this.j;
            try {
                hzg.W(obj);
                reentrantLock = reentrantLock2;
                kznVar = kznVar2;
                kznVar.f = false;
                Unit unit = Unit.a;
                reentrantLock.unlock();
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    kznVar2.f = z;
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    reentrantLock = reentrantLock2;
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
        un00Var = (un00) this.j;
        hzg.W(obj);
        objC = obj;
        if (((Boolean) objC).booleanValue()) {
            return Unit.a;
        }
        ps00 ps00Var = (ps00) this.l;
        kznVar = (kzn) ps00Var.h;
        reentrantLock = kznVar.e;
        reentrantLock.lock();
        try {
            kznVar.f = true;
            ReentrantLock reentrantLock3 = kznVar.a;
            reentrantLock3.lock();
            try {
                if (kznVar.d) {
                    kznVar.d = false;
                    int length = kznVar.b.length;
                    jznVarArr = new jzn[length];
                    int i = 0;
                    boolean z4 = false;
                    while (i < length) {
                        boolean z5 = kznVar.b[i] > 0 ? z3 : z2;
                        boolean[] zArr = kznVar.c;
                        if (z5 != zArr[i]) {
                            zArr[i] = z5;
                            jznVar = z5 ? jzn.ADD : jzn.REMOVE;
                            z4 = true;
                        } else {
                            jznVar = jzn.NO_OP;
                        }
                        jznVarArr[i] = jznVar;
                        i++;
                        z2 = false;
                        z3 = true;
                    }
                    if (!z4) {
                        jznVarArr = null;
                    }
                } else {
                    jznVarArr = null;
                }
                reentrantLock3.unlock();
                if (jznVarArr != null) {
                    try {
                        if (jznVarArr.length != 0) {
                            tn00 tn00Var = tn00.IMMEDIATE;
                            os00 os00Var = new os00(jznVarArr, ps00Var, un00Var, null);
                            this.j = kznVar;
                            this.k = reentrantLock;
                            this.i = (byte) 2;
                            if (un00Var.a(tn00Var, os00Var, this) != vo6Var) {
                                kznVar2 = kznVar;
                                reentrantLock2 = reentrantLock;
                                reentrantLock = reentrantLock2;
                                kznVar = kznVar2;
                            }
                            return vo6Var;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        kznVar2 = kznVar;
                        reentrantLock2 = reentrantLock;
                        z = false;
                        kznVar2.f = z;
                        throw th;
                    }
                }
                kznVar.f = false;
                Unit unit2 = Unit.a;
                reentrantLock.unlock();
                return Unit.a;
            } catch (Throwable th4) {
                reentrantLock3.unlock();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        if (r9 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.j
            kf10 r0 = (defpackage.kf10) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r5) goto L35
            if (r2 == r4) goto L2b
            if (r2 != r3) goto L25
            java.lang.Object r1 = r8.l
            kf10 r1 = (defpackage.kf10) r1
            w9n r1 = (defpackage.w9n) r1
            java.lang.Object r8 = r8.k
            oil r8 = (defpackage.oil) r8
            java.util.Map r8 = (java.util.Map) r8
            defpackage.hzg.W(r9)
            goto Lad
        L25:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r6
        L2b:
            java.lang.Object r2 = r8.k
            oil r2 = (defpackage.oil) r2
            java.util.Map r2 = (java.util.Map) r2
            defpackage.hzg.W(r9)
            goto L92
        L35:
            java.lang.Object r2 = r8.l
            kf10 r2 = (defpackage.kf10) r2
            java.lang.Object r5 = r8.k
            oil r5 = (defpackage.oil) r5
            defpackage.hzg.W(r9)
            goto L55
        L41:
            defpackage.hzg.W(r9)
            oil r9 = r0.e
            r8.k = r9
            r8.l = r0
            r8.i = r5
            java.lang.Object r2 = r9.a(r8)
            if (r2 != r1) goto L53
            goto Lac
        L53:
            r5 = r9
            r2 = r0
        L55:
            java.util.LinkedHashMap r9 = r2.f     // Catch: java.lang.Throwable -> Lb7
            java.util.Map r9 = defpackage.sjk.m(r9)     // Catch: java.lang.Throwable -> Lb7
            java.util.LinkedHashMap r2 = r2.f     // Catch: java.lang.Throwable -> Lb7
            r2.clear()     // Catch: java.lang.Throwable -> Lb7
            r5.c(r6)
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto Lb4
            int r2 = r9.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Updating "
            r5.<init>(r7)
            r5.append(r2)
            java.lang.String r2 = " preferences"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            java.lang.String r5 = "UpdateNotificationSettings"
            defpackage.y.a(r5, r2)
            r8.k = r6
            r8.l = r6
            r8.i = r4
            java.lang.Object r9 = r0.a(r9, r8)
            if (r9 != r1) goto L92
            goto Lac
        L92:
            w9n r9 = (defpackage.w9n) r9
            if (r9 == 0) goto Laf
            phm r2 = r0.b
            hm2 r4 = r0.a
            ws10 r4 = r4.k
            long r4 = r4.p()
            r8.k = r6
            r8.l = r6
            r8.i = r3
            java.lang.Object r9 = r2.Q(r4, r9, r8)
            if (r9 != r1) goto Lad
        Lac:
            return r1
        Lad:
            dan r9 = (defpackage.dan) r9
        Laf:
            bps r8 = r0.h
            r8.g()
        Lb4:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        Lb7:
            r8 = move-exception
            r5.c(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpu.f(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r8 == r2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        if (r1.L(r0, r8, r7) == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.l
            qzi r0 = (defpackage.qzi) r0
            java.lang.Object r1 = r7.k
            com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity r1 = (com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r7.i
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L23
            if (r3 == r6) goto L1f
            if (r3 != r5) goto L19
            defpackage.hzg.W(r8)
            goto L6b
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L1f:
            defpackage.hzg.W(r8)
            goto L4d
        L23:
            defpackage.hzg.W(r8)
            androidx.fragment.app.y r8 = r1.getSupportFragmentManager()
            java.lang.String r3 = "UserContentListActivity"
            androidx.fragment.app.Fragment r8 = r8.F(r3)
            if (r8 == 0) goto L5c
            r7.i = r6
            int r8 = com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity.Q
            boolean r8 = r0 instanceof defpackage.kzi
            if (r8 != 0) goto L42
            boolean r8 = r0 instanceof defpackage.hzi
            if (r8 == 0) goto L3f
            goto L42
        L3f:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            goto L4a
        L42:
            ki8 r8 = r1.v
            if (r8 == 0) goto L56
            java.lang.Object r8 = r8.a(r7)
        L4a:
            if (r8 != r2) goto L4d
            goto L6a
        L4d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L6b
            goto L5c
        L56:
            java.lang.String r7 = "savedListDetailsRewriteEnabledUseCase"
            kotlin.jvm.internal.Intrinsics.l(r7)
            throw r4
        L5c:
            java.lang.Object r8 = r7.j
            xp10 r8 = (defpackage.xp10) r8
            r7.i = r5
            int r3 = com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity.Q
            java.lang.Object r7 = r1.L(r0, r8, r7)
            if (r7 != r2) goto L6b
        L6a:
            return r2
        L6b:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpu.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.l
            b020 r0 = (defpackage.b020) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r9.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 == r4) goto L18
            if (r2 != r3) goto L11
            goto L18
        L11:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L18:
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r9 = r10.b
            goto L66
        L20:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r9.k
            l220 r10 = (defpackage.l220) r10
            r5 = 0
            if (r10 == 0) goto L3e
            long r7 = r10.a
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 <= 0) goto L3e
            o220 r10 = r0.e
            r9.i = r4
            p320 r10 = (defpackage.p320) r10
            java.lang.Object r9 = r10.n(r7, r9)
            if (r9 != r1) goto L66
            goto L56
        L3e:
            java.lang.Object r10 = r9.j
            j220 r10 = (defpackage.j220) r10
            if (r10 == 0) goto L57
            long r7 = r10.a
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 <= 0) goto L57
            o220 r10 = r0.e
            r9.i = r3
            p320 r10 = (defpackage.p320) r10
            java.lang.Object r9 = r10.c(r7, r9)
            if (r9 != r1) goto L66
        L56:
            return r1
        L57:
            ect r9 = defpackage.gct.c
            java.lang.Exception r9 = new java.lang.Exception
            java.lang.String r10 = "No remote or local ID provided"
            r9.<init>(r10)
            fct r10 = new fct
            r10.<init>(r9)
            r9 = r10
        L66:
            gct r10 = new gct
            r10.<init>(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpu.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.h) {
            case 0:
                dpu dpuVar = new dpu((epu) this.l, continuation, objArr == true ? 1 : 0);
                dpuVar.j = obj;
                return dpuVar;
            case 1:
                dpu dpuVar2 = new dpu((zxm) this.l, continuation, (byte) 1);
                dpuVar2.j = obj;
                return dpuVar2;
            case 2:
                return new dpu(this.k, this.l, this.j, continuation, (byte) 2);
            case 3:
                return new dpu(this.j, (boolean) (objArr2 == true ? 1 : 0), continuation, (byte) 3);
            case 4:
                return new dpu(this.k, this.l, this.j, continuation, (byte) 4);
            case 5:
                dpu dpuVar3 = new dpu(this.k, this.l, continuation, (byte) 5);
                dpuVar3.j = obj;
                return dpuVar3;
            case 6:
                return new dpu(this.l, false, this.j, continuation, (byte) 6);
            case 7:
                dpu dpuVar4 = new dpu((mux) this.l, continuation, (byte) 7);
                dpuVar4.j = obj;
                return dpuVar4;
            case 8:
                return new dpu(this.l, false, this.j, continuation, (byte) 8);
            case 9:
                return new dpu(this.l, false, this.j, continuation, (byte) 9);
            case 10:
                return new dpu(this.j, (boolean) (objArr3 == true ? 1 : 0), continuation, (byte) 10);
            case 11:
                return new dpu((cl00) this.l, continuation, (byte) 11);
            case 12:
                dpu dpuVar5 = new dpu((ps00) this.l, continuation, (byte) 12);
                dpuVar5.j = obj;
                return dpuVar5;
            case 13:
                return new dpu((kf10) this.j, z, continuation, HttpConstants.CR);
            case 14:
                return new dpu(this.k, this.l, this.j, continuation, (byte) 14);
            case 15:
                return new dpu(this.k, this.l, this.j, continuation, (byte) 15);
            default:
                dpu dpuVar6 = new dpu(this.k, this.l, continuation, (byte) 16);
                dpuVar6.j = obj;
                return dpuVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((dpu) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((dpu) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((dpu) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((dpu) create((un00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((dpu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((dpu) create((lhc) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x020c  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:159:0x0300  */
    /* JADX WARN: Code duplicated, block: B:160:0x0303  */
    /* JADX WARN: Code duplicated, block: B:163:0x0308  */
    /* JADX WARN: Code duplicated, block: B:166:0x030d  */
    /* JADX WARN: Code duplicated, block: B:232:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:237:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:241:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:243:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:250:0x050e  */
    /* JADX WARN: Code duplicated, block: B:252:0x051e  */
    /* JADX WARN: Code duplicated, block: B:257:0x0547  */
    /* JADX WARN: Code duplicated, block: B:259:0x056d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0571  */
    /* JADX WARN: Code duplicated, block: B:263:0x0587  */
    /* JADX WARN: Code duplicated, block: B:265:0x059a  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:271:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:274:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:276:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:280:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:282:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:285:0x0600  */
    /* JADX WARN: Code duplicated, block: B:287:0x0615  */
    /* JADX WARN: Code duplicated, block: B:291:0x0626  */
    /* JADX WARN: Code duplicated, block: B:292:0x0628  */
    /* JADX WARN: Code duplicated, block: B:295:0x063a  */
    /* JADX WARN: Code duplicated, block: B:300:0x065e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0663  */
    /* JADX WARN: Code duplicated, block: B:305:0x0674  */
    /* JADX WARN: Code duplicated, block: B:311:0x069f A[LOOP:5: B:309:0x0699->B:311:0x069f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:315:0x06be  */
    /* JADX WARN: Code duplicated, block: B:323:0x06eb A[LOOP:7: B:321:0x06e5->B:323:0x06eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:327:0x0708  */
    /* JADX WARN: Code duplicated, block: B:329:0x0717  */
    /* JADX WARN: Code duplicated, block: B:334:0x0738  */
    /* JADX WARN: Code duplicated, block: B:340:0x076c  */
    /* JADX WARN: Code duplicated, block: B:343:0x077c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0786  */
    /* JADX WARN: Code duplicated, block: B:347:0x078f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0794  */
    /* JADX WARN: Code duplicated, block: B:351:0x079c  */
    /* JADX WARN: Code duplicated, block: B:352:0x079f  */
    /* JADX WARN: Code duplicated, block: B:356:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:358:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:361:0x0813  */
    /* JADX WARN: Code duplicated, block: B:362:0x0827  */
    /* JADX WARN: Code duplicated, block: B:366:0x0844 A[LOOP:11: B:364:0x083e->B:366:0x0844, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:371:0x088d A[LOOP:12: B:369:0x0887->B:371:0x088d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:375:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:381:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:383:0x090e  */
    /* JADX WARN: Code duplicated, block: B:385:0x0913  */
    /* JADX WARN: Code duplicated, block: B:387:0x091b  */
    /* JADX WARN: Code duplicated, block: B:388:0x091e  */
    /* JADX WARN: Code duplicated, block: B:394:0x09a9 A[LOOP:19: B:392:0x09a3->B:394:0x09a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:398:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:401:0x09fb A[LOOP:21: B:399:0x09f5->B:401:0x09fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:499:0x04fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x0526 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x067e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x066e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:0x071f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x08b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x08a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x0634 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x0616 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x05d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x059b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:559:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0195 A[PHI: r2
  0x0195: PHI (r2v73 lm3) = (r2v71 lm3), (r2v72 lm3), (r2v75 lm3) binds: [B:71:0x0176, B:78:0x01b6, B:61:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a0 A[PHI: r0 r2
  0x01a0: PHI (r0v142 java.lang.Object) = (r0v148 java.lang.Object), (r0v151 java.lang.Object) binds: [B:73:0x019d, B:63:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r2v72 lm3) = (r2v73 lm3), (r2v74 lm3) binds: [B:73:0x019d, B:63:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01b6 -> B:72:0x0195). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r68) {
        /*
            Method dump skipped, instruction units count: 3072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpu.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dpu(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dpu(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dpu(Object obj, boolean z, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dpu(Object obj, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
