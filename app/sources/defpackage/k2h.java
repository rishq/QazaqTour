package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k2h implements ej4 {
    public static final k2h b = new k2h(0);
    public static final k2h c = new k2h(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ k2h(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.ej4
    public final /* bridge */ String a(n6h n6hVar) {
        switch (this.a) {
            case 0:
                break;
        }
        return zi3.J(this, n6hVar);
    }

    @Override // defpackage.ej4
    public final boolean b(n6h n6hVar) {
        vcw vcwVarY;
        switch (this.a) {
            case 0:
                lc20 lc20Var = (lc20) n6hVar.x().get(1);
                c66 c66Var = aps.c;
                lc20Var.getClass();
                int i = y69.a;
                z9l z9lVarC = w69.c(lc20Var);
                z9lVarC.getClass();
                c66Var.getClass();
                x9l x9lVarT = vbh.t(z9lVarC, j2x.R);
                if (x9lVarT == null) {
                    vcwVarY = null;
                } else {
                    t210.c.getClass();
                    t210 t210Var = t210.d;
                    List parameters = x9lVarT.f().getParameters();
                    parameters.getClass();
                    Object objX0 = CollectionsKt.x0(parameters);
                    objX0.getClass();
                    vcwVarY = isg.Y(t210Var, x9lVarT, a.c(new r2x((t310) objX0)));
                }
                if (vcwVarY == null) {
                    return false;
                }
                vmh type = lc20Var.getType();
                type.getClass();
                return z7j.O(vcwVarY, t410.h(type, false));
            default:
                List listX = n6hVar.x();
                listX.getClass();
                List<lc20> list = listX;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (lc20 lc20Var2 : list) {
                        lc20Var2.getClass();
                        if (y69.a(lc20Var2) || lc20Var2.l != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // defpackage.ej4
    public final String getDescription() {
        switch (this.a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
