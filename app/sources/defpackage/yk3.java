package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yk3 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cal c;

    public /* synthetic */ yk3(cal calVar, byte b) {
        this.b = b;
        this.c = calVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        cal calVar = this.c;
        switch (b) {
            case 0:
                return (g98) ((v2y) calVar.d.r().c).getValue();
            case 1:
                return (ifj) ((xvh) calVar.d.k().e).getValue();
            case 2:
                return (m92) calVar.d.k().d;
            case 3:
                return ((blg) calVar.b).a;
            case 4:
                ov9 ov9VarL = calVar.d.l();
                if (ov9VarL != null) {
                    return (ltp) ov9VarL.g;
                }
                return null;
            case 5:
                return ((blg) calVar.b).b();
            case 6:
                return ((blg) calVar.b).f;
            case 7:
                return calVar.d.o();
            case 8:
                return (stg) calVar.d.d().b;
            case 9:
                return ((qtg) calVar.d.d().c).u;
            case 10:
                return (qsv) calVar.d.i().d;
            case 11:
                return calVar.d.i().l();
            case 12:
                return ((zs5) calVar.d.o()).a();
            case 13:
                return (mqh) calVar.d.r().f;
            case 14:
                return ((rua) calVar.d.h()).a();
            case 15:
                return ((rua) calVar.d.h()).g;
            default:
                return (qsv) calVar.d.i().d;
        }
    }
}
