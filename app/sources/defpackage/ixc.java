package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ixc implements gax {
    public final File a;
    public final rfw b;
    public final x6a c;
    public final AtomicBoolean d;
    public final oil e;

    public ixc(File file, rfw rfwVar, x6a x6aVar) {
        rfwVar.getClass();
        this.a = file;
        this.b = rfwVar;
        this.c = x6aVar;
        this.d = new AtomicBoolean(false);
        this.e = uq50.f();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[Catch: all -> 0x00fe, IOException -> 0x0100, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0100, blocks: (B:43:0x00c2, B:51:0x00df, B:52:0x00fd, B:60:0x010b, B:67:0x011a, B:66:0x0117), top: B:87:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: all -> 0x00fe, IOException -> 0x0100, TRY_ENTER, TryCatch #4 {IOException -> 0x0100, blocks: (B:43:0x00c2, B:51:0x00df, B:52:0x00fd, B:60:0x010b, B:67:0x011a, B:66:0x0117), top: B:87:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010b A[Catch: all -> 0x00fe, IOException -> 0x0100, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0100, blocks: (B:43:0x00c2, B:51:0x00df, B:52:0x00fd, B:60:0x010b, B:67:0x011a, B:66:0x0117), top: B:87:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00df, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [hxc, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v3, types: [mil] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [mil] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, oil] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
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
        ?? hxcVar;
        ?? r11;
        ?? r10;
        ?? r9;
        File file;
        xxc xxcVar;
        Throwable th;
        xxc xxcVar2;
        ?? r1;
        File file2;
        if (yk6Var instanceof hxc) {
            hxc hxcVar2 = (hxc) yk6Var;
            int i = hxcVar2.m;
            if ((i & Level.ALL_INT) != 0) {
                hxcVar2.m = i - Level.ALL_INT;
                hxcVar = hxcVar2;
            } else {
                hxcVar = new hxc(this, yk6Var);
            }
        } else {
            hxcVar = new hxc(this, yk6Var);
        }
        Object obj = hxcVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hxcVar.m;
        boolean z = true;
        File file3 = this.a;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                hzg.W(obj);
                                if (this.d.get()) {
                                    k530.f("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        k530.n(rr4.i(file3, "Unable to create parent directories of "));
                                        return null;
                                    }
                                }
                                hxcVar.h = ba8Var;
                                ?? r12 = this.e;
                                hxcVar.i = r12;
                                hxcVar.m = 1;
                                Object objA = r12.a(hxcVar);
                                r9 = r12;
                                r10 = ba8Var;
                                if (objA != vo6Var) {
                                }
                                return vo6Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    k530.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                xxcVar2 = hxcVar.j;
                                File file4 = (File) hxcVar.i;
                                mil milVar = (mil) hxcVar.h;
                                try {
                                    hzg.W(obj);
                                    r1 = milVar;
                                    file2 = file4;
                                    Unit unit = Unit.a;
                                    try {
                                        xxcVar2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        try {
                                            Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            z = false;
                                        }
                                        if (!z) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    Unit unit2 = Unit.a;
                                    r1.c(null);
                                    return Unit.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        xxcVar2.close();
                                    } catch (Throwable th4) {
                                        lza.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            mil milVar2 = (mil) hxcVar.i;
                            Function2 function2 = (Function2) hxcVar.h;
                            hzg.W(obj);
                            r9 = milVar2;
                            r10 = function2;
                            hxcVar.h = r9;
                            hxcVar.i = file;
                            hxcVar.j = xxcVar;
                            hxcVar.m = 2;
                            if (r10.invoke(xxcVar, hxcVar) != vo6Var) {
                                r1 = r9;
                                file2 = file;
                                xxcVar2 = xxcVar;
                                Unit unit3 = Unit.a;
                                xxcVar2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    if (!z) {
                                        throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                Unit unit4 = Unit.a;
                                r1.c(null);
                                return Unit.a;
                            }
                            return vo6Var;
                        } catch (Throwable th5) {
                            th = th5;
                            xxcVar2 = xxcVar;
                            xxcVar2.close();
                            throw th;
                        }
                        xxcVar = new xxc(file);
                    } catch (IOException e) {
                        e = e;
                        r11 = file;
                        if (!r11.exists()) {
                            throw e;
                        }
                        r11.delete();
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + DiskFileUpload.postfix);
                } catch (Throwable th6) {
                    hxcVar = r9;
                    th = th6;
                    hxcVar.c(null);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                r11 = ba8Var;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // defpackage.lr4
    public final void close() {
        this.d.set(true);
        this.c.invoke();
    }

    @Override // defpackage.gax
    public final rfw d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:33:0x006f, B:42:0x0080, B:41:0x007d, B:38:0x0078), top: B:49:0x0022, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ixc] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [v61] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    @Override // defpackage.gax
    public final Object e(v61 v61Var, yk6 yk6Var) throws Throwable {
        gxc gxcVar;
        ?? TryLock;
        Throwable th;
        zwc zwcVar;
        ?? r6;
        if (yk6Var instanceof gxc) {
            gxcVar = (gxc) yk6Var;
            int i = gxcVar.l;
            if ((i & Level.ALL_INT) != 0) {
                gxcVar.l = i - Level.ALL_INT;
            } else {
                gxcVar = new gxc(this, yk6Var);
            }
        } else {
            gxcVar = new gxc(this, yk6Var);
        }
        Object obj = gxcVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gxcVar.l;
        oil oilVar = this.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = gxcVar.h;
                zwcVar = gxcVar.i;
                try {
                    hzg.W(obj);
                    r6 = this;
                    try {
                        zwcVar.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        oilVar.c(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        zwcVar.close();
                    } catch (Throwable th4) {
                        lza.a(th, th4);
                    }
                    throw th;
                }
            }
            hzg.W(obj);
            if (this.d.get()) {
                k530.f("StorageConnection has already been disposed.");
                return null;
            }
            TryLock = oilVar.tryLock();
            try {
                zwc zwcVar2 = new zwc(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) TryLock);
                    gxcVar.i = zwcVar2;
                    gxcVar.h = TryLock;
                    gxcVar.l = 1;
                    Object objInvoke = v61Var.invoke(zwcVar2, boolValueOf, gxcVar);
                    if (objInvoke == vo6Var) {
                        return vo6Var;
                    }
                    obj = objInvoke;
                    r6 = TryLock == true ? 1 : 0;
                    zwcVar = zwcVar2;
                    zwcVar.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        oilVar.c(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = TryLock == true ? 1 : 0;
                    zwcVar = zwcVar2;
                    zwcVar.close();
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
        }
    }
}
