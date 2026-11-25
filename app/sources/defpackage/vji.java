package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vji implements sg6 {
    public final ov9 a;
    public final jpi b;
    public final kzi c;
    public hy10 d;

    public vji(qzi qziVar, ov9 ov9Var, jpi jpiVar) {
        jpiVar.getClass();
        this.a = ov9Var;
        this.b = jpiVar;
        this.c = qziVar instanceof kzi ? (kzi) qziVar : null;
    }

    @Override // defpackage.sg6
    public final qgn a() {
        xdd xddVarS;
        kzi kziVar = this.c;
        if (kziVar == null || (kziVar.g == 0 && kziVar.f == 0)) {
            return whn.b;
        }
        hy10 hy10Var = this.d;
        ov9 ov9Var = this.a;
        if (hy10Var == null) {
            y.h("ListLoader", "List cache unavailable at load time - expected only for Navigator");
            xddVarS = ov9Var.s(kziVar).s();
        } else {
            m45 m45VarS = ov9Var.s(kziVar);
            hy10Var.a(m45VarS);
            xddVarS = m45VarS.s();
        }
        return new qin(cn1.j(new dm(xddVarS, (byte) 22), h.b), new p36(new r36(HttpConstants.CR), (byte) 24), (byte) 0);
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        kzi kziVar = this.c;
        if (kziVar != null) {
            long j = kziVar.f;
            boolean z = ji6Var instanceof li6;
            jpi jpiVar = this.b;
            if (z) {
                ksj ksjVar = ((li6) ji6Var).a;
                return jpiVar.k0(j, ksjVar.a.b(), ksjVar.p ? r020.b.Recording : r020.b.Map);
            }
            if (ji6Var instanceof ki6) {
                return jpiVar.k0(j, ((ki6) ji6Var).a.b.a.b(), r020.b.Recording);
            }
            if (ji6Var instanceof mi6) {
                return jpiVar.j0(j, ((mi6) ji6Var).a.b.a);
            }
        }
        return he5.b;
    }

    @Override // defpackage.sg6
    public final ycd c() {
        return w9a.b;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        kzi kziVar = this.c;
        return kziVar != null ? this.b.l0(kziVar.d) : whn.b;
    }
}
