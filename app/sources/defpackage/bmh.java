package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bmh extends slh {
    public final ikh k;
    public final xvh l;
    public final xvh m;
    public final xvh n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmh(cfh cfhVar, String str, Object obj, ikh ikhVar, beh behVar) {
        super(cfhVar, str, obj, behVar);
        cfhVar.getClass();
        str.getClass();
        ikhVar.getClass();
        behVar.getClass();
        this.k = ikhVar;
        f2i f2iVar = f2i.PUBLICATION;
        this.l = myh.a(f2iVar, new zlh(this, (byte) 0));
        this.m = myh.a(f2iVar, new amh(cfhVar, this));
        this.n = myh.a(f2iVar, new amh(this, cfhVar));
    }

    @Override // defpackage.slh
    public final List I() {
        return this.k.g;
    }

    @Override // defpackage.slh
    public final nkh J() {
        return (nkh) this.l.getValue();
    }

    @Override // defpackage.slh
    public final och K() {
        och ochVarG = iym.G(this.k);
        if (ochVarG != null) {
            return ochVarG;
        }
        ktg.o(this, "No signature for function: ");
        return null;
    }

    @Override // defpackage.slh
    public final a410 L() {
        return (a410) this.m.getValue();
    }

    @Override // defpackage.slh
    public final List M() {
        return this.k.f;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return this.k.b;
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.n.getValue();
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return wv7.S((ep20) nb2.h.q(ikhVar, nb2.a[22]));
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return nb2.m.p(ikhVar, nb2.a[28]);
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return nb2.k.p(ikhVar, nb2.a[25]);
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return nb2.l.p(ikhVar, nb2.a[26]);
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return nb2.j.p(ikhVar, nb2.a[24]);
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return nb2.n.p(ikhVar, nb2.a[29]);
    }

    @Override // defpackage.dos
    public final h6l k() {
        dgh[] dghVarArr = nb2.a;
        ikh ikhVar = this.k;
        ikhVar.getClass();
        return (h6l) nb2.i.q(ikhVar, nb2.a[23]);
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new bmh(cfhVar, this.e, hw3.NO_RECEIVER, this.k, behVar);
    }
}
