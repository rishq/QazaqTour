package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zgu implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ acb c;
    public final /* synthetic */ vi7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ zgu(acb acbVar, vi7 vi7Var, int i, byte b) {
        this.b = b;
        this.c = acbVar;
        this.d = vi7Var;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        vi7 vi7Var = this.d;
        acb acbVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                u2j.c(acbVar, vi7Var, rk5Var, p45.i0(i | 1));
                break;
            default:
                u2j.v(acbVar, vi7Var, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
