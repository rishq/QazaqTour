package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ptu implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ptu(int i, gh5 gh5Var, gh5 gh5Var2, Function2 function2, eil eilVar, Function2 function3, y3e y3eVar, ttu ttuVar) {
        this.c = i;
        this.d = gh5Var;
        this.e = gh5Var2;
        this.f = function2;
        this.h = eilVar;
        this.g = function3;
        this.i = y3eVar;
        this.j = ttuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        b4e b4eVar = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        switch (b) {
            case 0:
                gh5 gh5Var = (gh5) obj8;
                gh5 gh5Var2 = (gh5) obj7;
                Function2 function2 = (Function2) obj6;
                eil eilVar = (eil) obj5;
                Function2 function3 = (Function2) b4eVar;
                y3e y3eVar = (y3e) obj4;
                ttu ttuVar = (ttu) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    rtu.c(this.c, gh5Var, gh5Var2, szr.K(545329543, wceVar, new y3s(y3eVar, ttuVar, (byte) 15)), function2, eilVar, function3, wceVar, 24576);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                g000.b((h000) obj8, (z340) obj7, (dol) obj6, (Function1) b4eVar, (Function0) obj5, (baw) obj4, (o7l) obj3, (rk5) obj, p45.i0(this.c | 1));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ptu(h000 h000Var, z340 z340Var, dol dolVar, Function1 function1, Function0 function0, baw bawVar, o7l o7lVar, int i) {
        this.d = h000Var;
        this.e = z340Var;
        this.f = dolVar;
        this.g = function1;
        this.h = function0;
        this.i = bawVar;
        this.j = o7lVar;
        this.c = i;
    }
}
