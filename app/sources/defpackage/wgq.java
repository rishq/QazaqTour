package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wgq implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hjz c;

    public /* synthetic */ wgq(hjz hjzVar, byte b) {
        this.b = b;
        this.c = hjzVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        hjz hjzVar = this.c;
        switch (b) {
            case 0:
                hjzVar.c.setImageResource(((Number) obj).intValue());
                break;
            default:
                hjzVar.c.setContentDescription((String) obj);
                break;
        }
        return Unit.a;
    }
}
