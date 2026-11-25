package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rim implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vim c;

    public /* synthetic */ rim(vim vimVar, byte b) {
        this.b = b;
        this.c = vimVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.b;
        vim vimVar = this.c;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar = vimVar.k;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, wim.a((wim) value, zBooleanValue, false, null, false, false, false, 62)));
                if (zBooleanValue) {
                    vimVar.g.b(new r0o(Boolean.valueOf(!(vimVar.n instanceof skm)), ko0.Navigator));
                }
                break;
            case 1:
                u1o u1oVar = (u1o) obj;
                e6x e6xVar2 = vimVar.k;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, wim.a((wim) value2, false, false, u1oVar, false, false, false, 59)));
                break;
            default:
                lxm lxmVar = (lxm) obj;
                e6x e6xVar3 = vimVar.k;
                do {
                    value3 = e6xVar3.getValue();
                    lxmVar.getClass();
                } while (!e6xVar3.k(value3, wim.a((wim) value3, false, lxmVar.equals(ixm.c), null, false, false, false, 61)));
                break;
        }
        return Unit.a;
    }
}
