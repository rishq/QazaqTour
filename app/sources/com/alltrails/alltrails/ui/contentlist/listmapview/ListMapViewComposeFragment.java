package com.alltrails.alltrails.ui.contentlist.listmapview;

import android.os.Bundle;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.c8d;
import defpackage.chg;
import defpackage.dfh;
import defpackage.eki;
import defpackage.f6s;
import defpackage.g7;
import defpackage.i60;
import defpackage.kl0;
import defpackage.m4k;
import defpackage.p45;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sog;
import defpackage.tos;
import defpackage.uad;
import defpackage.wce;
import defpackage.wvh;
import defpackage.xef;
import defpackage.z7k;
import defpackage.zvz;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/listmapview/ListMapViewComposeFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "Lm4k;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ListMapViewComposeFragment extends ComposeFragment implements m4k {
    public i60 b;
    public wvh c;
    public final g7 d = p45.z(this, tos.a.b(uad.class), new eki(this, 0), new eki(this, 1));

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1472274778);
        int i2 = (wceVar2.j(this) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            chg chgVar = chg.m;
            Bundle arguments = getArguments();
            i60 i60VarT = T();
            uad uadVar = (uad) this.d.getValue();
            boolean zJ = wceVar2.j(this);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                sog sogVar = new sog(0, this, ListMapViewComposeFragment.class, "onCloseClick", "onCloseClick()V", 0, (byte) 22);
                wceVar2.R0(sogVar);
                objO0 = sogVar;
            }
            dfh dfhVar = (dfh) objO0;
            boolean zJ2 = wceVar2.j(this);
            Object objO1 = wceVar2.o0();
            if (zJ2 || objO1 == pk5Var) {
                xef xefVar = new xef(1, this, ListMapViewComposeFragment.class, "showMapOptionsFragment", "showMapOptionsFragment(Lcom/alltrails/flexmap/ui/FlexmapContract$EventEmitter$FlexMapEvent$OnShowMapOptionsEvent;)V", 0, (byte) 23);
                wceVar2.R0(xefVar);
                objO1 = xefVar;
            }
            int i3 = uad.t;
            wceVar = wceVar2;
            chgVar.i(arguments, i60VarT, (Function1) ((dfh) objO1), (Function0) dfhVar, null, null, uadVar, null, wceVar, 102760512, SyslogConstants.LOG_LOCAL6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 15);
        }
    }

    public final i60 T() {
        i60 i60Var = this.b;
        if (i60Var != null) {
            return i60Var;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        ((uad) this.d.getValue()).J4(new c8d(str, kl0.UserLists));
    }

    @Override // defpackage.m4k
    public final z7k x() {
        return zvz.H((uad) this.d.getValue());
    }
}
