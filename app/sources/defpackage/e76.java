package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e76 extends vin {
    public final String b;
    public final /* synthetic */ f76 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e76(f76 f76Var, float f, String str) {
        super(Float.valueOf(f));
        this.c = f76Var;
        this.b = str;
    }

    @Override // defpackage.vin
    public final void afterChange(dgh dghVar, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (Float.isNaN(fFloatValue)) {
            return;
        }
        qs3 qs3Var = this.c.b;
        String name = this.b;
        if (name == null) {
            name = dghVar.getName();
        }
        qs3Var.E(name, new os3(fFloatValue));
    }
}
