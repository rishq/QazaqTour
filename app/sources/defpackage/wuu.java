package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wuu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ l4n c;

    public /* synthetic */ wuu(l4n l4nVar, byte b) {
        this.b = b;
        this.c = l4nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                ((gj9) obj).getClass();
                return new vuu(this.c, (byte) 0);
            default:
                ((gj9) obj).getClass();
                return new vuu(this.c, (byte) 1);
        }
    }
}
