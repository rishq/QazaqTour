package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f76 {
    public static final /* synthetic */ dgh[] j;
    public final Object a;
    public final qs3 b;
    public final i550 d;
    public final lng e;
    public final i550 f;
    public final lng g;
    public final g76 c = new g76("parent");
    public final d76 h = new d76(this, new ig9("wrap"));
    public final d76 i = new d76(this, new ig9("wrap"));

    static {
        khl khlVar = new khl(f76.class, "width", "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0);
        uos uosVar = tos.a;
        j = new dgh[]{uosVar.f(khlVar), rr4.c(f76.class, "height", "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0, uosVar), rr4.c(f76.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0, uosVar), rr4.c(f76.class, "scaleX", "getScaleX()F", 0, uosVar), rr4.c(f76.class, "scaleY", "getScaleY()F", 0, uosVar), rr4.c(f76.class, "rotationX", "getRotationX()F", 0, uosVar), rr4.c(f76.class, "rotationY", "getRotationY()F", 0, uosVar), rr4.c(f76.class, "rotationZ", "getRotationZ()F", 0, uosVar), rr4.c(f76.class, "translationX", "getTranslationX-D9Ej5fM()F", 0, uosVar), rr4.c(f76.class, "translationY", "getTranslationY-D9Ej5fM()F", 0, uosVar), rr4.c(f76.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0, uosVar), rr4.c(f76.class, "pivotX", "getPivotX()F", 0, uosVar), rr4.c(f76.class, "pivotY", "getPivotY()F", 0, uosVar), rr4.c(f76.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0, uosVar), rr4.c(f76.class, "verticalChainWeight", "getVerticalChainWeight()F", 0, uosVar)};
    }

    public f76(Object obj, qs3 qs3Var) {
        this.a = obj;
        this.b = qs3Var;
        this.d = new i550(qs3Var, -2);
        this.e = new lng(qs3Var, 0);
        this.f = new i550(qs3Var, -1);
        this.g = new lng(qs3Var, 1);
        new e76(this, 1.0f, null);
        new e76(this, 1.0f, null);
        new e76(this, 0.0f, null);
        new e76(this, 0.0f, null);
        new e76(this, 0.0f, null);
        new d76(this);
        new d76(this);
        new d76(this);
        new e76(this, 0.5f, null);
        new e76(this, 0.5f, null);
        new e76(this, Float.NaN, "hWeight");
        new e76(this, Float.NaN, "vWeight");
    }

    public static void a(f76 f76Var, u76 u76Var, t76 t76Var, u76 u76Var2, t76 t76Var2, float f, int i) {
        if ((i & 16) != 0) {
            f = 0.0f;
        }
        float f2 = (i & 32) != 0 ? 0.0f : 2.0f;
        f76Var.d.q(u76Var, f);
        f76Var.f.q(u76Var2, 0.0f);
        qs3 qs3Var = f76Var.b;
        qs3Var.E("hRtlBias", new os3(0.5f));
        f76Var.e.x(t76Var, f2);
        f76Var.g.x(t76Var2, 0.0f);
        qs3Var.E("vBias", new os3(0.5f));
    }

    public final void b(ig9 ig9Var) {
        this.h.setValue(this, j[0], ig9Var);
    }
}
