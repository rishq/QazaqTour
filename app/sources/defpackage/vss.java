package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vss implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ vss(uhl uhlVar, uhl uhlVar2, uhl uhlVar3, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = uhlVar2;
        this.e = uhlVar3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.e;
        uhl uhlVar2 = this.d;
        uhl uhlVar3 = this.c;
        switch (b) {
            case 0:
                String str = (String) uhlVar3.getValue();
                rkx rkxVar = (rkx) uhlVar2.getValue();
                wrs wrsVarN0 = iaj.n0(((rkx) uhlVar2.getValue()).h, (nnx) uhlVar.getValue());
                wrs wrsVarN1 = iaj.n0(((rkx) uhlVar2.getValue()).h, lnx.INSTANCE);
                inx inxVar = onx.Companion;
                nnx nnxVar = ((rkx) uhlVar2.getValue()).b;
                inxVar.getClass();
                return new aus(str, rkxVar, wrsVarN0, inx.d(nnxVar) ? wrsVarN1 : null);
            case 1:
                String str2 = (String) uhlVar3.getValue();
                rkx rkxVar2 = (rkx) uhlVar2.getValue();
                wrs wrsVarN2 = iaj.n0(((rkx) uhlVar2.getValue()).h, (nnx) uhlVar.getValue());
                wrs wrsVarN3 = iaj.n0(((rkx) uhlVar2.getValue()).h, lnx.INSTANCE);
                inx inxVar2 = onx.Companion;
                nnx nnxVar2 = ((rkx) uhlVar2.getValue()).b;
                inxVar2.getClass();
                return new mts(str2, rkxVar2, wrsVarN2, inx.d(nnxVar2) ? wrsVarN3 : null);
            default:
                return Boolean.valueOf(((Boolean) uhlVar3.getValue()).booleanValue() && ((Boolean) uhlVar2.getValue()).booleanValue() && ((Boolean) uhlVar.getValue()).booleanValue());
        }
    }
}
