package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alltrails.alltrails.R;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bdq implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ bdq(float f, float f2, List list, qq8 qq8Var, float f3, lgl lglVar, lgl lglVar2, o7l o7lVar, o7l o7lVar2, o7l o7lVar3, int i) {
        this.c = f;
        this.d = f2;
        this.f = list;
        this.g = qq8Var;
        this.e = f3;
        this.h = lglVar;
        this.i = lglVar2;
        this.j = o7lVar;
        this.k = o7lVar2;
        this.l = o7lVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m1r m1rVarA;
        gh5 gh5Var;
        xvq xvqVarA;
        h62 d62Var;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        final byte b2 = 1;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.f;
        switch (b) {
            case 0:
                lzq lzqVar = (lzq) obj9;
                or4 or4Var = (or4) obj7;
                lzq lzqVar2 = (lzq) obj8;
                ozq ozqVar = (ozq) obj6;
                hqw hqwVar = (hqw) obj5;
                w5x w5xVar = (w5x) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.A0(-951092213, Integer.valueOf(hqwVar.g()));
                    Locale locale = Locale.US;
                    apy apyVar = new apy("X: ".concat(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) w5xVar.getValue()).floatValue())}, 1))));
                    float f = this.c;
                    p2j.y(apyVar, lzqVar, or4Var, null, f, this.d, wceVar, 0, 8);
                    p2j.y(new apy("Y: ".concat(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) w5xVar2.getValue()).floatValue())}, 1)))), lzqVar2, or4Var, null, f, this.e, wceVar, 0, 8);
                    wceVar.w(false);
                    jy9 jy9Var = jy9.r;
                    apy apyVar2 = new apy("Reset Default");
                    boolean zJ = wceVar.j(ozqVar) | wceVar.j(lzqVar) | wceVar.j(lzqVar2);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new f32(ozqVar, lzqVar, lzqVar2, hqwVar);
                        wceVar.R0(objO0);
                    }
                    jy9Var.y(apyVar2, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                rjw.d(this.c, this.d, (List) obj9, (qq8) obj8, this.e, (lgl) obj7, (lgl) obj6, (o7l) obj5, (o7l) obj4, (o7l) obj3, (rk5) obj, p45.i0(14155777));
                return Unit.a;
            default:
                final i5z i5zVar = (i5z) obj9;
                zis zisVar = (zis) obj8;
                final Function1 function1 = (Function1) obj7;
                final Function1 function2 = (Function1) obj6;
                Function0 function0 = (Function0) obj5;
                Function1 function3 = (Function1) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    w2l w2lVar = w2l.n;
                    o7l o7lVarV = phw.v(l7l.b, 3);
                    boolean zH = wceVar2.h(i5zVar) | wceVar2.h(zisVar);
                    float f2 = this.c;
                    boolean zE = zH | wceVar2.e(f2);
                    Object objO1 = wceVar2.o0();
                    if (zE || objO1 == pk5Var) {
                        objO1 = new td1(i5zVar, zisVar, f2, uhlVar);
                        wceVar2.R0(objO1);
                    }
                    o7l o7lVarH0 = ut3.H0(vbh.S(o7lVarV, (y3e) objO1), this.d, 0.0f, 2);
                    Tooltip tooltip = i5zVar.i;
                    boolean zH2 = wceVar2.h(function1) | wceVar2.h(i5zVar);
                    Object objO2 = wceVar2.o0();
                    if (zH2 || objO2 == pk5Var) {
                        final byte b3 = 0;
                        objO2 = new Function0() { // from class: z3z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                i5z i5zVar2 = i5zVar;
                                Function1 function4 = function1;
                                switch (b4) {
                                    case 0:
                                        function4.invoke(i5zVar2.i);
                                        break;
                                    default:
                                        function4.invoke(i5zVar2.i);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO2);
                    }
                    o7l o7lVarC = oy2.C(o7lVarH0, tooltip, (Function0) objO2);
                    Unit unit = Unit.a;
                    Object objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = es6.n;
                        wceVar2.R0(objO3);
                    }
                    o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO3);
                    i1r i1rVar = i5zVar.f;
                    if (i1rVar != null) {
                        i1r.Companion.getClass();
                        m1rVarA = h1r.a(i1rVar);
                    } else {
                        m1rVarA = null;
                    }
                    if (m1rVarA == null) {
                        wceVar2.F0(-934540974);
                        wceVar2.w(false);
                        gh5Var = null;
                    } else {
                        wceVar2.F0(-934540973);
                        gh5 gh5VarK = szr.K(1418683048, wceVar2, new cgj(m1rVarA, (byte) 9));
                        wceVar2.w(false);
                        gh5Var = gh5VarK;
                    }
                    Tooltip tooltip2 = i5zVar.a;
                    int i = i5zVar.b;
                    Tooltip.TooltipSequence tooltipSequence = tooltip2 instanceof Tooltip.TooltipSequence ? (Tooltip.TooltipSequence) tooltip2 : null;
                    if (tooltipSequence != null) {
                        xvqVarA = xvq.a(t3z.a(tooltipSequence.getTooltips().get(i)), null, Integer.valueOf(i == tooltipSequence.getTooltips().size() + (-1) ? R.string.new_user_tooltips_popover_done_button : R.string.new_user_tooltips_popover_next_button), Integer.valueOf(i == tooltipSequence.getTooltips().size() + (-1) ? R.string.accessibility_new_user_tooltips_popover_done_click_label : R.string.accessibility_new_user_tooltips_popover_next_click_label), new xx8(i, tooltipSequence.getTooltips().size()), 63);
                    } else {
                        xvqVarA = t3z.a(tooltip2);
                    }
                    xvq xvqVarA2 = xvqVarA;
                    Integer num = i5zVar.g;
                    if (num != null) {
                        xvqVarA2 = xvq.a(xvqVarA2, Integer.valueOf(num.intValue()), null, null, null, 479);
                    }
                    if (i5zVar.d) {
                        g4z g4zVar = i5zVar.e;
                        g4zVar.getClass();
                        boolean z = g4zVar instanceof d4z;
                        float f3 = this.e;
                        if (z) {
                            d62Var = new x52(f3);
                        } else {
                            if (!(g4zVar instanceof f4z) && !(g4zVar instanceof e4z)) {
                                k530.a();
                                return null;
                            }
                            d62Var = new d62(f3);
                        }
                    } else {
                        d62Var = c62.a;
                    }
                    h62 h62Var = d62Var;
                    boolean zH3 = wceVar2.h(function2) | wceVar2.h(i5zVar);
                    Object objO4 = wceVar2.o0();
                    if (zH3 || objO4 == pk5Var) {
                        objO4 = new Function0() { // from class: z3z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b2;
                                i5z i5zVar2 = i5zVar;
                                Function1 function4 = function2;
                                switch (b4) {
                                    case 0:
                                        function4.invoke(i5zVar2.i);
                                        break;
                                    default:
                                        function4.invoke(i5zVar2.i);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO4);
                    }
                    Function0 function4 = (Function0) objO4;
                    boolean zH4 = wceVar2.h(i5zVar) | wceVar2.h(function0) | wceVar2.h(fk3.a) | wceVar2.h(function3);
                    Object objO5 = wceVar2.o0();
                    if (zH4 || objO5 == pk5Var) {
                        objO5 = new wrr(i5zVar, function0, function3, (byte) 21);
                        wceVar2.R0(objO5);
                    }
                    w2lVar.I0(xvqVarA2, o7lVarA, h62Var, gh5Var, function4, (Function0) objO5, wceVar2, 512);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ bdq(lzq lzqVar, or4 or4Var, float f, float f2, lzq lzqVar2, float f3, ozq ozqVar, hqw hqwVar, uhl uhlVar, uhl uhlVar2) {
        this.f = lzqVar;
        this.h = or4Var;
        this.c = f;
        this.d = f2;
        this.g = lzqVar2;
        this.e = f3;
        this.i = ozqVar;
        this.j = hqwVar;
        this.k = uhlVar;
        this.l = uhlVar2;
    }

    public /* synthetic */ bdq(i5z i5zVar, zis zisVar, float f, float f2, Function1 function1, float f3, Function1 function2, Function0 function0, Function1 function3, uhl uhlVar) {
        this.f = i5zVar;
        this.g = zisVar;
        this.c = f;
        this.d = f2;
        this.h = function1;
        this.e = f3;
        this.i = function2;
        this.j = function0;
        this.k = function3;
        this.l = uhlVar;
    }
}
