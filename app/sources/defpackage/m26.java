package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m26 implements i26 {
    public final fvq b;
    public final fvq c;
    public final ir5 d;
    public final ThreadLocal e;
    public volatile boolean f;
    public final long g;

    public m26(final zk60 zk60Var, final String str, int i) {
        str.getClass();
        this.d = new ir5();
        this.e = new ThreadLocal();
        vu9 vu9Var = wu9.c;
        this.g = bb20.G0(30, cv9.SECONDS);
        if (i <= 0) {
            k530.l("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.b = new fvq(i, new Function0() { // from class: j26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                String str2 = str;
                zk60 zk60Var2 = zk60Var;
                switch (b2) {
                    case 0:
                        ofu ofuVarA = zk60Var2.a(str2);
                        p2j.K(ofuVarA, "PRAGMA query_only = 1");
                        return ofuVarA;
                    default:
                        return zk60Var2.a(str2);
                }
            }
        });
        final byte b2 = 1;
        this.c = new fvq(1, new Function0() { // from class: j26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                String str2 = str;
                zk60 zk60Var2 = zk60Var;
                switch (b3) {
                    case 0:
                        ofu ofuVarA = zk60Var2.a(str2);
                        p2j.K(ofuVarA, "PRAGMA query_only = 1");
                        return ofuVarA;
                    default:
                        return zk60Var2.a(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.b.c();
        this.c.c();
    }

    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0149 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #1 {all -> 0x01a0, blocks: (B:66:0x0122, B:71:0x013e, B:73:0x0149), top: B:118:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a6  */
    @Override // defpackage.i26
    public final Object j0(boolean z, Function2 function2, yk6 yk6Var) {
        k26 k26Var;
        els elsVar;
        String str;
        Throwable th;
        fvq fvqVar;
        Function2 function3;
        CoroutineContext coroutineContext;
        ir5 ir5Var;
        fvq fvqVar2;
        els elsVar2;
        boolean z2;
        Object obj;
        els elsVar3;
        pvq pvqVar;
        boolean z3 = z;
        if (yk6Var instanceof k26) {
            k26Var = (k26) yk6Var;
            int i = k26Var.q;
            if ((i & Level.ALL_INT) != 0) {
                k26Var.q = i - Level.ALL_INT;
            } else {
                k26Var = new k26(this, yk6Var);
            }
        } else {
            k26Var = new k26(this, yk6Var);
        }
        Object objK0 = k26Var.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k26Var.q;
        byte b = 0;
        byte b2 = 1;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(objK0);
                return objK0;
            }
            if (i2 == 2) {
                hzg.W(objK0);
                return objK0;
            }
            if (i2 == 3) {
                z3 = k26Var.h;
                ir5Var = k26Var.n;
                els elsVar4 = k26Var.m;
                coroutineContext = k26Var.l;
                els elsVar5 = k26Var.k;
                fvqVar2 = (fvq) k26Var.j;
                function3 = (Function2) k26Var.i;
                try {
                    hzg.W(objK0);
                    elsVar2 = elsVar4;
                    str = "ROLLBACK TRANSACTION";
                    elsVar = elsVar5;
                    try {
                        i36 i36Var = (i36) objK0;
                        i36Var.getClass();
                        coroutineContext.getClass();
                        i36Var.d = coroutineContext;
                        i36Var.e = new Throwable();
                        if (this.b == this.c && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        elsVar2.b = new pvq(ir5Var, i36Var, z2);
                        obj = elsVar.b;
                        if (obj == null) {
                            pvq pvqVar2 = (pvq) obj;
                            CoroutineContext coroutineContextD = f.d(new u06(this.d, pvqVar2), new lry(pvqVar2, this.e));
                            l26 l26Var = new l26(function3, elsVar, continuation, b2);
                            k26Var.i = fvqVar2;
                            k26Var.j = elsVar;
                            k26Var.k = null;
                            k26Var.l = null;
                            k26Var.m = null;
                            k26Var.n = null;
                            k26Var.q = 4;
                            objK0 = ln1.K0(coroutineContextD, l26Var, k26Var);
                            if (objK0 != vo6Var) {
                                elsVar3 = elsVar;
                                fvqVar = fvqVar2;
                            }
                            return vo6Var;
                        }
                        try {
                            throw new IllegalArgumentException("Required value was null.");
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    th = th;
                } catch (Throwable th4) {
                    th = th4;
                    str = "ROLLBACK TRANSACTION";
                    elsVar = elsVar5;
                }
                fvqVar = fvqVar2;
            } else {
                if (i2 != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                elsVar3 = (els) k26Var.j;
                fvqVar = (fvq) k26Var.i;
                try {
                    hzg.W(objK0);
                    str = "ROLLBACK TRANSACTION";
                } catch (Throwable th5) {
                    elsVar = elsVar3;
                    str = "ROLLBACK TRANSACTION";
                    th = th5;
                }
            }
            pvqVar = (pvq) elsVar3.b;
            if (pvqVar != null) {
                if (!pvqVar.e) {
                    pvqVar.e = true;
                    if (pvqVar.b.b.X0()) {
                        p2j.K(pvqVar.b, str);
                    }
                }
                i36 i36Var2 = pvqVar.b;
                i36Var2.d = null;
                i36Var2.e = null;
                fvqVar.e(i36Var2);
            }
            return objK0;
        }
        hzg.W(objK0);
        if (this.f) {
            szi.a0(21, "Connection pool is closed");
            throw null;
        }
        pvq pvqVar3 = (pvq) this.e.get();
        if (pvqVar3 == null) {
            u06 u06Var = (u06) k26Var.getContext().get(this.d);
            pvqVar3 = u06Var != null ? u06Var.c : null;
        }
        if (pvqVar3 == null) {
            fvq fvqVar3 = z3 ? this.b : this.c;
            elsVar = new els();
            try {
                CoroutineContext context = k26Var.getContext();
                ir5 ir5Var2 = this.d;
                str = "ROLLBACK TRANSACTION";
                try {
                    long j = this.g;
                    ru5 ru5Var = new ru5(this, z3, (byte) 1);
                    k26Var.i = function2;
                    k26Var.j = fvqVar3;
                    k26Var.k = elsVar;
                    k26Var.l = context;
                    k26Var.m = elsVar;
                    k26Var.n = ir5Var2;
                    k26Var.h = z3;
                    k26Var.q = 3;
                    Object objB = fvqVar3.b(j, ru5Var, k26Var);
                    if (objB != vo6Var) {
                        function3 = function2;
                        coroutineContext = context;
                        ir5Var = ir5Var2;
                        fvqVar2 = fvqVar3;
                        objK0 = objB;
                        elsVar2 = elsVar;
                        i36 i36Var3 = (i36) objK0;
                        i36Var3.getClass();
                        coroutineContext.getClass();
                        i36Var3.d = coroutineContext;
                        i36Var3.e = new Throwable();
                        if (this.b == this.c) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        elsVar2.b = new pvq(ir5Var, i36Var3, z2);
                        obj = elsVar.b;
                        if (obj == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        pvq pvqVar4 = (pvq) obj;
                        CoroutineContext coroutineContextD2 = f.d(new u06(this.d, pvqVar4), new lry(pvqVar4, this.e));
                        l26 l26Var2 = new l26(function3, elsVar, continuation, b2);
                        k26Var.i = fvqVar2;
                        k26Var.j = elsVar;
                        k26Var.k = null;
                        k26Var.l = null;
                        k26Var.m = null;
                        k26Var.n = null;
                        k26Var.q = 4;
                        objK0 = ln1.K0(coroutineContextD2, l26Var2, k26Var);
                        if (objK0 != vo6Var) {
                            elsVar3 = elsVar;
                            fvqVar = fvqVar2;
                            pvqVar = (pvq) elsVar3.b;
                            if (pvqVar != null) {
                                if (!pvqVar.e) {
                                    pvqVar.e = true;
                                    if (pvqVar.b.b.X0()) {
                                        p2j.K(pvqVar.b, str);
                                    }
                                }
                                i36 i36Var4 = pvqVar.b;
                                i36Var4.d = null;
                                i36Var4.e = null;
                                fvqVar.e(i36Var4);
                            }
                            return objK0;
                        }
                        th = th;
                        fvqVar = fvqVar2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = str;
                    th = th;
                    fvqVar = fvqVar3;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                str = "ROLLBACK TRANSACTION";
            }
        } else {
            if (!z3 && pvqVar3.c) {
                szi.a0(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (k26Var.getContext().get(this.d) == null) {
                CoroutineContext coroutineContextD3 = f.d(new u06(this.d, pvqVar3), new lry(pvqVar3, this.e));
                l26 l26Var3 = new l26(function2, pvqVar3, continuation, b);
                k26Var.q = 1;
                Object objK1 = ln1.K0(coroutineContextD3, l26Var3, k26Var);
                if (objK1 != vo6Var) {
                    return objK1;
                }
            } else {
                k26Var.q = 2;
                Object objInvoke = function2.invoke(pvqVar3, k26Var);
                if (objInvoke != vo6Var) {
                    return objInvoke;
                }
            }
        }
        return vo6Var;
        try {
            throw th;
        } catch (Throwable th8) {
            try {
                pvq pvqVar5 = (pvq) elsVar.b;
                if (pvqVar5 == null) {
                    throw th8;
                }
                if (!pvqVar5.e) {
                    pvqVar5.e = true;
                    if (pvqVar5.b.b.X0()) {
                        p2j.K(pvqVar5.b, str);
                    }
                }
                i36 i36Var5 = pvqVar5.b;
                i36Var5.d = null;
                i36Var5.e = null;
                fvqVar.e(i36Var5);
                throw th8;
            } catch (Throwable th9) {
                lza.a(th, th9);
                throw th8;
            }
        }
    }

    public m26(zk60 zk60Var) {
        this.d = new ir5();
        this.e = new ThreadLocal();
        vu9 vu9Var = wu9.c;
        this.g = bb20.G0(30, cv9.SECONDS);
        fvq fvqVar = new fvq(1, new in3(zk60Var, (byte) 20));
        this.b = fvqVar;
        this.c = fvqVar;
    }
}
