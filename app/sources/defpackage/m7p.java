package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m7p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ p7p c;

    public /* synthetic */ m7p(p7p p7pVar, byte b) {
        this.b = b;
        this.c = p7pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        t7p t7pVar = t7p.a;
        p7p p7pVar = this.c;
        y8p y8pVar = (y8p) obj;
        switch (b) {
            case 0:
                y8pVar.getClass();
                y8p y8pVar2 = (y8p) p7pVar.d.U4();
                y8pVar2.getClass();
                return y8p.c(y8pVar2, 0L, null, null, new lpu(y8pVar2.e.b, ""), null, null, false, 247);
            case 1:
                y8pVar.getClass();
                y8p y8pVar3 = (y8p) p7pVar.d.U4();
                y8pVar3.getClass();
                return y8p.c(y8pVar3, 0L, q7p.a, null, null, null, null, false, 253);
            case 2:
                y8pVar.getClass();
                y8p y8pVar4 = (y8p) p7pVar.d.U4();
                y8pVar4.getClass();
                return y8p.c(y8pVar4, 0L, null, null, new lpu(y8pVar4.e.b, ""), null, null, false, 247);
            case 3:
                y8pVar.getClass();
                return ga6.i((y8p) p7pVar.d.U4(), t7pVar);
            default:
                y8pVar.getClass();
                return ga6.i((y8p) p7pVar.d.U4(), t7pVar);
        }
    }
}
