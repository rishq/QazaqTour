package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c000 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;

    public /* synthetic */ c000(w5x w5xVar, byte b) {
        this.b = b;
        this.c = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                return (z7g) w5xVar.getValue();
            default:
                return Float.valueOf(((ll7) w5xVar.getValue()).b);
        }
    }
}
