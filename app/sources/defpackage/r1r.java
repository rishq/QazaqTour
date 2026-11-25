package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r1r {
    public final UpsellTrigger a;
    public final UpsellTrigger b;

    public r1r(UpsellTrigger.Feature.Paywall paywall, UpsellTrigger.Feature.Paywall paywall2) {
        efe efeVar = efe.b;
        paywall.getClass();
        paywall2.getClass();
        this.a = paywall;
        this.b = paywall2;
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1r)) {
            return false;
        }
        r1r r1rVar = (r1r) obj;
        efe efeVar = efe.b;
        return efeVar.equals(efeVar) && Intrinsics.f(this.a, r1rVar.a) && Intrinsics.f(this.b, r1rVar.b);
    }

    public final int hashCode() {
        efe efeVar = efe.b;
        return this.b.hashCode() + ((this.a.hashCode() + 70489465) * 31);
    }

    public final String toString() {
        return "PremiumBaseMapGating(feature=" + efe.b + ", selectionUpsell=" + this.a + ", downloadUpsell=" + this.b + ")";
    }
}
