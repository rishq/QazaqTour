package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yv8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a9o c;

    public /* synthetic */ yv8(a9o a9oVar, byte b) {
        this.b = b;
        this.c = a9oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        a9o a9oVar = this.c;
        switch (b) {
            case 0:
                return (String) ((d9o) a9oVar).a().m.getValue();
            default:
                return (vgj) ((d9o) a9oVar).b().c.getValue();
        }
    }
}
