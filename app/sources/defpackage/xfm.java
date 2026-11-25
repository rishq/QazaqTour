package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xfm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ npm c;
    public final /* synthetic */ jom d;
    public final /* synthetic */ t6m e;

    public /* synthetic */ xfm(npm npmVar, jom jomVar, t6m t6mVar) {
        this.c = npmVar;
        this.d = jomVar;
        this.e = t6mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        t6m t6mVar = this.e;
        jom jomVar = this.d;
        npm npmVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                bgm.d(npmVar, jomVar, t6mVar, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bgm.d(npmVar, jomVar, t6mVar, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xfm(npm npmVar, jom jomVar, t6m t6mVar, int i) {
        this.c = npmVar;
        this.d = jomVar;
        this.e = t6mVar;
    }
}
