package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class eym implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hym c;
    public final /* synthetic */ String d;

    public /* synthetic */ eym(hym hymVar, String str, byte b) {
        this.b = b;
        this.c = hymVar;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zB;
        byte b = this.b;
        String str = this.d;
        hym hymVar = this.c;
        switch (b) {
            case 0:
                zB = hymVar.j.b(str);
                break;
            default:
                zB = hymVar.j.b(str);
                break;
        }
        return Boolean.valueOf(zB);
    }
}
