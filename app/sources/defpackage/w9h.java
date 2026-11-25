package defpackage;

import kotlin.text.StringsKt;
import kotlin.text.b;
import kotlin.text.h;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w9h implements egh {
    public static final w9h a = new w9h();
    public static final i5r b = ut3.P("kotlinx.serialization.json.JsonLiteral", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        h9h h9hVarP = oo3.p(xh8Var);
        k9h k9hVarH = h9hVarP.h();
        if (k9hVarH instanceof v9h) {
            return (v9h) k9hVarH;
        }
        String strG = fbu.g(tos.a, k9hVarH.getClass(), new StringBuilder("Unexpected JSON element, expected JsonLiteral, had "));
        throw new JsonDecodingException(ut3.p0(-1, strG, null, null, h9hVarP.d().a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), strG);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        v9h v9hVar = (v9h) obj;
        v9hVar.getClass();
        oo3.q(taaVar);
        boolean z = v9hVar.b;
        String str = v9hVar.d;
        if (z) {
            taaVar.G(str);
            return;
        }
        emv emvVar = v9hVar.c;
        if (emvVar != null) {
            taaVar.i(emvVar).G(str);
            return;
        }
        Long lQ0 = StringsKt.q0(str);
        if (lQ0 != null) {
            taaVar.r(lQ0.longValue());
            return;
        }
        l610 l610VarG = h.g(str);
        if (l610VarG != null) {
            long j = l610VarG.b;
            l610.c.getClass();
            taaVar.i(p610.b).r(j);
            return;
        }
        Double dF = b.f(str);
        if (dF != null) {
            taaVar.f(dF.doubleValue());
            return;
        }
        Boolean boolO0 = StringsKt.o0(str);
        if (boolO0 != null) {
            taaVar.x(boolO0.booleanValue());
        } else {
            taaVar.G(str);
        }
    }
}
