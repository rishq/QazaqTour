package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mez implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sez c;

    public /* synthetic */ mez(sez sezVar, byte b) {
        this.b = b;
        this.c = sezVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        sez sezVar = this.c;
        switch (b) {
            case 0:
                sezVar.d().B6(new wxl((i9d) obj));
                break;
            case 1:
                sezVar.d().B6(new vxl((vie) obj));
                break;
            default:
                sezVar.d().B6(new xzl((ggz) obj));
                break;
        }
        return Unit.a;
    }
}
