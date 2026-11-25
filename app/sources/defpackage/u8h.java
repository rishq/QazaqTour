package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u8h {
    public static final t8h d = new t8h(new b9h(false, false, false, false, true, "    ", false, false, LinkHeader.Parameters.Type, false, true, in4.POLYMORPHIC, true, 400), env.a);
    public final b9h a;
    public final xzo b;
    public final v69 c = new v69((byte) 0);

    public u8h(b9h b9hVar, xzo xzoVar) {
        this.a = b9hVar;
        this.b = xzoVar;
    }

    public final Object a(egh eghVar, k9h k9hVar) {
        eghVar.getClass();
        k9hVar.getClass();
        return ga20.j(this, k9hVar, eghVar, null);
    }

    public final Object b(egh eghVar, String str) {
        eghVar.getClass();
        str.getClass();
        bdx bdxVarW = waj.w(this, str);
        Object objF = new ocx(this, e7i.OBJ, bdxVarW, eghVar.getDescriptor(), null).f(eghVar);
        bdxVarW.o();
        return objF;
    }

    public final String c(egh eghVar, Object obj) {
        eghVar.getClass();
        kz2 kz2Var = new kz2((byte) 10);
        try {
            jq6.y(this, kz2Var, eghVar, obj);
            return kz2Var.toString();
        } finally {
            kz2Var.k();
        }
    }
}
