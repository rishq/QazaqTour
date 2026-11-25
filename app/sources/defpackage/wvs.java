package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wvs implements gws {
    public final vfx a;
    public final i1r b;
    public final xfx c;
    public final voy d;
    public final yvs e;

    public wvs(i1r i1rVar, xfx xfxVar, voy voyVar, yvs yvsVar) {
        mx8 mx8Var = zfx.a;
        ay8 ay8Var = ay8.d;
        i1rVar.getClass();
        voyVar.getClass();
        this.a = ay8Var;
        this.b = i1rVar;
        this.c = xfxVar;
        this.d = voyVar;
        this.e = yvsVar;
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
        if (!(obj instanceof wvs)) {
            return false;
        }
        wvs wvsVar = (wvs) obj;
        if (!this.a.equals(wvsVar.a) || this.b != wvsVar.b) {
            return false;
        }
        bpy bpyVar = chg.t;
        if (!bpyVar.equals(bpyVar) || !this.c.equals(wvsVar.c)) {
            return false;
        }
        bpy bpyVar2 = chg.r;
        return bpyVar2.equals(bpyVar2) && Intrinsics.f(this.d, wvsVar.d) && Intrinsics.f(this.e, wvsVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + d6e.a(R.string.rei_status_active_badge, (this.c.hashCode() + d6e.a(R.string.rei_status_flair_text, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31, 31)) * 31;
        yvs yvsVar = this.e;
        return iHashCode + (yvsVar == null ? 0 : yvsVar.hashCode());
    }

    public final String toString() {
        return "ActivatedDiscountCard(backgroundColor=" + this.a + ", badge=" + this.b + ", flairText=" + chg.t + ", flairTextColor=" + this.c + ", statusText=" + chg.r + ", pricingText=" + this.d + ", cta=" + this.e + ")";
    }
}
