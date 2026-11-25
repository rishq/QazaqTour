package defpackage;

import ch.qos.logback.classic.Level;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class l3o implements r0s {
    public final mxc a;
    public final oqp b;
    public final xi50 c;

    public l3o(mxc mxcVar, oqp oqpVar, us5 us5Var) {
        oqpVar.getClass();
        this.a = mxcVar;
        this.b = oqpVar;
        this.c = new xi50((byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec A[Catch: Exception -> 0x00ed, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x00ed, blocks: (B:76:0x00ec, B:52:0x00a6), top: B:94:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [l3o] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [l3o] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [l3o] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [l3o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [l3o] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v34, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static Object f(l3o l3oVar, yk6 yk6Var) throws Exception {
        k3o k3oVar;
        mxc mxcVar;
        oqp oqpVar;
        j1s j1sVarJ;
        ?? r0;
        j1s j1sVar;
        ?? th;
        Object objA;
        j1s j1sVar2;
        Throwable th2;
        Throwable th3;
        if (yk6Var instanceof k3o) {
            k3oVar = (k3o) yk6Var;
            int i = k3oVar.l;
            if ((i & Level.ALL_INT) != 0) {
                k3oVar.l = i - Level.ALL_INT;
            } else {
                k3oVar = new k3o(l3oVar, yk6Var);
            }
        } else {
            k3oVar = new k3o(l3oVar, yk6Var);
        }
        Object obj = k3oVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r2 = k3oVar.l;
        byte b = 1;
        Object th4 = null;
        try {
            if (r2 == 0) {
                hzg.W(obj);
                if (((AtomicBoolean) l3oVar.c.c).get()) {
                    k530.f("This scope has already been closed.");
                    return null;
                }
                try {
                    j1s j1sVarJ2 = vbh.j(l3oVar.a.w(l3oVar.b));
                    try {
                        k3oVar.h = l3oVar;
                        k3oVar.i = j1sVarJ2;
                        k3oVar.l = 1;
                        Object objA2 = ft10.a.a(new cm3(j1sVarJ2, b), k3oVar);
                        if (objA2 != vo6Var) {
                            r2 = l3oVar;
                            j1sVar2 = j1sVarJ2;
                            obj = objA2;
                            if (j1sVar2 != null) {
                                j1sVar2.close();
                            }
                            th3 = null;
                        }
                    } catch (Throwable th5) {
                        r2 = l3oVar;
                        j1sVar2 = j1sVarJ2;
                        th2 = th5;
                        if (j1sVar2 != null) {
                            j1sVar2.close();
                        }
                        th3 = th2;
                        obj = null;
                    }
                } catch (FileNotFoundException unused) {
                    mxcVar = l3oVar.a;
                    oqpVar = l3oVar.b;
                    if (mxcVar.h(oqpVar)) {
                        ft10 ft10Var = ft10.a;
                        return ft10.b;
                    }
                    try {
                        j1sVarJ = vbh.j(l3oVar.a.w(oqpVar));
                        try {
                            k3oVar.h = l3oVar;
                            k3oVar.i = j1sVarJ;
                            k3oVar.l = 2;
                            objA = ft10.a.a(new cm3(j1sVarJ, b), k3oVar);
                            if (objA != vo6Var) {
                                r0 = l3oVar;
                                j1sVar = j1sVarJ;
                                obj = objA;
                                if (j1sVar != null) {
                                    j1sVar.close();
                                }
                                Object obj2 = th4;
                                th4 = obj;
                                th = obj2;
                                l3oVar = r0;
                                if (th == 0) {
                                    return th4;
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            r0 = l3oVar;
                            j1sVar = j1sVarJ;
                            th = th6;
                            if (j1sVar != null) {
                                j1sVar.close();
                            }
                        }
                    } catch (Exception e) {
                        r0 = l3oVar;
                        e = e;
                        if (e instanceof FileNotFoundException) {
                            throw kf60.V(String.valueOf(r0.b.b()), (FileNotFoundException) e);
                        }
                        throw e;
                    }
                }
                return vo6Var;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j1sVar = k3oVar.i;
                r0 = k3oVar.h;
                try {
                    hzg.W(obj);
                    r0 = r0;
                    if (j1sVar != null) {
                        try {
                            j1sVar.close();
                        } catch (Throwable th7) {
                            th4 = th7;
                        }
                    }
                    Object obj3 = th4;
                    th4 = obj;
                    th = obj3;
                } catch (Throwable th8) {
                    th = th8;
                    if (j1sVar != null) {
                        try {
                            j1sVar.close();
                        } catch (Throwable th9) {
                            try {
                                lza.a(th, th9);
                            } catch (Exception e2) {
                                e = e2;
                                if (e instanceof FileNotFoundException) {
                                    throw kf60.V(String.valueOf(r0.b.b()), (FileNotFoundException) e);
                                }
                                throw e;
                            }
                        }
                    }
                }
                l3oVar = r0;
                if (th == 0) {
                    return th4;
                }
                throw th;
            }
            j1sVar2 = k3oVar.i;
            r2 = k3oVar.h;
            try {
                hzg.W(obj);
                r2 = r2;
                if (j1sVar2 != null) {
                    try {
                        j1sVar2.close();
                    } catch (Throwable th10) {
                        th3 = th10;
                    }
                }
                th3 = null;
            } catch (Throwable th11) {
                th2 = th11;
                if (j1sVar2 != null) {
                    try {
                        j1sVar2.close();
                    } catch (Throwable th12) {
                        lza.a(th2, th12);
                    }
                }
                th3 = th2;
                obj = null;
            }
            if (th3 == null) {
                return obj;
            }
            throw th3;
        } catch (FileNotFoundException unused2) {
            l3oVar = r2;
        }
        mxcVar = l3oVar.a;
        oqpVar = l3oVar.b;
        if (mxcVar.h(oqpVar)) {
            ft10 ft10Var2 = ft10.a;
            return ft10.b;
        }
        j1sVarJ = vbh.j(l3oVar.a.w(oqpVar));
        k3oVar.h = l3oVar;
        k3oVar.i = j1sVarJ;
        k3oVar.l = 2;
        objA = ft10.a.a(new cm3(j1sVarJ, b), k3oVar);
        if (objA != vo6Var) {
            r0 = l3oVar;
            j1sVar = j1sVarJ;
            obj = objA;
            if (j1sVar != null) {
                j1sVar.close();
            }
            Object obj4 = th4;
            th4 = obj;
            th = obj4;
            l3oVar = r0;
            if (th == 0) {
                return th4;
            }
            throw th;
        }
        return vo6Var;
    }

    @Override // defpackage.r0s
    public final Object a(v61 v61Var) {
        return f(this, v61Var);
    }

    @Override // defpackage.lr4
    public final void close() {
        ((AtomicBoolean) this.c.c).set(true);
    }
}
