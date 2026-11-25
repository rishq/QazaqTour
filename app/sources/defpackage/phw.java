package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class phw {
    public static final eyc a;
    public static final eyc b;
    public static final eyc c;
    public static final ma30 d;
    public static final ma30 e;
    public static final ma30 f;
    public static final ma30 g;
    public static final ma30 h;
    public static final ma30 i;

    static {
        tg9 tg9Var = tg9.Horizontal;
        a = new eyc(tg9Var, 1.0f, "fillMaxWidth");
        tg9 tg9Var2 = tg9.Vertical;
        b = new eyc(tg9Var2, 1.0f, "fillMaxHeight");
        tg9 tg9Var3 = tg9.Both;
        c = new eyc(tg9Var3, 1.0f, "fillMaxSize");
        ia3 ia3Var = jy9.p;
        byte b2 = 7;
        d = new ma30(tg9Var, false, new zi5(ia3Var, b2), ia3Var, "wrapContentWidth");
        ia3 ia3Var2 = jy9.o;
        e = new ma30(tg9Var, false, new zi5(ia3Var2, b2), ia3Var2, "wrapContentWidth");
        ja3 ja3Var = jy9.m;
        byte b3 = 8;
        f = new ma30(tg9Var2, false, new zi5(ja3Var, b3), ja3Var, "wrapContentHeight");
        ja3 ja3Var2 = jy9.l;
        g = new ma30(tg9Var2, false, new zi5(ja3Var2, b3), ja3Var2, "wrapContentHeight");
        ka3 ka3Var = jy9.g;
        byte b4 = 9;
        h = new ma30(tg9Var3, false, new zi5(ka3Var, b4), ka3Var, "wrapContentSize");
        ka3 ka3Var2 = jy9.c;
        i = new ma30(tg9Var3, false, new zi5(ka3Var2, b4), ka3Var2, "wrapContentSize");
    }

    public static final o7l a(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new ld10(f2, f3));
    }

    public static o7l b(o7l o7lVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(o7lVar, f2, f3);
    }

    public static final o7l c(o7l o7lVar, float f2) {
        return o7lVar.d(f2 == 1.0f ? b : new eyc(tg9.Vertical, f2, "fillMaxHeight"));
    }

    public static final o7l d(o7l o7lVar, float f2) {
        return o7lVar.d(f2 == 1.0f ? c : new eyc(tg9.Both, f2, "fillMaxSize"));
    }

    public static final o7l e(o7l o7lVar, float f2) {
        return o7lVar.d(f2 == 1.0f ? a : new eyc(tg9.Horizontal, f2, "fillMaxWidth"));
    }

    public static final o7l g(o7l o7lVar, float f2) {
        return o7lVar.d(new nhw(0.0f, f2, 0.0f, f2, 5, true));
    }

    public static final o7l h(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new nhw(0.0f, f2, 0.0f, f3, 5, true));
    }

    public static o7l i(o7l o7lVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return h(o7lVar, f2, f3);
    }

    public static final o7l j(o7l o7lVar, float f2) {
        return o7lVar.d(new nhw(0.0f, f2, 0.0f, f2, 5, false));
    }

    public static final o7l k(o7l o7lVar, float f2) {
        return o7lVar.d(new nhw(f2, f2, f2, f2, false));
    }

    public static final o7l l(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new nhw(f2, f3, f2, f3, false));
    }

    public static o7l m(o7l o7lVar, float f2, float f3, float f4, float f5, int i2) {
        return o7lVar.d(new nhw(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final o7l n(o7l o7lVar, float f2) {
        return o7lVar.d(new nhw(f2, f2, f2, f2, true));
    }

    public static final o7l o(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new nhw(f2, f3, f2, f3, true));
    }

    public static final o7l p(o7l o7lVar, float f2, float f3, float f4, float f5) {
        return o7lVar.d(new nhw(f2, f3, f4, f5, true));
    }

    public static o7l q(o7l o7lVar, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            f4 = Float.NaN;
        }
        if ((i2 & 8) != 0) {
            f5 = Float.NaN;
        }
        return p(o7lVar, f2, f3, f4, f5);
    }

    public static final o7l r(o7l o7lVar, float f2) {
        return o7lVar.d(new nhw(f2, 0.0f, f2, 0.0f, 10, true));
    }

    public static final o7l s(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new nhw(f2, 0.0f, f3, 0.0f, 10, true));
    }

    public static o7l t(o7l o7lVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return s(o7lVar, f2, f3);
    }

    public static final o7l u(o7l o7lVar, ja3 ja3Var, boolean z) {
        ma30 ma30Var;
        if (!ja3Var.equals(jy9.m) || z) {
            ma30Var = (!ja3Var.equals(jy9.l) || z) ? new ma30(tg9.Vertical, z, new zi5((Object) ja3Var, (byte) 8), ja3Var, "wrapContentHeight") : g;
        } else {
            ma30Var = f;
        }
        return o7lVar.d(ma30Var);
    }

    public static o7l v(o7l o7lVar, int i2) {
        return u(o7lVar, jy9.m, (i2 & 2) == 0);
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
    public static o7l w(o7l o7lVar, int i2) {
        ma30 ma30Var;
        ka3 ka3Var = jy9.g;
        boolean z = (i2 & 2) == 0;
        if (!ka3Var.equals(ka3Var) || z) {
            ma30Var = (!ka3Var.equals(jy9.c) || z) ? new ma30(tg9.Both, z, new zi5((Object) ka3Var, (byte) 9), ka3Var, "wrapContentSize") : i;
        } else {
            ma30Var = h;
        }
        return o7lVar.d(ma30Var);
    }

    public static o7l x(o7l o7lVar, int i2) {
        ma30 ma30Var;
        Object obj = jy9.o;
        ia3 ia3Var = jy9.p;
        ia3 ia3Var2 = (i2 & 1) != 0 ? ia3Var : obj;
        boolean z = (i2 & 2) == 0;
        if (!ia3Var2.equals(ia3Var) || z) {
            ma30Var = (!ia3Var2.equals(obj) || z) ? new ma30(tg9.Horizontal, z, new zi5((Object) ia3Var2, (byte) 7), ia3Var2, "wrapContentWidth") : e;
        } else {
            ma30Var = d;
        }
        return o7lVar.d(ma30Var);
    }
}
