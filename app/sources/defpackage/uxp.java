package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uxp implements egh {
    public static final uxp a = new uxp();
    public static final a52 b = cn3.i(yxp.Companion.serializer());
    public static final emv c = k9h.Companion.serializer().getDescriptor();

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object fctVar;
        h9h h9hVar = (h9h) xh8Var;
        Object objH = h9hVar.h();
        String strK = null;
        if (!(objH instanceof w8h)) {
            if (!(objH instanceof bah)) {
                if (Intrinsics.f(objH, y9h.INSTANCE)) {
                    return new rxp(y9a.b);
                }
                if (objH instanceof hah) {
                    return new sxp(null);
                }
                k530.a();
                return null;
            }
            Object obj = ((bah) objH).get("error");
            hah hahVar = obj instanceof hah ? (hah) obj : null;
            if (hahVar != null) {
                cmg cmgVar = l9h.a;
                if (!(hahVar instanceof y9h)) {
                    strK = hahVar.k();
                }
            }
            return new sxp(strK);
        }
        ArrayList<bah> arrayList = new ArrayList();
        for (Object obj2 : (Iterable) objH) {
            if (obj2 instanceof bah) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (bah bahVar : arrayList) {
            try {
                ect ectVar = gct.c;
                fctVar = (yxp) h9hVar.d().a(yxp.Companion.serializer(), bahVar);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            yxp yxpVar = (yxp) fctVar;
            if (yxpVar != null) {
                arrayList2.add(yxpVar);
            }
        }
        return new rxp(arrayList2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return c;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        k9h bahVar;
        txp txpVar = (txp) obj;
        txpVar.getClass();
        q9h q9hVar = (q9h) taaVar;
        if (txpVar instanceof rxp) {
            u8h u8hVarD = q9hVar.d();
            List list = ((rxp) txpVar).a;
            u8hVarD.getClass();
            a52 a52Var = b;
            a52Var.getClass();
            bahVar = e9j.U(u8hVarD, list, a52Var);
        } else {
            if (!(txpVar instanceof sxp)) {
                k530.a();
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            hah hahVarB = l9h.b(((sxp) txpVar).a);
            hahVarB.getClass();
            bahVar = new bah(linkedHashMap);
        }
        q9hVar.F(bahVar);
    }
}
