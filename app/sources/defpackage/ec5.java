package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ec5 {
    public static final /* synthetic */ int a = 0;

    static {
        isg.I(g50.OVERNIGHT_SPOT, g50.WATER, g50.LANDMARK);
    }

    public static final void a(String str, boolean z, bgg bggVar, bgg bggVar2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        dv20 dv20Var;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1168530975);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(bggVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(bggVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            String strD0 = uq50.d0(wceVar, R.string.localization_key_5char);
            boolean z2 = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = "https://" + str + "/wmts/overlay/communityWaypoints/{z}/{x}/{y}";
                wceVar.R0(objO0);
            }
            uk ukVar = new uk((String) objO0, (byte) 11);
            wceVar.G0(-1894474827);
            int i3 = i2;
            ud20 ud20Var = (ud20) al6.K0(new Object[0], ud20.B, null, new hw(ukVar, (byte) 14), wceVar, 72, 0);
            wceVar.w(false);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new xb5();
                wceVar.R0(objO1);
            }
            xb5 xb5Var = (xb5) objO1;
            b5c b5cVar = vb5.a;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            float f = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
            boolean zH = wceVar.h(context);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new ContextThemeWrapper(context, R.style.CommunityWaypointPinTheme);
                wceVar.R0(objO2);
            }
            ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) objO2;
            wceVar.F0(1187587825);
            wra entries = uu20.getEntries();
            ArrayList arrayList = new ArrayList(jz4.q(10, entries));
            Iterator it = entries.iterator();
            while (it.hasNext()) {
                uu20 uu20Var = (uu20) it.next();
                String strA = vb5.a(uu20Var);
                switch (vu20.a[uu20Var.ordinal()]) {
                    case 1:
                        dv20Var = wu20.a;
                        break;
                    case 2:
                        dv20Var = av20.a;
                        break;
                    case 3:
                        dv20Var = bv20.a;
                        break;
                    case 4:
                        dv20Var = cv20.a;
                        break;
                    case 5:
                        dv20Var = zu20.a;
                        break;
                    case 6:
                        dv20Var = yu20.a;
                        break;
                    case 7:
                        dv20Var = xu20.a;
                        break;
                    default:
                        k530.a();
                        return;
                }
                int iA = dv20Var.a();
                boolean zH2 = wceVar.h(contextThemeWrapper) | wceVar.f(iA);
                Iterator it2 = it;
                Object objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    l61 l61Var = new l61(lwi.W(contextThemeWrapper, iA));
                    wceVar.R0(l61Var);
                    objO3 = l61Var;
                }
                arrayList.add(wgj.S(strA, (l61) objO3, Float.valueOf(f), wceVar, SyslogConstants.LOG_CLOCK));
                it = it2;
            }
            wceVar.w(false);
            tfg tfgVarC0 = isg.c0(arrayList);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zJ = wceVar.j(xb5Var);
            Object objO4 = wceVar.o0();
            Continuation continuation = null;
            if (zJ || objO4 == pk5Var) {
                objO4 = new or(xb5Var, continuation, (byte) 16);
                wceVar.R0(objO4);
            }
            int i4 = (i3 >> 3) & 14;
            isg.k(wceVar, boolValueOf, (Function2) objO4);
            boolean zH3 = wceVar.h(tfgVarC0);
            Object objO5 = wceVar.o0();
            if (zH3 || objO5 == pk5Var) {
                objO5 = new dc5(tfgVarC0, null);
                wceVar.R0(objO5);
            }
            f6j.b(tfgVarC0, (y3e) objO5, wceVar, 0);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zJ2 = wceVar.j(xb5Var);
            Object objO6 = wceVar.o0();
            if (zJ2 || objO6 == pk5Var) {
                objO6 = new r0(xb5Var, (byte) 22);
                wceVar.R0(objO6);
            }
            wv7.h(boolValueOf2, (Function2) objO6, wceVar, i4);
            Object objD = d6e.d(830656548, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new cyx();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objD;
            ((nqw) cyxVar.T0).setValue(new jdx("communityWaypoints"));
            b5c b5cVar2 = vb5.a;
            b5cVar2.getClass();
            ((nqw) cyxVar.e).setValue(new peg(b5cVar2, null));
            cyxVar.b(t7g.h);
            ((nqw) cyxVar.m).setValue(new rl9(vb5.b));
            ((nqw) cyxVar.b).setValue(new lg3(true));
            ((nqw) cyxVar.d).setValue(new lg3(true));
            ((nqw) cyxVar.z).setValue(new sud(vb5.c));
            cyxVar.c(yhy.g);
            ((nqw) cyxVar.x0).setValue(new s05(ov20.c));
            ((nqw) cyxVar.E0).setValue(new s05(ov20.d));
            ((nqw) cyxVar.H0).setValue(new rl9(2.4d));
            ((nqw) cyxVar.P).setValue(new rl9(13.0d));
            ((nqw) cyxVar.x).setValue(new lg3(true));
            ((nqw) cyxVar.B).setValue(new lg3(true));
            bggVar.getClass();
            bggVar2.getClass();
            y4c y4cVar = new y4c("in");
            y4c y4cVar2 = new y4c("get");
            y4cVar2.h("category_uid");
            Unit unit = Unit.a;
            y4cVar.b.add(y4cVar2.c());
            ArrayList arrayList2 = new ArrayList(jz4.q(10, bggVar2));
            Iterator<E> it3 = bggVar2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((g50) it3.next()).getUid());
            }
            y4cVar.i(arrayList2);
            Unit unit2 = Unit.a;
            b5c b5cVarC = y4cVar.c();
            if (!bggVar.b.isEmpty()) {
                y4c y4cVar3 = new y4c("in");
                y4c y4cVar4 = new y4c("get");
                y4cVar4.h("waypoint_id");
                Unit unit3 = Unit.a;
                y4cVar3.b.add(y4cVar4.c());
                y4cVar3.i(CollectionsKt.M0(bggVar));
                b5c[] b5cVarArr = {y4cVar3.c()};
                y4c y4cVar5 = new y4c("!");
                y4cVar5.a(b5cVarArr[0]);
                b5cVarC = e78.g(b5cVarC, y4cVar5.c());
            }
            ((nqw) cyxVar.U0).setValue(new lyc((Value) b5cVarC));
            Unit unit4 = Unit.a;
            e9j.z(ud20Var, "community-waypoints-icon", cyxVar, wceVar, 56);
            wceVar.w(false);
            boolean zJ3 = wceVar.j(xb5Var) | ((i3 & 57344) == 16384) | wceVar.h(strD0);
            Object objO7 = wceVar.o0();
            if (zJ3 || objO7 == pk5Var) {
                objO7 = new zb5(xb5Var, function1, strD0);
                wceVar.R0(objO7);
            }
            wv7.g(function1, strD0, (Function2) objO7, wceVar, (i3 >> 12) & 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) str, z, (Object) bggVar, (Object) bggVar2, (Object) function1, i, (byte) 0);
        }
    }

    public static final String b(FeaturesetFeature featuresetFeature) {
        String featureId;
        FeaturesetFeatureId id = featuresetFeature.getId();
        if (id != null && (featureId = id.getFeatureId()) != null) {
            return featureId;
        }
        String strOptString = featuresetFeature.getProperties().optString("waypoint_id");
        strOptString.getClass();
        if (StringsKt.T(strOptString) || strOptString.equals("null")) {
            return null;
        }
        return strOptString;
    }

    public static final bgg c(Collection collection) {
        collection.getClass();
        ptv ptvVar = new ptv();
        if (collection.contains(qlo.CommunityWaypointsOvernightSpotsOverlay)) {
            ptvVar.add(g50.OVERNIGHT_SPOT);
        }
        if (collection.contains(qlo.CommunityWaypointsWaterSourcesOverlay)) {
            ptvVar.add(g50.WATER);
        }
        if (collection.contains(qlo.CommunityWaypointsLandmarksOverlay)) {
            ptvVar.add(g50.LANDMARK);
        }
        return isg.d0(luv.a(ptvVar));
    }
}
