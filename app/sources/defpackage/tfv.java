package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tfv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ufv c;

    public /* synthetic */ tfv(ufv ufvVar, byte b) {
        this.b = b;
        this.c = ufvVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ufv ufvVar = this.c;
        switch (b) {
            case 0:
                return (guh) ufvVar.e.c;
            case 1:
                return (eny) ufvVar.e.d;
            default:
                return (guh) ufvVar.e.c;
        }
    }
}
