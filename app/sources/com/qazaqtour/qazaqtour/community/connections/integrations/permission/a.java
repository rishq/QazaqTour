package com.qazaqtour.invalid.localmunity.connections.integrations.permission;

import defpackage.a6x;
import defpackage.a930;
import defpackage.al5;
import defpackage.b6x;
import defpackage.bl20;
import defpackage.ced;
import defpackage.cn1;
import defpackage.d0e;
import defpackage.e6x;
import defpackage.fl;
import defpackage.k530;
import defpackage.kw5;
import defpackage.oo3;
import defpackage.ow5;
import defpackage.p73;
import defpackage.pw5;
import defpackage.s0o;
import defpackage.spu;
import defpackage.t4x;
import defpackage.uq50;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends bl20 implements a6x {
    public final /* synthetic */ d0e c;
    public final /* synthetic */ b6x d;
    public final kw5 e;
    public final pw5 f;
    public final al5 g;

    public a(kw5 kw5Var, pw5 pw5Var, s0o s0oVar, spu spuVar) {
        e6x e6xVar;
        Object value;
        ow5 ow5Var;
        s0oVar.getClass();
        this.c = new d0e(kw5Var);
        b6x b6xVar = new b6x(ow5.d);
        this.d = b6xVar;
        this.e = kw5Var;
        this.f = pw5Var;
        this.g = new al5();
        uq50.O(new ced(oo3.U(cn1.i(s0oVar.d()), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.TRUE), new fl((Object) this, (Continuation) null, (byte) 29), (byte) 2), a930.G(this));
        Object objH = spuVar.b.h("permission_config_key");
        if (objH == null) {
            k530.l("permission_config_key must not be null!");
            throw null;
        }
        ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig = (ConnectionIntegrationsFragmentConfig) objH;
        do {
            e6xVar = b6xVar.c;
            value = e6xVar.getValue();
            ((ow5) b6xVar.U4()).getClass();
            pw5 pw5Var2 = this.f;
            ow5Var = (ow5) this.d.d.b.getValue();
            pw5Var2.getClass();
            ow5Var.getClass();
        } while (!e6xVar.k(value, ow5.c(ow5Var, null, connectionIntegrationsFragmentConfig, 1)));
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.g.d();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (ow5) this.d.U4();
    }
}
