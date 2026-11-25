package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q3o implements gax {
    public final mxc a;
    public final oqp b;
    public final us5 c;
    public final rfw d;
    public final m3o e;
    public final xi50 f;
    public final oil g;

    public q3o(mxc mxcVar, oqp oqpVar, us5 us5Var, rfw rfwVar, m3o m3oVar) {
        oqpVar.getClass();
        rfwVar.getClass();
        this.a = mxcVar;
        this.b = oqpVar;
        this.c = us5Var;
        this.d = rfwVar;
        this.e = m3oVar;
        this.f = new xi50((byte) 5);
        this.g = uq50.f();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[Catch: all -> 0x00ba, IOException -> 0x00bd, TRY_ENTER, TryCatch #5 {all -> 0x00ba, blocks: (B:38:0x00b0, B:40:0x00b6, B:46:0x00c1, B:49:0x00c9, B:56:0x00d7, B:55:0x00d4), top: B:81:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: all -> 0x00ba, IOException -> 0x00bd, TRY_LEAVE, TryCatch #5 {all -> 0x00ba, blocks: (B:38:0x00b0, B:40:0x00b6, B:46:0x00c1, B:49:0x00c9, B:56:0x00d7, B:55:0x00d4), top: B:81:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9 A[Catch: all -> 0x00ba, IOException -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00ba, blocks: (B:38:0x00b0, B:40:0x00b6, B:46:0x00c1, B:49:0x00c9, B:56:0x00d7, B:55:0x00d4), top: B:81:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [oqp] */
    /* JADX WARN: Type inference failed for: r0v4, types: [oqp] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [mil] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [oqp] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [mil] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [mxc] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.gax
    public final Object c(ba8 ba8Var, yk6 yk6Var) throws Throwable {
        p3o p3oVar;
        ?? r11;
        ?? D;
        oqp oqpVarB;
        Function2 function2;
        s3o s3oVar;
        Throwable th;
        lr4 lr4Var;
        ?? r10;
        ?? r0;
        if (yk6Var instanceof p3o) {
            p3oVar = (p3o) yk6Var;
            int i = p3oVar.m;
            if ((i & Level.ALL_INT) != 0) {
                p3oVar.m = i - Level.ALL_INT;
            } else {
                p3oVar = new p3o(this, yk6Var);
            }
        } else {
            p3oVar = new p3o(this, yk6Var);
        }
        Object obj = p3oVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p3oVar.m;
        oqp oqpVar = this.b;
        ?? r7 = this.a;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                hzg.W(obj);
                                if (((AtomicBoolean) this.f.c).get()) {
                                    k530.f("StorageConnection has already been disposed.");
                                    return null;
                                }
                                oqpVarB = oqpVar.b();
                                if (oqpVarB == null) {
                                    k530.f("must have a parent path");
                                    return null;
                                }
                                r7.c(oqpVarB);
                                p3oVar.h = ba8Var;
                                p3oVar.i = oqpVarB;
                                oil oilVar = this.g;
                                p3oVar.j = oilVar;
                                p3oVar.m = 1;
                                Object objA = oilVar.a(p3oVar);
                                function2 = ba8Var;
                                r11 = oilVar;
                                if (objA != vo6Var) {
                                }
                                return vo6Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    k530.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                lr4Var = (lr4) p3oVar.j;
                                oqp oqpVar2 = p3oVar.i;
                                mil milVar = (mil) p3oVar.h;
                                try {
                                    hzg.W(obj);
                                    r0 = milVar;
                                    r10 = oqpVar2;
                                    Unit unit = Unit.a;
                                    try {
                                        lr4Var.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r7.h(r10)) {
                                        r7.b(r10, oqpVar);
                                    }
                                    Unit unit2 = Unit.a;
                                    r0.c(null);
                                    return Unit.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        lr4Var.close();
                                    } catch (Throwable th4) {
                                        lza.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            mil milVar2 = (mil) p3oVar.j;
                            oqpVarB = p3oVar.i;
                            Function2 function3 = (Function2) p3oVar.h;
                            hzg.W(obj);
                            r11 = milVar2;
                            function2 = function3;
                            p3oVar.h = r11;
                            p3oVar.i = D;
                            p3oVar.j = s3oVar;
                            p3oVar.m = 2;
                            if (function2.invoke(s3oVar, p3oVar) != vo6Var) {
                                r10 = D;
                                lr4Var = s3oVar;
                                r0 = r11;
                                Unit unit3 = Unit.a;
                                lr4Var.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r7.h(r10)) {
                                    r7.b(r10, oqpVar);
                                }
                                Unit unit4 = Unit.a;
                                r0.c(null);
                                return Unit.a;
                            }
                            return vo6Var;
                        } catch (Throwable th5) {
                            th = th5;
                            lr4Var = s3oVar;
                            lr4Var.close();
                            throw th;
                        }
                        r7.f(D);
                        s3oVar = new s3o(r7, D, this.c);
                    } catch (IOException e) {
                        e = e;
                        if (r7.h(D)) {
                            try {
                                r7.f(D);
                            } catch (IOException unused) {
                            }
                        }
                        throw e;
                    }
                    D = oqpVarB.d(oqpVar.name().concat(DiskFileUpload.postfix));
                } catch (Throwable th6) {
                    th = th6;
                    r11.c(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                r11 = DiskFileUpload.postfix;
                r11.c(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = DiskFileUpload.postfix;
            D = ba8Var;
        }
    }

    @Override // defpackage.lr4
    public final void close() {
        ((AtomicBoolean) this.f.c).set(true);
        this.e.invoke();
    }

    @Override // defpackage.gax
    public final rfw d() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:33:0x0077, B:42:0x0088, B:41:0x0085, B:38:0x0080), top: B:51:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0, types: [q3o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [v61] */
    @Override // defpackage.gax
    public final Object e(v61 v61Var, yk6 yk6Var) throws Throwable {
        o3o o3oVar;
        ?? TryLock;
        Throwable th;
        l3o l3oVar;
        ?? r8;
        if (yk6Var instanceof o3o) {
            o3oVar = (o3o) yk6Var;
            int i = o3oVar.l;
            if ((i & Level.ALL_INT) != 0) {
                o3oVar.l = i - Level.ALL_INT;
            } else {
                o3oVar = new o3o(this, yk6Var);
            }
        } else {
            o3oVar = new o3o(this, yk6Var);
        }
        Object obj = o3oVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o3oVar.l;
        oil oilVar = this.g;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = o3oVar.h;
                l3oVar = o3oVar.i;
                try {
                    hzg.W(obj);
                    r8 = this;
                    try {
                        l3oVar.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r8 != 0) {
                        oilVar.c(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        l3oVar.close();
                    } catch (Throwable th4) {
                        lza.a(th, th4);
                    }
                    throw th;
                }
            }
            hzg.W(obj);
            if (((AtomicBoolean) this.f.c).get()) {
                k530.f("StorageConnection has already been disposed.");
                return null;
            }
            TryLock = oilVar.tryLock();
            try {
                l3o l3oVar2 = new l3o(this.a, this.b, this.c);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) TryLock);
                    o3oVar.i = l3oVar2;
                    o3oVar.h = TryLock;
                    o3oVar.l = 1;
                    Object objInvoke = v61Var.invoke(l3oVar2, boolValueOf, o3oVar);
                    if (objInvoke == vo6Var) {
                        return vo6Var;
                    }
                    obj = objInvoke;
                    r8 = TryLock == true ? 1 : 0;
                    l3oVar = l3oVar2;
                    l3oVar.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r8 != 0) {
                        oilVar.c(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = TryLock == true ? 1 : 0;
                    l3oVar = l3oVar2;
                    l3oVar.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (TryLock != 0) {
                    oilVar.c(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            TryLock = this;
            if (TryLock != 0) {
                oilVar.c(null);
            }
            throw th;
        }
    }
}
