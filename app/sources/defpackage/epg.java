package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class epg implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ jqg c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ epg(jqg jqgVar, o7l o7lVar) {
        this.c = jqgVar;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.d;
        jqg jqgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int i = jqgVar.b;
                    int i2 = jqgVar.c;
                    String str = jqgVar.e;
                    d3j.j(new iir(i, i2, str != null ? new whr(new apy(str)) : vhr.a, false), o7lVar, wceVar, 8, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                sm30.j(jqgVar, o7lVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ epg(jqg jqgVar, o7l o7lVar, int i) {
        this.c = jqgVar;
        this.d = o7lVar;
    }
}
