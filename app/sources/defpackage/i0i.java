package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i0i implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j0i c;

    public /* synthetic */ i0i(j0i j0iVar, byte b) {
        this.b = b;
        this.c = j0iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        j0i j0iVar = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(j0iVar.q.e());
            case 1:
                return Float.valueOf(j0iVar.q.b());
            default:
                return Float.valueOf(j0iVar.q.d() - j0iVar.q.a());
        }
    }
}
