package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fv00 {
    static {
        isg.G(new uv00(y60.e, "Vernal and Nevada Falls via Mist Trail", "https://www.invalid.local/trail/us/california/vernal-and-nevada-falls-via-mist-trail", "Yosemite National Park, California", 4.8d, sf9.Moderate, "Out & Back", new apy("6.4 mi"), "2,000 ft", new apy("3h 30m"), isg.H("Waterfall", "River"), "https://images.invalid.local/preview.jpg", "An iconic Yosemite hike past two dramatic waterfalls."));
    }

    public static final void a(gv00 gv00Var, o7l o7lVar, Set set, Map map, Set set2, Function1 function1, Function1 function2, Function1 function3, rk5 rk5Var, int i) {
        int i2;
        Set set3 = set;
        vlf vlfVar = vlf.u;
        gv00Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(298530197);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gv00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(set3) : wceVar.j(set3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(map) : wceVar.j(map) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(set2) : wceVar.j(set2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            ri1 ri1Var = ri1.a;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            ri1Var.getClass();
            String strA = ri1.a(context);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            vlfVar.I(cy3.f(wceVar, o7lVarF, ik5.d, R.string.trip_assistant_result_day_label), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            int i3 = gv00Var.a;
            String str = gv00Var.c;
            vlfVar.y(new apy(String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1))), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            zfx.b.getClass();
            float f = y29.D;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlfVar.y(new apy(gv00Var.b), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, f));
            wceVar.F0(1781505154);
            Iterator it = gv00Var.d.b.iterator();
            while (it.hasNext()) {
                uv00 uv00Var = (uv00) it.next();
                y60 y60Var = uv00Var.a;
                boolean zContains = set2.contains(new v30(y60Var.b));
                long j = y60Var.b;
                Iterator it2 = it;
                long j2 = y60Var.b;
                boolean zContains2 = set3.contains(Long.valueOf(j));
                nf5 nf5Var = (nf5) map.get(new v30(j2));
                if (nf5Var == null) {
                    nf5Var = mf5.a;
                }
                nf5 nf5Var2 = nf5Var;
                ydg ydgVar = rdg.a;
                String strC = c0f.C(j2, new ydg(250, 250), strA, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                apy apyVar = new apy(uv00Var.b);
                apy apyVar2 = new apy(uv00Var.d);
                pm9 pm9Var = pm9.c;
                String str2 = strA;
                uiz uizVar = new uiz(uv00Var.e, 0);
                sf9 sf9Var = uv00Var.f;
                siz sizVar = new siz(uv00Var.h);
                cpy cpyVar = uv00Var.j;
                yiz yizVar = new yiz(apyVar, apyVar2, zContains2, nf5Var2, pm9Var, false, strC, uizVar, sf9Var, sizVar, new tiz(cpyVar == null ? new apy("") : cpyVar, null), y60Var.b, null, null, zContains, 0, 1, odg.m580constructorimpl(""), null);
                ev00 ev00Var = new ev00(function1, uv00Var, function3, function2);
                zfx.b.getClass();
                shz.e(yizVar, zContains, ev00Var, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.D, 7), wceVar, 0);
                set3 = set;
                it = it2;
                strA = str2;
            }
            wceVar.w(false);
            if (StringsKt.T(str)) {
                wceVar.F0(-606569021);
                wceVar.w(false);
            } else {
                apy apyVarD = jg3.d(wceVar, -606842255, str);
                tiy tiyVar = tiy.Size100;
                mx8 mx8Var = zfx.a;
                o29 o29Var = o29.d;
                zfx.b.getClass();
                vlfVar.C(apyVarD, tiyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.A, 7), null, null, o29Var, 0, 0, null, wceVar, 48, 0, 984);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(gv00Var, o7lVar, set, map, set2, function1, function2, function3, i);
        }
    }
}
