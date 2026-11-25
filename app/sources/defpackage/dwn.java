package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dwn implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ emn c;

    public /* synthetic */ dwn(emn emnVar, byte b) {
        this.b = b;
        this.c = emnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        gj9 gj9Var = (gj9) obj;
        switch (this.b) {
            case 0:
                gj9Var.getClass();
                return new jwn(this.c, (byte) 0);
            default:
                gj9Var.getClass();
                return new jwn(this.c, (byte) 1);
        }
    }
}
