package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m63 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lvw c;

    public /* synthetic */ m63(xh xhVar, lvw lvwVar, byte b) {
        this.b = b;
        this.c = lvwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        lvw lvwVar = this.c;
        switch (b) {
            case 0:
                kvw kvwVar = lvwVar.d;
                tnv.O0.getClass();
                String str = ss4.v;
                tfj.k(kvwVar, "NoFile-BaseServerToDeviceSynchronizationHelper", "Unable to perform retrieve for sync type user_photos", (Throwable) obj, null, null, 24);
                return Boolean.FALSE;
            case 1:
                kvw kvwVar2 = lvwVar.d;
                tnv.O0.getClass();
                String str2 = ss4.v;
                tfj.k(kvwVar2, "NoFile-BaseServerToDeviceSynchronizationHelper", "Unable to perform deletes for sync type user_photos", (Throwable) obj, null, null, 24);
                return Boolean.FALSE;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                tfj.i(lvwVar.d, "KmpSmootherLogging", str3, null, 12);
                return Unit.a;
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                tfj.b(lvwVar.d, "KmpSmootherLogging", str4, null, 12);
                return Unit.a;
            case 4:
                String str5 = (String) obj;
                str5.getClass();
                tfj.h(lvwVar.d, "KmpSmootherLogging", str5, null, null, null, 28);
                return Unit.a;
            default:
                String str6 = (String) obj;
                str6.getClass();
                tfj.k(lvwVar.d, "KmpSmootherLogging", str6, null, null, null, 28);
                return Unit.a;
        }
    }

    public /* synthetic */ m63(lvw lvwVar, byte b) {
        this.b = b;
        this.c = lvwVar;
    }
}
