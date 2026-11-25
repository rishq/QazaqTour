package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class msv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qsv c;

    public /* synthetic */ msv(qsv qsvVar, long j, byte b) {
        this.b = b;
        this.c = qsvVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        qsv qsvVar = this.c;
        switch (b) {
            case 0:
                xsv xsvVar = (xsv) obj;
                xsvVar.getClass();
                return qsvVar.b.g(lbr.FOREGROUND, xsvVar);
            case 1:
                xsv xsvVar2 = (xsv) obj;
                xsvVar2.getClass();
                return qsvVar.b.g(lbr.BACKGROUND, xsvVar2);
            case 2:
                xsv xsvVar3 = (xsv) obj;
                xsvVar3.getClass();
                zdk zdkVar = qsvVar.b;
                return ((vge) zdkVar.b).b(new wgw(xsvVar3, wsv.NORMAL_END, (xxg) zdkVar.e, true, null));
            default:
                xsv xsvVar4 = (xsv) obj;
                xsvVar4.getClass();
                return qsvVar.b.g(lbr.BACKGROUND, xsvVar4);
        }
    }
}
