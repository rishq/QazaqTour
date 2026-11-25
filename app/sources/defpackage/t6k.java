package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t6k implements ho8 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ t6k(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        Object value;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                f7k f7kVar = (f7k) obj;
                if (((Boolean) f7kVar.k.b.getValue()).booleanValue()) {
                    e6x e6xVar = f7kVar.l;
                    do {
                        value = e6xVar.getValue();
                        ((Boolean) value).getClass();
                    } while (!e6xVar.k(value, Boolean.TRUE));
                    ((vge) this.d).c = u6k.EndPreviewClearOverlay;
                }
                break;
            default:
                ((lg30) obj).invoke();
                break;
        }
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        Object value;
        byte b = this.b;
        Object obj = this.d;
        l8iVar.getClass();
        switch (b) {
            case 0:
                f7k f7kVar = (f7k) this.c;
                e6x e6xVar = f7kVar.l;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.FALSE));
                vge vgeVar = (vge) obj;
                u6k u6kVar = (u6k) vgeVar.c;
                if (u6kVar != null) {
                    ln1.f0(a930.G(f7kVar), null, null, new v3k((Object) this, (Object) u6kVar, (Continuation) null, (byte) 14), 3);
                    vgeVar.c = null;
                }
                break;
            default:
                ((lg30) obj).invoke();
                break;
        }
    }
}
