package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r8m extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ NavigatorComposeFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r8m(NavigatorComposeFragment navigatorComposeFragment, NavigatorComposeFragment navigatorComposeFragment2, byte b) {
        super(navigatorComposeFragment, null);
        this.d = b;
        this.e = navigatorComposeFragment2;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        NavigatorComposeFragment navigatorComposeFragment = this.e;
        switch (b) {
            case 0:
                c18 c18Var = navigatorComposeFragment.T;
                if (c18Var == null) {
                    Intrinsics.l("overlayViewModelFactory");
                    throw null;
                }
                MapPageContext mapPageContext = navigatorComposeFragment.a2;
                kx7 kx7Var = c18Var.a;
                p28 p28Var = kx7Var.b;
                y08 y08Var = (y08) kx7Var.d;
                d18 d18Var = (d18) kx7Var.e;
                dgn dgnVarC1 = p28Var.C1();
                sx5 sx5Var = p28Var.e0;
                vpv vpvVar = (vpv) p28Var.Eb.get();
                yza yzaVar = (yza) p28Var.y4.get();
                n030 n030VarL = p28Var.L();
                ofy ofyVar = (ofy) p28Var.c3.get();
                vpvVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                cc00 cc00Var = new cc00(vpvVar, yzaVar, n030VarL, ofyVar);
                n030 n030VarL2 = p28Var.L();
                Resources resources = (Resources) p28Var.J2.get();
                d18Var.getClass();
                p28 p28Var2 = d18Var.d;
                ugo ugoVar = new ugo(new t7k((g4y) p28Var2.I3.get()), (wy20) d18Var.t.get(), (nlo) d18Var.u.get());
                cko ckoVar = (cko) p28Var.Rb.get();
                t7k t7kVar = new t7k((g4y) p28Var2.I3.get());
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                iz20 iz20Var = (iz20) d18Var.H.get();
                v2a v2aVar = (v2a) d18Var.I.get();
                eio eioVar = (eio) y08Var.T2.get();
                x7s x7sVar = (x7s) p28Var.hc.get();
                wr10 wr10Var = (wr10) p28Var.tc.get();
                unm unmVar = new unm((tgt) p28Var2.rb.get(), (wr10) p28Var2.tc.get());
                m930 m930VarN = p28Var.n();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                vi viVar = new vi(hz0Var, (byte) 3);
                g4y g4yVar = (g4y) p28Var.I3.get();
                rom romVar = (rom) y08Var.c3.get();
                mxt mxtVarM2 = p28Var.m2();
                phm phmVar = new phm(p28Var2.L(), new fn3(p28Var2.c.b), (byte) 27);
                vpv vpvVar2 = (vpv) p28Var.Eb.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                n030 n030VarL3 = p28Var.L();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                vpvVar2.getClass();
                yzaVar2.getClass();
                ofyVar3.getClass();
                return new ipo(dgnVarC1, cc00Var, n030VarL2, resources, ugoVar, ckoVar, t7kVar, ofyVar2, iz20Var, v2aVar, eioVar, x7sVar, wr10Var, unmVar, m930VarN, viVar, g4yVar, romVar, mapPageContext, mxtVarM2, phmVar, new euw(vpvVar2, yzaVar2, n030VarL3, ofyVar3, HttpConstants.CR), new usu((byte) 4), (itj) y08Var.d2.get(), (q6f) d18Var.J.get(), (z48) d18Var.z.get(), (wws) d18Var.C.get(), y08Var.f(), (io6) p28Var.M2.get());
            default:
                fx7 fx7Var = navigatorComposeFragment.B1;
                if (fx7Var == null) {
                    Intrinsics.l("tooltipViewModelFactory");
                    throw null;
                }
                y4z y4zVar = y4z.Navigator;
                Bundle arguments = navigatorComposeFragment.getArguments();
                return fx7Var.a(y4zVar, arguments != null ? arguments.getString("TOOLTIP_ID") : null);
        }
    }
}
