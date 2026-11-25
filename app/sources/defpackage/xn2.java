package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xn2 implements ho8 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xn2(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rt60 rt60Var = (rt60) obj;
                Object obj2 = rt60Var.d;
                if (obj2 != null) {
                    ((Function1) rt60Var.c).invoke(obj2);
                }
                rt60Var.d = null;
                break;
            case 1:
                zn2 zn2Var = (zn2) obj;
                Object obj3 = zn2Var.d;
                if (obj3 != null) {
                    zn2Var.c.invoke(obj3);
                }
                zn2Var.d = null;
                break;
            case 2:
                ((gsk) obj).b.dispose();
                break;
            default:
                ((cj9) obj).dispose();
                break;
        }
    }
}
