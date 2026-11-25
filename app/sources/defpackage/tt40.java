package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tt40 implements Runnable {
    public final /* synthetic */ ut40 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ tt40(ut40 ut40Var, int i, int i2, boolean z, boolean z2) {
        this.b = ut40Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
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
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ?? r9;
        ?? r2;
        kg50 kg50Var;
        kg50 kg50Var2;
        kg50 kg50Var3;
        ut40 ut40Var = this.b;
        int i2 = this.c;
        int i3 = this.d;
        boolean z = this.e;
        boolean z2 = this.f;
        synchronized (ut40Var.c) {
            try {
                boolean z3 = ut40Var.h;
                if (z3 || i3 != 1) {
                    i = i3;
                    r9 = false;
                } else {
                    i3 = 1;
                    i = 1;
                    r9 = true;
                }
                ?? r1 = i2 != i3;
                if (r1 == true && i == 1) {
                    r2 = true;
                    i = 1;
                } else {
                    r2 = false;
                }
                ?? r11 = r1 == true && i == 2;
                ?? r3 = r1 == true && i == 3;
                ut40Var.h = z3 || r9 == true;
                if (r9 != false) {
                    try {
                        kg50 kg50Var4 = ut40Var.g;
                        if (kg50Var4 != null) {
                            kg50Var4.e();
                        }
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                }
                if (r2 != false && (kg50Var3 = ut40Var.g) != null) {
                    kg50Var3.E1(2, kg50Var3.l0());
                }
                if (r11 != false && (kg50Var2 = ut40Var.g) != null) {
                    kg50Var2.f();
                }
                if (r3 != false) {
                    kg50 kg50Var5 = ut40Var.g;
                    if (kg50Var5 != null) {
                        kg50Var5.c();
                    }
                    ut40Var.b.D();
                }
                if (z != z2 && (kg50Var = ut40Var.g) != null) {
                    Parcel parcelL0 = kg50Var.l0();
                    ClassLoader classLoader = m540.a;
                    parcelL0.writeInt(z2 ? 1 : 0);
                    kg50Var.E1(5, parcelL0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
