package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsReviewsSearchUpsell$Type;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tzz {
    public static final tzz a = new tzz();
    public static final l6a b = new l6a(new n6a(mnx.INSTANCE), new bpy(R.string.tdp_lite_reviews_search_upsell_title), new bpy(R.string.tdp_lite_reviews_search_upsell_subtitle), new bpy(R.string.tdp_lite_reviews_search_upsell_cta));

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(230178127);
        int i2 = i | 6;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            fhv fhvVarC = c6a.c(tos.a.b(TrailDetailsReviewsSearchUpsell$Type.class), wceVar);
            if (fhvVarC == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new r1x(this, i, (byte) 26);
                    return;
                }
                return;
            }
            rzz rzzVar = (rzz) ((y5a) fhvVarC.b.getValue());
            jhv jhvVar = fhvVarC.a;
            qzz qzzVar = rzzVar instanceof qzz ? (qzz) rzzVar : null;
            if (qzzVar == null) {
                wceVar.F0(-1826008253);
                wceVar.w(false);
            } else {
                wceVar.F0(-1826008252);
                e3o e3oVar = e3o.h;
                l6a l6aVar = qzzVar.a;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new e3z((byte) 20);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zJ = wceVar.j(jhvVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new qmz(jhvVar, b2);
                    wceVar.R0(objO1);
                }
                e3oVar.d(l6aVar, function0, (Function0) objO1, wceVar, 27696);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new kjy(this, o7lVar, i, (byte) 9);
        }
    }
}
