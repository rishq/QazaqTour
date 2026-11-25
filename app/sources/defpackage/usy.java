package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class usy implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cf7 c;

    public /* synthetic */ usy(cf7 cf7Var, byte b) {
        this.b = b;
        this.c = cf7Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        cf7 cf7Var = this.c;
        switch (b) {
            case 0:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                y.a((String) cf7Var.c, "started download for " + s0kVar);
                return Unit.a;
            default:
                Throwable th = (Throwable) obj;
                synchronized (cf7Var.j) {
                    cf7Var.b = true;
                    y.e((String) cf7Var.c, "Downloads available");
                    Unit unit = Unit.a;
                }
                y.b((String) cf7Var.c, "Error retriving map to download", th);
                return Unit.a;
        }
    }
}
