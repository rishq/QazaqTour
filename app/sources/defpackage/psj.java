package defpackage;

import androidx.compose.runtime.b;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class psj {
    public final MapView a;

    public psj(MapView mapView) {
        this.a = mapView;
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.coroutines.Continuation, ux9] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void a(o7l o7lVar, aso asoVar, zy zyVar, boolean z, boolean z2, Function2 function2, rk5 rk5Var, int i) {
        psj psjVar;
        ?? r1;
        o7l o7lVar2;
        aso asoVar2;
        zy zyVar2;
        Function2 function3;
        boolean z3;
        boolean z4;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1104667576);
        int i2 = i | 224694;
        if ((i & 3670016) == 0) {
            i2 |= wceVar.h(this) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((2995931 & i2) == 599186 && wceVar.W()) {
            wceVar.w0();
            o7lVar2 = o7lVar;
            asoVar2 = asoVar;
            zyVar2 = zyVar;
            z3 = z;
            z4 = z2;
            psjVar = this;
            function3 = function2;
        } else {
            cso csoVar = new cso(4.0f, 4.0f, 4.0f, 4.0f);
            ka3 ka3Var = jy9.e;
            gh5 gh5Var = di5.a;
            wceVar.G0(-492369756);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Float.valueOf(0.0f), vlfVar);
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            uhl uhlVar = (uhl) objO0;
            wceVar.G0(-492369756);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO1);
            }
            wceVar.w(false);
            uhl uhlVar2 = (uhl) objO1;
            Unit unit = Unit.a;
            Object[] objArr = {uhlVar, this, uhlVar2, true};
            wceVar.G0(-568225417);
            boolean zH = false;
            for (int i3 = 0; i3 < 4; i3++) {
                zH |= wceVar.h(objArr[i3]);
            }
            Object objO2 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO2 == pk5Var) {
                objO2 = new n0j(this, uhlVar, uhlVar2, continuation, (byte) 5);
                psjVar = this;
                r1 = 0;
                wceVar.R0(objO2);
            } else {
                psjVar = this;
                r1 = 0;
            }
            wceVar.w(false);
            isg.k(wceVar, unit, (Function2) objO2);
            boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
            ipa ipaVarF = bpa.f(uq50.o0(500, 0, r1, 6), 2);
            w1b w1bVarG = bpa.g(uq50.o0(500, 500, r1, 4), 2);
            wceVar.G0(1868333135);
            l7l l7lVar = l7l.b;
            o7l o7lVarP = a930.P(fk3.a.a(ut3.E0(l7lVar, csoVar).d(l7lVar), ka3Var), ((Number) uhlVar.getValue()).floatValue());
            Unit unit2 = Unit.a;
            wceVar.G0(511388516);
            boolean zH2 = wceVar.h(true) | wceVar.h(psjVar);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new lki(psjVar, r1, (byte) 19);
                wceVar.R0(objO3);
            }
            wceVar.w(false);
            msq msqVar = owx.a;
            o7l o7lVarD = o7lVarP.d(new mwx(unit2, null, null, new nwx((Function2) objO3), 6));
            wceVar.w(false);
            j740.g(zBooleanValue, o7lVarD, ipaVarF, w1bVarG, null, szr.p(-1301860064, wceVar, new ai5(i2)), wceVar, 200064, 16);
            o7lVar2 = l7lVar;
            asoVar2 = csoVar;
            zyVar2 = ka3Var;
            function3 = gh5Var;
            z3 = true;
            z4 = true;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new osj(psjVar, o7lVar2, asoVar2, zyVar2, z3, z4, function3, i);
    }
}
