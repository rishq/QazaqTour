package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qlh extends slh {
    public final bkh k;
    public final xvh l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qlh(cfh cfhVar, String str, Object obj, bkh bkhVar) {
        super(cfhVar, str, obj, beh.k);
        cfhVar.getClass();
        str.getClass();
        bkhVar.getClass();
        this.k = bkhVar;
        this.l = myh.a(f2i.PUBLICATION, new w5h(cfhVar, (byte) 2));
    }

    @Override // defpackage.slh
    public final och K() {
        och ochVarF = iym.F(this.k);
        if (ochVarF != null) {
            return ochVarF;
        }
        ktg.o(this, "No signature for constructor: ");
        return null;
    }

    @Override // defpackage.slh
    public final List M() {
        return this.k.b;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<init>";
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.l.getValue();
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        dgh[] dghVarArr = nb2.a;
        bkh bkhVar = this.k;
        bkhVar.getClass();
        return wv7.S((ep20) nb2.g.q(bkhVar, nb2.a[17]));
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public final h6l k() {
        return h6l.FINAL;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        if (!Intrinsics.f(behVar, beh.k)) {
            bwm.s(this, "Constructors cannot have fake overrides: ");
            return null;
        }
        return new qlh(cfhVar, this.e, hw3.NO_RECEIVER, this.k);
    }
}
