package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n1k implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n1k(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                v1k v1kVar = (v1k) obj3;
                olw olwVar = (olw) obj2;
                s0k s0kVar = (s0k) obj;
                ((hvp) obj4).b("");
                v1kVar.A.a(jqh.Map);
                if (olwVar == null) {
                    v1kVar.Y(new d1k(s0kVar.b, s0kVar.a));
                }
                break;
            default:
                ogk ogkVar = (ogk) obj3;
                Float f = (Float) obj2;
                Throwable th = (Throwable) obj;
                co9 co9Var = (co9) ((z930) obj4).d;
                long j = ogkVar.b;
                Integer numValueOf = f != null ? Integer.valueOf((int) (f.floatValue() * 100.0f)) : null;
                boolean z = ogkVar.d == njk.DETAIL;
                bo9 bo9Var = (bo9) co9Var.b.get(Long.valueOf(j));
                if (bo9Var == null) {
                    bo9Var = co9Var.a;
                }
                bo9Var.a(j, numValueOf, z, th);
                break;
        }
    }
}
