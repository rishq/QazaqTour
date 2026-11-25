package com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import defpackage.a930;
import defpackage.bl20;
import defpackage.dl20;
import defpackage.hv8;
import defpackage.hxa;
import defpackage.ln1;
import defpackage.p8b;
import defpackage.qs00;
import defpackage.qxa;
import defpackage.sb60;
import defpackage.tuc;
import defpackage.x5k;
import defpackage.ykg;
import defpackage.zt9;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends bl20 implements hxa {
    public final /* synthetic */ dl20 c = new dl20(null, 3);
    public final tuc d;
    public final hv8 e;
    public final ykg f;
    public final zt9 g;
    public final sb60 h;

    public j(tuc tucVar, hv8 hv8Var, ykg ykgVar, zt9 zt9Var, sb60 sb60Var) {
        this.d = tucVar;
        this.e = hv8Var;
        this.f = ykgVar;
        this.g = zt9Var;
        this.h = sb60Var;
    }

    public final void B6() {
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        x5k x5kVar = x5k.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(x5kVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) x5kVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
