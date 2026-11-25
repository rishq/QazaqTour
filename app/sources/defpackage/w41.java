package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w41 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w41(Object obj, Object obj2, byte b) {
        super(2);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                civ civVar = (civ) obj2;
                x41 x41Var = (x41) obj3;
                if (!((div) obj4).b.c(civVar.f)) {
                    x41Var.m(iIntValue, civVar);
                    x41Var.h.mo44trySendJP2dKIU(Unit.a);
                }
                return Unit.a;
            case 1:
                ((Number) obj2).intValue();
                dl5.k((o7l) obj4, (Function2) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Number) obj2).intValue();
                u84.o(p45.i0(1), (rk5) obj, (o7l) obj4, (List) obj3);
                return Unit.a;
            case 3:
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Boolean bool = (Boolean) ((nqw) ((hvh) obj4).g).getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    Function2 function2 = (Function2) obj3;
                    wceVar.I0(bool);
                    boolean zI = wceVar.i(zBooleanValue);
                    if (zBooleanValue) {
                        function2.invoke(wceVar, 0);
                    } else {
                        if (wceVar.l != 0) {
                            wk5.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!wceVar.S) {
                            if (zI) {
                                zjw zjwVar = wceVar.G;
                                int i = zjwVar.g;
                                int i2 = zjwVar.h;
                                sk5 sk5Var = wceVar.M;
                                sk5Var.getClass();
                                sk5Var.d(false);
                                sk5Var.b.a.w0(j9o.d);
                                c5q.J(i, i2, wceVar.s);
                                wceVar.G.t();
                            } else {
                                wceVar.v0();
                            }
                        }
                    }
                    wceVar.F();
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 4:
                ((Number) obj2).intValue();
                ((i9i) obj4).a((MapboxMap) obj3, (rk5) obj, 9);
                return Unit.a;
            case 5:
                ((Number) obj2).intValue();
                Object[] objArr = (Object[]) obj4;
                f6j.d(Arrays.copyOf(objArr, objArr.length), (y3e) obj3, (rk5) obj, 1);
                return Unit.a;
            case 6:
                CameraOptions cameraOptions = (CameraOptions) obj;
                do20 do20Var = (do20) obj2;
                cameraOptions.getClass();
                do20Var.getClass();
                return ((z04) isg.D((MapView) obj4)).e(cameraOptions, (soj) obj3, new w3o(iz4.j(null, do20Var)));
            case 7:
                ((Number) obj2).intValue();
                ((egc) obj4).h((MapboxMap) obj3, (rk5) obj, 9);
                return Unit.a;
            case 8:
                ((Number) obj2).intValue();
                qri.d((o5o) obj4, (s5o) obj3, (rk5) obj, 73);
                return Unit.a;
            case 9:
                ((Number) obj2).intValue();
                vzd.d((fhl) obj4, (j7i) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Number) obj2).intValue();
                ((rrq) obj4).a((bsq) obj3, (rk5) obj, 9);
                return Unit.a;
            case 11:
                ((Number) obj2).intValue();
                szi.i((ArrayList) obj4, (vrq) obj3, (rk5) obj, 1);
                return Unit.a;
            case 12:
                ((Number) obj2).intValue();
                ((yrq) obj4).a((bsq) obj3, (rk5) obj, 9);
                return Unit.a;
            case 13:
                ((Number) obj2).intValue();
                p2j.o((Point) obj4, (hsq) obj3, (rk5) obj, 9);
                return Unit.a;
            case 14:
                zg6 zg6Var = (zg6) obj;
                pi6 pi6Var = (pi6) obj2;
                zg6Var.getClass();
                pi6Var.getClass();
                return ((z2s) obj4).f(zg6Var, pi6Var, (ske) obj3);
            case 15:
                ((Number) obj2).intValue();
                ((o2x) obj4).f((MapboxMap) obj3, (rk5) obj, 9);
                return Unit.a;
            case 16:
                ((Number) obj2).intValue();
                ((dfx) obj4).f((MapboxMap) obj3, (rk5) obj, 9);
                return Unit.a;
            case 17:
                ((Number) obj2).intValue();
                ghj.y((LayerPosition) obj4, (Function2) obj3, (rk5) obj, 9);
                return Unit.a;
            case 18:
                ((Number) obj2).intValue();
                shj.B((String) obj4, (Function2) obj3, (rk5) obj, 1);
                return Unit.a;
            default:
                ssq ssqVar = (ssq) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                ssqVar.getClass();
                ((wdy) obj4).invoke(new rur(((ssq) obj3).c, ixr.c((fFloatValue * 0.004f) + 1.0f, 0.1f, 2.0f)));
                ssqVar.a();
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w41(Object obj, Object obj2, int i, byte b) {
        super(2);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }
}
