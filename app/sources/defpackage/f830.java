package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f830 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public /* synthetic */ long i;
    public final /* synthetic */ long j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Serializable m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f830(g830 g830Var, vfe vfeVar, c2r c2rVar, long j, Continuation continuation) {
        super(2, continuation);
        this.k = g830Var;
        this.l = vfeVar;
        this.m = c2rVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Serializable serializable = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                f830 f830Var = new f830((g830) this.k, (vfe) obj2, (c2r) serializable, this.j, continuation);
                f830Var.i = ((wu9) obj).b;
                return f830Var;
            default:
                f830 f830Var2 = new f830((sb60) obj2, this.i, this.j, (xf30) serializable, continuation);
                f830Var2.k = obj;
                return f830Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                wu9 wu9Var = (wu9) obj;
                long j = wu9Var.b;
                return ((f830) create(wu9Var, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((f830) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0171 A[Catch: Exception -> 0x0054, TryCatch #2 {Exception -> 0x0054, blocks: (B:5:0x002a, B:8:0x0034, B:11:0x0057, B:13:0x0068, B:14:0x0090, B:16:0x0096, B:20:0x00a4, B:21:0x00a6, B:23:0x00ca, B:41:0x0163, B:42:0x016b, B:44:0x0171, B:45:0x01ab, B:48:0x01b0), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01af  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0171, please report this as an issue */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        String[] strArr;
        Object fctVar;
        Throwable thB;
        byte b = this.h;
        Object obj2 = this.l;
        Serializable serializable = this.m;
        switch (b) {
            case 0:
                long j2 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g830 g830Var = (g830) this.k;
                return p45.G(new cgu(new jv8(g830Var, (vfe) obj2, (c2r) serializable, this.j, j2, null)), g830Var.n);
            default:
                xf30 xf30Var = (xf30) serializable;
                long j3 = this.i;
                sb60 sb60Var = (sb60) obj2;
                dl30 dl30Var = (dl30) sb60Var.d;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    File fileO = sb60Var.o();
                    long j4 = this.j;
                    if (fileO == null) {
                        dl30.g(dl30Var, "Current directory is null in copyFiles", null, "startTime: " + j3 + ", endTime: " + j4, 26);
                        xf30Var.invoke(null);
                        return Unit.a;
                    }
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    File fileA = sb60Var.a(string);
                    if (fileA == null) {
                        dl30.g(dl30Var, "Failed to create recording directory", null, "ID: " + string + ", startTime: " + j3 + ", endTime: " + j4, 26);
                        xf30Var.invoke(null);
                        return Unit.a;
                    }
                    File fileO2 = sb60Var.o();
                    String[] list = fileO2 != null ? fileO2.list(new sj30(j3, j4)) : null;
                    int i = 0;
                    if (list == null) {
                        list = new String[0];
                    }
                    String[] strArr2 = list;
                    int i2 = 62;
                    dl30.f(dl30Var, "Copying " + strArr2.length + " files from " + j3 + " to " + j4, null, 62);
                    if (strArr2.length == 0) {
                        dl30.i(dl30Var, "No files found to copy in time range " + j3 + " to " + j4, null, null, null, 62);
                        byc.h(fileA);
                        xf30Var.invoke(null);
                        return Unit.a;
                    }
                    try {
                        ect ectVar = gct.c;
                        int length = strArr2.length;
                        while (i < length) {
                            String str = strArr2[i];
                            str.getClass();
                            File file = new File(fileO, str);
                            File file2 = new File(fileA, str);
                            if (file.exists()) {
                                j = j4;
                                strArr = strArr2;
                                byc.g(file, file2);
                                dl30.f(dl30Var, "Copied file: " + str, null, i2);
                            } else {
                                strArr = strArr2;
                                int i3 = i2;
                                j = j4;
                                try {
                                    dl30.i(dl30Var, "Source file does not exist: " + file.getPath(), null, null, null, 62);
                                    i2 = i3;
                                } catch (Throwable th) {
                                    th = th;
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                    thB = gct.b(fctVar);
                                    if (thB != null) {
                                        byc.h(fileA);
                                        dl30.g(dl30Var, "Error copying files", null, "Exception: " + thB.getMessage() + ", Files: " + strArr.length + ", StartTime: " + j3 + ", EndTime: " + j, 26);
                                    }
                                    if (fctVar instanceof fct) {
                                        fctVar = null;
                                    }
                                    xf30Var.invoke((String) fctVar);
                                    return Unit.a;
                                }
                            }
                            i++;
                            strArr2 = strArr;
                            j4 = j;
                        }
                        j = j4;
                        strArr = strArr2;
                        fctVar = fileA.getPath();
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        j = j4;
                        strArr = strArr2;
                    }
                    thB = gct.b(fctVar);
                    if (thB != null) {
                        byc.h(fileA);
                        dl30.g(dl30Var, "Error copying files", null, "Exception: " + thB.getMessage() + ", Files: " + strArr.length + ", StartTime: " + j3 + ", EndTime: " + j, 26);
                    }
                    if (fctVar instanceof fct) {
                        fctVar = null;
                    }
                    xf30Var.invoke((String) fctVar);
                    return Unit.a;
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    dl30.g(dl30Var, "Unexpected error in copyFiles", null, message, 26);
                    xf30Var.invoke(null);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f830(sb60 sb60Var, long j, long j2, xf30 xf30Var, Continuation continuation) {
        super(2, continuation);
        this.l = sb60Var;
        this.i = j;
        this.j = j2;
        this.m = xf30Var;
    }
}
