package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zif implements yif {
    public final v9 a;
    public final pgc b;

    public zif(v9 v9Var, pgc pgcVar) {
        pgcVar.getClass();
        this.a = v9Var;
        this.b = pgcVar;
    }

    public final oh4 a(bge bgeVar) {
        bgeVar.getClass();
        return ued.a(this.a.a(), new c2f((Object) this, (Object) bgeVar, (Continuation) null, (byte) 9));
    }

    public final Object b(bge bgeVar, Continuation continuation) {
        pgc pgcVar = this.b;
        pgcVar.getClass();
        if (Intrinsics.f(bgeVar, lee.b) || Intrinsics.f(bgeVar, zee.b) || Intrinsics.f(bgeVar, afe.b) || Intrinsics.f(bgeVar, hfe.b) || Intrinsics.f(bgeVar, jfe.b) || Intrinsics.f(bgeVar, ufe.b) || Intrinsics.f(bgeVar, wfe.b) || Intrinsics.f(bgeVar, age.b) || Intrinsics.f(bgeVar, ife.b) || Intrinsics.f(bgeVar, ffe.b) || Intrinsics.f(bgeVar, nee.b) || Intrinsics.f(bgeVar, nfe.b) || Intrinsics.f(bgeVar, ofe.b) || Intrinsics.f(bgeVar, mee.b) || Intrinsics.f(bgeVar, tee.b) || Intrinsics.f(bgeVar, ree.b) || Intrinsics.f(bgeVar, xee.b) || Intrinsics.f(bgeVar, lfe.b) || Intrinsics.f(bgeVar, bfe.b) || Intrinsics.f(bgeVar, rfe.b) || Intrinsics.f(bgeVar, xfe.b) || Intrinsics.f(bgeVar, oee.b) || Intrinsics.f(bgeVar, tfe.b) || Intrinsics.f(bgeVar, qee.b) || Intrinsics.f(bgeVar, vee.b) || Intrinsics.f(bgeVar, mfe.b) || Intrinsics.f(bgeVar, uee.b) || Intrinsics.f(bgeVar, dfe.b) || Intrinsics.f(bgeVar, yfe.b) || Intrinsics.f(bgeVar, pfe.b) || Intrinsics.f(bgeVar, gfe.b) || Intrinsics.f(bgeVar, cfe.b) || Intrinsics.f(bgeVar, wee.b)) {
            return pgcVar.a.t(bgeVar, continuation);
        }
        if (!Intrinsics.f(bgeVar, yee.b) && !Intrinsics.f(bgeVar, efe.b) && !Intrinsics.f(bgeVar, kfe.b) && !Intrinsics.f(bgeVar, qfe.b) && !Intrinsics.f(bgeVar, zfe.b)) {
            k530.a();
            return null;
        }
        xif xifVar = pgcVar.b;
        xifVar.getClass();
        bgeVar.getClass();
        ofy ofyVar = xifVar.a;
        tfj tfjVarA = ofyVar.a();
        bge.Companion.getClass();
        tfj.i(tfjVarA, "HasAccessToAdvancedMapLayers", d6e.B("Checking entitlements for ", bgeVar.getSerializedName(), " via legacy AdvancedMapLayers"), null, 12);
        s9 s9Var = xifVar.b;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        boolean z = true;
        if (!ws10Var.c().contains("advanced_map_layers")) {
            tfj.i(ofyVar.a(), "HasAccessToAdvancedMapLayers", "Checking fallback for AdvancedMapLayers", null, 12);
            ws10Var.getClass();
            if (ws10Var.i().a.Z(lnx.INSTANCE) < 0) {
                z = false;
            }
        }
        tfj.i(ofyVar.a(), "HasAccessToAdvancedMapLayers", "Is entitled to " + bgeVar.getSerializedName() + ": " + z, null, 12);
        return Boolean.valueOf(z);
    }
}
