package defpackage;

import android.os.Build;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lvb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j39 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ lvb(j39 j39Var, uhl uhlVar, byte b) {
        this.b = b;
        this.c = j39Var;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hfq hfqVar = jfq.b;
        uhl uhlVar = this.d;
        j39 j39Var = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(new fp9(j39Var.p0((int) (((uug) obj).a & 4294967295L))));
                return Unit.a;
            case 1:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(new fp9(j39Var.p0((int) (guhVar.g() & 4294967295L))));
                return Unit.a;
            case 2:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                uhlVar.setValue(new fp9(j39Var.p0((int) (guhVar2.g() & 4294967295L))));
                return Unit.a;
            case 3:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                uhlVar.setValue(new fp9(j39Var.p0((int) (guhVar3.g() & 4294967295L))));
                return Unit.a;
            case 4:
                zik zikVar = new zik((Function0) obj, (byte) 17);
                lvb lvbVar = new lvb(j39Var, uhlVar, (byte) 5);
                liv livVar = aoj.a;
                if (Build.VERSION.SDK_INT == 28) {
                    hfqVar = evg.q;
                }
                return new xnj(zikVar, lvbVar, hfqVar);
            case 5:
                ip9 ip9Var = (ip9) obj;
                int iN = j39Var.N(ip9.b(ip9Var.a));
                uhlVar.setValue(new uug((((long) j39Var.N(ip9.a(ip9Var.a))) & 4294967295L) | (((long) iN) << 32)));
                return Unit.a;
            case 6:
                zik zikVar2 = new zik((Function0) obj, (byte) 23);
                lvb lvbVar2 = new lvb(j39Var, uhlVar, (byte) 7);
                liv livVar2 = aoj.a;
                if (Build.VERSION.SDK_INT == 28) {
                    hfqVar = evg.q;
                }
                return new xnj(zikVar2, lvbVar2, hfqVar);
            default:
                ip9 ip9Var2 = (ip9) obj;
                int iN2 = j39Var.N(ip9.b(ip9Var2.a));
                uhlVar.setValue(new uug((((long) j39Var.N(ip9.a(ip9Var2.a))) & 4294967295L) | (((long) iN2) << 32)));
                return Unit.a;
        }
    }
}
