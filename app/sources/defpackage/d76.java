package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d76 extends vin {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ f76 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(f76 f76Var) {
        super(new fp9(0.0f));
        this.c = f76Var;
    }

    @Override // defpackage.vin
    public final void afterChange(dgh dghVar, Object obj, Object obj2) {
        ms3 ms3VarB;
        byte b = this.b;
        f76 f76Var = this.c;
        switch (b) {
            case 0:
                ig9 ig9Var = (ig9) obj2;
                qs3 qs3Var = f76Var.b;
                String name = dghVar.getName();
                ig9Var.getClass();
                jg9 jg9Var = ig9Var.a;
                jg9 jg9Var2 = ig9Var.c;
                String str = jg9Var2.b;
                jg9 jg9Var3 = ig9Var.b;
                String str2 = jg9Var3.b;
                if (str2 == null && str == null) {
                    ms3VarB = jg9Var.b();
                } else {
                    qs3 qs3Var2 = new qs3(new char[0]);
                    if (str2 != null) {
                        qs3Var2.E("min", jg9Var3.b());
                    }
                    if (str != null) {
                        qs3Var2.E("max", jg9Var2.b());
                    }
                    qs3Var2.E("value", jg9Var.b());
                    ms3VarB = qs3Var2;
                }
                qs3Var.E(name, ms3VarB);
                break;
            default:
                float f = ((fp9) obj).b;
                float f2 = ((fp9) obj2).b;
                if (!Float.isNaN(f2)) {
                    f76Var.b.E(dghVar.getName(), new os3(f2));
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(f76 f76Var, ig9 ig9Var) {
        super(ig9Var);
        this.c = f76Var;
    }
}
