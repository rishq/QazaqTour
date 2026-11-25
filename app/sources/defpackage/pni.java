package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pni implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ihn c;

    public /* synthetic */ pni(ihn ihnVar, byte b) {
        this.b = b;
        this.c = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                ihnVar.b(th);
                break;
            case 1:
                ihnVar.c((fy10) obj);
                break;
            case 2:
                y.b("ListWorker", "Error copying list", (Throwable) obj);
                ihnVar.a();
                break;
            case 3:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                ihnVar.b(th2);
                break;
            case 4:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                ihnVar.b(th3);
                break;
            case 5:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                ihnVar.d(th4);
                break;
            case 6:
                y.b("ListWorker", "Error copying list", (Throwable) obj);
                ihnVar.a();
                break;
            case 7:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                ihnVar.d(th5);
                break;
            case 8:
                Throwable th6 = (Throwable) obj;
                th6.getClass();
                ihnVar.b(th6);
                break;
            case 9:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                ihnVar.c(b40Var);
                break;
            case 10:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                ihnVar.c(b40Var2);
                break;
            case 11:
                b40 b40Var3 = (b40) obj;
                b40Var3.getClass();
                ihnVar.c(b40Var3);
                break;
            case 12:
                ihnVar.b((Throwable) obj);
                break;
            case 13:
                Throwable th7 = (Throwable) obj;
                y.b("UserWorker", "Unable to update facebook connection token", th7);
                th7.getClass();
                ihnVar.b(th7);
                break;
            default:
                Throwable th8 = (Throwable) obj;
                y.b("UserWorker", "Unable to update facebook connection token", th8);
                th8.getClass();
                ihnVar.b(th8);
                break;
        }
        return Unit.a;
    }
}
