package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class roi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvp c;
    public final /* synthetic */ jpi d;

    public /* synthetic */ roi(hvp hvpVar, jpi jpiVar, byte b) {
        this.b = b;
        this.c = hvpVar;
        this.d = jpiVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        jpi jpiVar = this.d;
        hvp hvpVar = this.c;
        fy10 fy10Var = (fy10) obj;
        switch (b) {
            case 0:
                fy10Var.getClass();
                hvpVar.e("flatMap");
                jpiVar.getClass();
                break;
            default:
                fy10Var.getClass();
                hvpVar.e("flatMap");
                break;
        }
        return new vf3(new ooi(fy10Var, jpiVar, (byte) 0), (byte) 2);
    }
}
