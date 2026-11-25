package defpackage;

import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yjb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pz1 c;
    public final /* synthetic */ x0o d;

    public /* synthetic */ yjb(pz1 pz1Var, x0o x0oVar, byte b) {
        this.b = b;
        this.c = pz1Var;
        this.d = x0oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        x0o x0oVar = this.d;
        pz1 pz1Var = this.c;
        switch (b) {
            case 0:
                long j = ((t0o) x0oVar).a.a;
                z13 z13Var = pz1Var.a;
                int i = AreaTrailListActivity.A;
                z13Var.startActivity(b0f.D(j, z13Var));
                break;
            default:
                pz1Var.b.invoke(Long.valueOf(((t0o) x0oVar).a.a));
                break;
        }
        return Unit.a;
    }
}
