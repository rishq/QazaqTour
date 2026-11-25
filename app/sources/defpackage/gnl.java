package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gnl implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bnl c;

    public /* synthetic */ gnl(bnl bnlVar, byte b) {
        this.b = b;
        this.c = bnlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        byte b = this.b;
        bnl bnlVar = this.c;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                zContains = bnlVar.c().contains(str);
                break;
            default:
                str.getClass();
                zContains = bnlVar.c().contains(str);
                break;
        }
        return Boolean.valueOf(!zContains);
    }
}
