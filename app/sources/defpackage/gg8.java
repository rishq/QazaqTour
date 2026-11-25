package defpackage;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gg8 {
    public static final f19 a;

    static {
        mx8 mx8Var = zfx.a;
        a = f19.d;
    }

    public static final void a(final rie rieVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1004882351);
        int i2 = (wceVar.j(rieVar) ? 4 : 2) | i;
        final byte b = 1;
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (rieVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(rieVar, i, b2) { // from class: fg8
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ rie c;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    gg8.a(this.c, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    gg8.a(this.c, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                vie vieVar = rieVar.c;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                String str = (String) objO0;
                boolean zH = wceVar.h(null);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new xje(str);
                    Unit unit = Unit.a;
                    wceVar.R0(objO1);
                }
                xje xjeVar = (xje) objO1;
                Point pointR = tsi.R(vieVar);
                vie vieVar2 = rieVar.a;
                LineString lineStringFromLngLats = LineString.fromLngLats((List<Point>) iz4.j(pointR, tsi.R(vieVar2)));
                Point pointR2 = tsi.R(vieVar2);
                vie vieVar3 = rieVar.b;
                LineString lineStringFromLngLats2 = LineString.fromLngLats((List<Point>) iz4.j(pointR2, tsi.R(vieVar3)));
                Point pointR3 = tsi.R(vieVar3);
                vie vieVar4 = rieVar.d;
                List listJ = iz4.j(lineStringFromLngLats, lineStringFromLngLats2, LineString.fromLngLats((List<Point>) iz4.j(pointR3, tsi.R(vieVar4))), LineString.fromLngLats((List<Point>) iz4.j(tsi.R(vieVar4), tsi.R(vieVar))));
                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(s7j.P((LineString) it.next()));
                }
                xjeVar.j(new lje(new hfj(arrayList)));
                long jD = a.d(wceVar);
                wceVar.G0(986585308);
                wceVar.G0(-492369756);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = jg3.f(d6e.t("COMPOSE_LAYER_ID_line", '_'), wceVar);
                }
                wceVar.w(false);
                String str2 = (String) objO2;
                wceVar.G0(-492369756);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new ybi();
                    wceVar.R0(objO3);
                }
                wceVar.w(false);
                ybi ybiVar = (ybi) objO3;
                ybiVar.b(t9i.d);
                ybiVar.c(wbi.d);
                ((nqw) ybiVar.L).setValue(new rl9(1.0d));
                ((nqw) ybiVar.X).setValue(new rl9(4.0d));
                ((nqw) ybiVar.r).setValue(new s05(jD));
                Unit unit2 = Unit.a;
                yqk.l(xjeVar, str2, ybiVar, wceVar, 8);
                wceVar.w(false);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(rieVar, i, b) { // from class: fg8
                public final /* synthetic */ byte b;
                public final /* synthetic */ rie c;

                {
                    this.b = b;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            gg8.a(this.c, rk5Var2, p45.i0(1));
                            break;
                        default:
                            gg8.a(this.c, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }
}
