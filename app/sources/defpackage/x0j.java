package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x0j {
    public final rvq a;
    public final List b;
    public final String c;

    public x0j(Class cls, Class cls2, Class cls3, List list, rvq rvqVar) {
        this.a = rvqVar;
        if (list.isEmpty()) {
            k530.l("Must not be empty.");
            throw null;
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final iat a(int i, int i2, x88 x88Var, bbo bboVar, i550 i550Var) {
        rvq rvqVar = this.a;
        Object objAcquire = rvqVar.acquire();
        mcj.I(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            List list2 = this.b;
            int size = list2.size();
            iat iatVarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    iatVarA = ((sh8) list2.get(i3)).a(i, i2, x88Var, bboVar, i550Var);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (iatVarA != null) {
                    break;
                }
            }
            if (iatVarA == null) {
                throw new GlideException(this.c, new ArrayList(list));
            }
            rvqVar.a(list);
            return iatVarA;
        } catch (Throwable th) {
            rvqVar.a(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + CoreConstants.CURLY_RIGHT;
    }
}
