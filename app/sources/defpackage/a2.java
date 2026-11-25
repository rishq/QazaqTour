package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(Object obj, byte b) {
        super(2);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        l7l l7lVar = l7l.b;
        Continuation continuation = null;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((b2) obj3).a(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((x41) obj3).m(((Number) obj).intValue(), (civ) obj2);
                return Unit.a;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO0 = wceVar2.o0();
                    if (objO0 == qk5.a) {
                        objO0 = qa0.o;
                        wceVar2.R0(objO0);
                    }
                    dl5.k(yhv.c(l7lVar, false, (Function1) objO0), (Function2) ((uhl) obj3).getValue(), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Number) obj2).intValue();
                ((q82) obj3).a((rk5) obj, 1);
                return Unit.a;
            case 4:
                o7l o7lVar = (o7l) obj;
                o7l o7lVarE = (m7l) obj2;
                rk5 rk5Var3 = (rk5) obj3;
                if (o7lVarE instanceof ok5) {
                    y3e y3eVar = ((ok5) o7lVarE).c;
                    p310.e(3, y3eVar);
                    o7lVarE = e78.E(rk5Var3, (o7l) y3eVar.invoke(l7lVar, rk5Var3, 0));
                }
                return o7lVar.d(o7lVarE);
            case 5:
                ((Number) obj2).intValue();
                ((nd9) obj3).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                vif vifVar = (vif) obj3;
                ln1.f0(vifVar.Q0(), null, null, new uif(vifVar, ((Number) obj).floatValue(), ((z1o) obj2).a, null), 3);
                return Unit.a;
            case 7:
                ((Number) obj2).intValue();
                ghj.c((MapView) obj3, (rk5) obj, 9);
                return Unit.a;
            case 8:
                ((Number) obj2).intValue();
                ((bwq) obj3).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Number) obj2).intValue();
                ((xwr) obj3).a((rk5) obj, 1);
                return Unit.a;
            case 10:
                ((Number) obj2).intValue();
                ((wxr) obj3).a((rk5) obj, 9);
                return Unit.a;
            case 11:
                ((Number) obj2).intValue();
                ((arw) obj3).a((rk5) obj, 1);
                return Unit.a;
            case 12:
                nex nexVar = (nex) obj;
                nexVar.getClass();
                ((Value) obj2).getClass();
                Value value = (Value) obj3;
                value.getClass();
                byte b2 = 19;
                ln1.f0(nexVar.e, null, null, new mtv(nexVar, new d81(value, nexVar, b2), continuation, b2), 3);
                return Unit.a;
            case 13:
                ((Number) obj2).intValue();
                ((khy) obj3).a((rk5) obj, 1);
                return Unit.a;
            default:
                ((Number) obj2).intValue();
                ((ud20) obj3).a((rk5) obj, 9);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(Object obj, int i, byte b) {
        super(2);
        this.h = b;
        this.i = obj;
    }
}
