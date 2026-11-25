package defpackage;

import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h2j extends d2j {
    public final l8i a;
    public final g2j b;

    public h2j(l8i l8iVar, ll20 ll20Var) {
        this.a = l8iVar;
        ll20Var.getClass();
        fw6 fw6Var = fw6.b;
        fw6Var.getClass();
        this.b = (g2j) euw.m(new euw(ll20Var, g2j.e, fw6Var), tos.a.b(g2j.class));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.d2j
    public final b2j b(int i, c2j c2jVar) {
        g2j g2jVar = this.b;
        boolean z = g2jVar.d;
        yvw yvwVar = g2jVar.c;
        if (z) {
            k530.f("Called while creating a loader");
            return null;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            k530.f("initLoader must be called on the main thread");
            return null;
        }
        yvwVar.getClass();
        e2j e2jVar = (e2j) ut3.h0(yvwVar, i);
        l8i l8iVar = this.a;
        if (e2jVar != null) {
            return e2jVar.o(l8iVar, c2jVar);
        }
        try {
            g2jVar.d = true;
            b2j b2jVarOnCreateLoader = c2jVar.onCreateLoader(i, null);
            if (b2jVarOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (b2jVarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(b2jVarOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + b2jVarOnCreateLoader);
            }
            e2j e2jVar2 = new e2j(i, b2jVarOnCreateLoader);
            yvwVar.c(i, e2jVar2);
            g2jVar.d = false;
            return e2jVar2.o(l8iVar, c2jVar);
        } catch (Throwable th) {
            g2jVar.d = false;
            throw th;
        }
    }

    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        yvw yvwVar = this.b.c;
        if (yvwVar.d() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < yvwVar.d(); i++) {
                e2j e2jVar = (e2j) yvwVar.e(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(yvwVar.b(i));
                printWriter.print(": ");
                printWriter.println(e2jVar.toString());
                e2jVar.m(str2, fileDescriptor, printWriter, strArr);
            }
        }
    }

    public final String toString() {
        StringBuilder sbR = u.r(128, "LoaderManager{");
        sbR.append(Integer.toHexString(System.identityHashCode(this)));
        sbR.append(" in ");
        Class<?> cls = this.a.getClass();
        sbR.append(cls.getSimpleName());
        sbR.append("{");
        sbR.append(Integer.toHexString(System.identityHashCode(cls)));
        sbR.append("}}");
        return sbR.toString();
    }
}
