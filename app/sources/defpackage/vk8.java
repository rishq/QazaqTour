package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vk8 implements vpi, q96 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vk8(int i, fz0 fz0Var, yhq yhqVar, yhq yhqVar2) {
        this.c = fz0Var;
        this.b = i;
        this.d = yhqVar;
        this.e = yhqVar2;
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        kt9 kt9Var = (kt9) this.c;
        ((erk) obj).e(kt9Var.a, kt9Var.b, (yzi) this.d, (jqk) this.e, this.b);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        fz0 fz0Var = (fz0) this.c;
        yhq yhqVar = (yhq) this.d;
        yhq yhqVar2 = (yhq) this.e;
        gz0 gz0Var = (gz0) obj;
        gz0Var.getClass();
        gz0Var.r(this.b, fz0Var, yhqVar, yhqVar2);
    }

    public /* synthetic */ vk8(kt9 kt9Var, yzi yziVar, jqk jqkVar, int i) {
        this.c = kt9Var;
        this.d = yziVar;
        this.e = jqkVar;
        this.b = i;
    }
}
