package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class gr00 {
    public static final fr00 a(du8 du8Var, Object obj) {
        xs2 xs2Var;
        if (!du8Var.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = du8Var.b.f;
        bvh bvhVarY0 = ln1.y0(du8Var);
        while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 262144) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 262144) != 0) {
                        n7l n7lVarT0 = n7lVar;
                        cil cilVar = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof fr00) {
                                fr00 fr00Var = (fr00) n7lVarT0;
                                if (obj.equals(fr00Var.i())) {
                                    return fr00Var;
                                }
                            }
                            if ((n7lVarT0.d & 262144) != 0 && (n7lVarT0 instanceof du8)) {
                                int i = 0;
                                for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                    if ((n7lVar2.d & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            n7lVarT0 = n7lVar2;
                                        } else {
                                            if (cilVar == null) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar.c(n7lVar2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        return null;
    }

    public static final ol20 b(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            ol20 ol20Var = tag instanceof ol20 ? (ol20) tag : null;
            if (ol20Var != null) {
                return ol20Var;
            }
            Object objC0 = gfj.c0(view);
            view = objC0 instanceof View ? (View) objC0 : null;
        }
        return null;
    }

    public static boolean c(byte b) {
        return b > -65;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void d(wt8 wt8Var, Object obj, Function1 function1) {
        xs2 xs2Var;
        if (!((n7l) wt8Var).b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = ((n7l) wt8Var).b.f;
        bvh bvhVarY0 = ln1.y0(wt8Var);
        while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 262144) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 262144) != 0) {
                        ?? T0 = n7lVar;
                        ?? cilVar = 0;
                        while (T0 != 0) {
                            if (T0 instanceof fr00) {
                                fr00 fr00Var = (fr00) T0;
                                if (!(obj.equals(fr00Var.i()) ? ((Boolean) function1.invoke(fr00Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((T0.d & 262144) != 0 && (T0 instanceof du8)) {
                                n7l n7lVar2 = ((du8) T0).q;
                                int i = 0;
                                T0 = T0;
                                cilVar = cilVar;
                                while (n7lVar2 != null) {
                                    if ((n7lVar2.d & 262144) != 0) {
                                        i++;
                                        cilVar = cilVar;
                                        if (i == 1) {
                                            T0 = n7lVar2;
                                        } else {
                                            if (cilVar == 0) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (T0 != 0) {
                                                cilVar.c(T0);
                                                T0 = 0;
                                            }
                                            cilVar.c(n7lVar2);
                                        }
                                    }
                                    n7lVar2 = n7lVar2.g;
                                    T0 = T0;
                                    cilVar = cilVar;
                                }
                                if (i == 1) {
                                }
                            }
                            T0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [fr00, java.lang.Object, wt8] */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void e(fr00 fr00Var, Function1 function1) {
        xs2 xs2Var;
        n7l n7lVar = (n7l) fr00Var;
        if (!n7lVar.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar2 = n7lVar.b.f;
        bvh bvhVarY0 = ln1.y0(fr00Var);
        while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 262144) != 0) {
                while (n7lVar2 != null) {
                    if ((n7lVar2.d & 262144) != 0) {
                        ?? T0 = n7lVar2;
                        ?? cilVar = 0;
                        while (T0 != 0) {
                            boolean zBooleanValue = true;
                            if (T0 instanceof fr00) {
                                fr00 fr00Var2 = (fr00) T0;
                                if (Intrinsics.f(fr00Var.i(), fr00Var2.i()) && nie.p(fr00Var, fr00Var2)) {
                                    zBooleanValue = ((Boolean) function1.invoke(fr00Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((T0.d & 262144) != 0 && (T0 instanceof du8)) {
                                n7l n7lVar3 = ((du8) T0).q;
                                int i = 0;
                                T0 = T0;
                                cilVar = cilVar;
                                while (n7lVar3 != null) {
                                    if ((n7lVar3.d & 262144) != 0) {
                                        i++;
                                        cilVar = cilVar;
                                        if (i == 1) {
                                            T0 = n7lVar3;
                                        } else {
                                            if (cilVar == 0) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (T0 != 0) {
                                                cilVar.c(T0);
                                                T0 = 0;
                                            }
                                            cilVar.c(n7lVar3);
                                        }
                                    }
                                    n7lVar3 = n7lVar3.g;
                                    T0 = T0;
                                    cilVar = cilVar;
                                }
                                if (i == 1) {
                                }
                            }
                            T0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar2 = n7lVar2.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar2 = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static final void f(n7l n7lVar, String str, Function1 function1) {
        if (!n7lVar.b.o) {
            gmg.b("visitSubtreeIf called on an unattached node");
        }
        cil cilVar = new cil(new n7l[16]);
        n7l n7lVar2 = n7lVar.b;
        n7l n7lVar3 = n7lVar2.g;
        if (n7lVar3 == null) {
            ln1.g(cilVar, n7lVar2);
        } else {
            cilVar.c(n7lVar3);
        }
        while (true) {
            int i = cilVar.d;
            if (i == 0) {
                return;
            }
            n7l n7lVar4 = (n7l) cilVar.n(i - 1);
            if ((n7lVar4.e & 262144) != 0) {
                n7l n7lVar5 = n7lVar4;
                while (true) {
                    if (n7lVar5 != null && n7lVar5.o) {
                        if ((n7lVar5.d & 262144) != 0) {
                            ?? T0 = n7lVar5;
                            ?? cilVar2 = 0;
                            while (T0 != 0) {
                                if (T0 instanceof fr00) {
                                    fr00 fr00Var = (fr00) T0;
                                    er00 er00Var = str.equals(fr00Var.i()) ? (er00) function1.invoke(fr00Var) : er00.ContinueTraversal;
                                    if (er00Var != er00.CancelTraversal) {
                                        if (er00Var == er00.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((T0.d & 262144) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar6 = ((du8) T0).q;
                                    int i2 = 0;
                                    T0 = T0;
                                    cilVar2 = cilVar2;
                                    while (n7lVar6 != null) {
                                        if ((n7lVar6.d & 262144) != 0) {
                                            i2++;
                                            cilVar2 = cilVar2;
                                            if (i2 == 1) {
                                                T0 = n7lVar6;
                                            } else {
                                                if (cilVar2 == 0) {
                                                    cilVar2 = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar2.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar2.c(n7lVar6);
                                            }
                                        }
                                        n7lVar6 = n7lVar6.g;
                                        T0 = T0;
                                        cilVar2 = cilVar2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar2);
                            }
                        }
                        n7lVar5 = n7lVar5.g;
                    }
                }
            }
            ln1.g(cilVar, n7lVar4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [fr00, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void g(fr00 fr00Var, Function1 function1) {
        n7l n7lVar = (n7l) fr00Var;
        if (!n7lVar.b.o) {
            gmg.b("visitSubtreeIf called on an unattached node");
        }
        cil cilVar = new cil(new n7l[16]);
        n7l n7lVar2 = n7lVar.b;
        n7l n7lVar3 = n7lVar2.g;
        if (n7lVar3 == null) {
            ln1.g(cilVar, n7lVar2);
        } else {
            cilVar.c(n7lVar3);
        }
        while (true) {
            int i = cilVar.d;
            if (i == 0) {
                return;
            }
            n7l n7lVar4 = (n7l) cilVar.n(i - 1);
            if ((n7lVar4.e & 262144) != 0) {
                n7l n7lVar5 = n7lVar4;
                while (true) {
                    if (n7lVar5 != null && n7lVar5.o) {
                        if ((n7lVar5.d & 262144) != 0) {
                            ?? T0 = n7lVar5;
                            ?? cilVar2 = 0;
                            while (T0 != 0) {
                                if (T0 instanceof fr00) {
                                    fr00 fr00Var2 = (fr00) T0;
                                    er00 er00Var = (Intrinsics.f(fr00Var.i(), fr00Var2.i()) && nie.p(fr00Var, fr00Var2)) ? (er00) function1.invoke(fr00Var2) : er00.ContinueTraversal;
                                    if (er00Var != er00.CancelTraversal) {
                                        if (er00Var == er00.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((T0.d & 262144) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar6 = ((du8) T0).q;
                                    int i2 = 0;
                                    T0 = T0;
                                    cilVar2 = cilVar2;
                                    while (n7lVar6 != null) {
                                        if ((n7lVar6.d & 262144) != 0) {
                                            i2++;
                                            cilVar2 = cilVar2;
                                            if (i2 == 1) {
                                                T0 = n7lVar6;
                                            } else {
                                                if (cilVar2 == 0) {
                                                    cilVar2 = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar2.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar2.c(n7lVar6);
                                            }
                                        }
                                        n7lVar6 = n7lVar6.g;
                                        T0 = T0;
                                        cilVar2 = cilVar2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar2);
                            }
                        }
                        n7lVar5 = n7lVar5.g;
                    }
                }
            }
            ln1.g(cilVar, n7lVar4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0093 A[RETURN] */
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
    public static final Object h(Continuation continuation) throws DispatchException {
        Object obj;
        Object obj2;
        Object obj3;
        CoroutineContext context = continuation.getContext();
        cn3.K(context);
        Continuation continuationB = ozg.b(continuation);
        ji9 ji9Var = continuationB instanceof ji9 ? (ji9) continuationB : null;
        if (ji9Var != null) {
            io6 io6Var = ji9Var.e;
            if (!al6.Q0(io6Var, context)) {
                ne30 ne30Var = new ne30(ne30.c);
                CoroutineContext coroutineContextPlus = context.plus(ne30Var);
                obj = Unit.a;
                ji9Var.g = obj;
                ji9Var.d = 1;
                io6Var.dispatchYield(coroutineContextPlus, ji9Var);
                if (ne30Var.b) {
                    sxa sxaVarA = mry.a();
                    x42 x42Var = sxaVarA.d;
                    if (!(x42Var != null ? x42Var.isEmpty() : true)) {
                        if (sxaVarA.b >= 4294967296L) {
                            ji9Var.g = obj;
                            ji9Var.d = 1;
                            sxaVarA.B(ji9Var);
                            obj3 = vo6.COROUTINE_SUSPENDED;
                        } else {
                            sxaVarA.E(true);
                            try {
                                ji9Var.run();
                                do {
                                } while (sxaVarA.H());
                            } catch (Throwable th) {
                                try {
                                    ji9Var.f(th);
                                } catch (Throwable th2) {
                                    sxaVarA.r(true);
                                    throw th2;
                                }
                            }
                            sxaVarA.r(true);
                        }
                    }
                    obj3 = Unit.a;
                } else {
                    obj2 = obj;
                }
                if (obj3 == vo6.COROUTINE_SUSPENDED) {
                    return obj3;
                }
                return obj;
            }
            Unit unit = Unit.a;
            ji9Var.g = unit;
            ji9Var.d = 1;
            io6Var.dispatchYield(context, ji9Var);
            obj2 = unit;
            obj = obj2;
            obj3 = vo6.COROUTINE_SUSPENDED;
            if (obj3 == vo6.COROUTINE_SUSPENDED) {
                return obj3;
            }
            return obj;
        }
        obj3 = Unit.a;
        obj = obj3;
        if (obj3 == vo6.COROUTINE_SUSPENDED) {
            return obj3;
        }
        return obj;
    }
}
