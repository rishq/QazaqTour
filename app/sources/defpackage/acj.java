package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class acj implements Function0 {
    public final fcj b;
    public final Function0 c;
    public volatile Object d = dcj.NOT_COMPUTED;

    public acj(fcj fcjVar, Function0 function0) {
        this.b = fcjVar;
        this.c = function0;
    }

    public ecj b(boolean z) {
        ecj ecjVarD = this.b.d(null, "in a lazy value");
        if (ecjVarD != null) {
            return ecjVarD;
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue", "recursionDetected"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0037, B:19:0x003c, B:21:0x0040, B:23:0x004b, B:24:0x0050, B:28:0x005f, B:30:0x0065, B:32:0x006b, B:33:0x0072, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0052), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0037, B:19:0x003c, B:21:0x0040, B:23:0x004b, B:24:0x0050, B:28:0x005f, B:30:0x0065, B:32:0x006b, B:33:0x0072, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0052), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0037, B:19:0x003c, B:21:0x0040, B:23:0x004b, B:24:0x0050, B:28:0x005f, B:30:0x0065, B:32:0x006b, B:33:0x0072, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0052), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0050 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0037, B:19:0x003c, B:21:0x0040, B:23:0x004b, B:24:0x0050, B:28:0x005f, B:30:0x0065, B:32:0x006b, B:33:0x0072, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0052), top: B:39:0x0011, inners: #1 }] */
    @Override // kotlin.jvm.functions.Function0
    public Object invoke() throws Throwable {
        ecj ecjVarB;
        Object obj = this.d;
        if (!(obj instanceof dcj)) {
            cn1.t0(obj);
            return obj;
        }
        this.b.a.lock();
        try {
            Object objInvoke = this.d;
            if (objInvoke instanceof dcj) {
                dcj dcjVar = dcj.COMPUTING;
                if (objInvoke == dcjVar) {
                    this.d = dcj.RECURSION_WAS_DETECTED;
                    ecj ecjVarB2 = b(true);
                    if (!ecjVarB2.d()) {
                        objInvoke = ecjVarB2.c();
                    } else if (objInvoke == dcj.RECURSION_WAS_DETECTED) {
                        ecjVarB = b(false);
                        if (ecjVarB.d()) {
                            this.d = dcjVar;
                            try {
                                objInvoke = this.c.invoke();
                                a(objInvoke);
                                this.d = objInvoke;
                            } catch (Throwable th) {
                                if (sao.Q(th)) {
                                    this.d = dcj.NOT_COMPUTED;
                                    throw th;
                                }
                                if (this.d == dcj.COMPUTING) {
                                    this.d = new sa30(th);
                                }
                                this.b.b.getClass();
                                sao.V(th);
                                throw null;
                            }
                        } else {
                            objInvoke = ecjVarB.c();
                        }
                    } else {
                        this.d = dcjVar;
                        objInvoke = this.c.invoke();
                        a(objInvoke);
                        this.d = objInvoke;
                    }
                } else if (objInvoke == dcj.RECURSION_WAS_DETECTED) {
                    ecjVarB = b(false);
                    if (ecjVarB.d()) {
                        objInvoke = ecjVarB.c();
                    } else {
                        this.d = dcjVar;
                        objInvoke = this.c.invoke();
                        a(objInvoke);
                        this.d = objInvoke;
                    }
                } else {
                    this.d = dcjVar;
                    objInvoke = this.c.invoke();
                    a(objInvoke);
                    this.d = objInvoke;
                }
            } else {
                cn1.t0(objInvoke);
            }
            this.b.a.unlock();
            return objInvoke;
        } catch (Throwable th2) {
            this.b.a.unlock();
            throw th2;
        }
    }

    public void a(Object obj) {
    }
}
