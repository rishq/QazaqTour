package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i35 implements qcg {
    public final String b;
    public final Function1 c;

    public i35(byte b, String str, Function1 function1) {
        switch (b) {
            case 1:
                this.b = str;
                this.c = function1;
                break;
            default:
                str.getClass();
                this.b = str;
                this.c = function1;
                break;
        }
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        String str = this.b;
        if (str != null) {
            this.c.invoke(str);
        }
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
    }
}
