package defpackage;

import com.alltrails.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class of9 extends vzc {
    public final String c;
    public final int d;

    public of9(String str, int i) {
        super(str, i);
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.vzc
    public final int a() {
        return this.d;
    }

    @Override // defpackage.vzc
    public final String b() {
        return this.c;
    }

    @Override // defpackage.vzc
    public final boolean c(Filter filter) {
        List<Filter.Difficulty> difficulties;
        if (filter == null || (difficulties = filter.getDifficulties()) == null) {
            return false;
        }
        List<Filter.Difficulty> list = difficulties;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Filter.Difficulty) it.next()) == Filter.Difficulty.valueOf(this.c)) {
                return true;
            }
        }
        return false;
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
        if (!(obj instanceof of9)) {
            return false;
        }
        of9 of9Var = (of9) obj;
        if (!this.c.equals(of9Var.c) || this.d != of9Var.d) {
            return false;
        }
        xzc xzcVar = xzc.a;
        return xzcVar.equals(xzcVar);
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.d) + (this.c.hashCode() * 31)) * 31) - 1286849091;
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.d, "DifficultyFilterField(uid=", this.c, ", stringResId=", ", infoScreenContentType=");
        sbS.append(xzc.a);
        sbS.append(")");
        return sbS.toString();
    }
}
