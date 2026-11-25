package defpackage;

import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdConfig;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vyg extends bl20 implements hxa {
    public final /* synthetic */ dl20 c = new dl20(null, 3);
    public final InterstitialAdConfig d;
    public final ftg e;

    public vyg(InterstitialAdConfig interstitialAdConfig, ss4 ss4Var, ftg ftgVar) {
        this.d = interstitialAdConfig;
        this.e = ftgVar;
    }

    public static void D6() {
        y.a("InterstitialAdViewModel", "onScreenDismissed()");
    }

    public final gd0 B6() {
        return uyg.a[this.d.b.ordinal()] == 1 ? gd0.TrailDetails : gd0.Unknown;
    }

    public final void C6() {
        y.a("InterstitialAdViewModel", "onInterstitialPageShown()");
        ryg rygVar = new ryg(new oo(new no((byte) 0)));
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(rygVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) rygVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
