package defpackage;

import androidx.health.platform.client.proto.UninitializedMessageException;
import androidx.health.platform.client.proto.l;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class khe implements Cloneable {
    public final l b;
    public l c;

    public khe(l lVar) {
        this.b = lVar;
        if (lVar.h()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = lVar.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Iterable iterable, zvg zvgVar) {
        Charset charset = cwg.a;
        iterable.getClass();
        if (iterable instanceof a2i) {
            List listE = ((a2i) iterable).e();
            a2i a2iVar = (a2i) zvgVar;
            int size = zvgVar.size();
            for (Object obj : listE) {
                if (obj == null) {
                    String str = "Element at index " + (a2iVar.size() - size) + " is null.";
                    for (int size2 = a2iVar.size() - 1; size2 >= size; size2--) {
                        a2iVar.remove(size2);
                    }
                    k530.j(str);
                    return;
                }
                if (obj instanceof wr3) {
                    a2iVar.q0((wr3) obj);
                } else {
                    a2iVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof f5r) {
            zvgVar.addAll((Collection) iterable);
            return;
        }
        if ((zvgVar instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) zvgVar).ensureCapacity(((Collection) iterable).size() + zvgVar.size());
        }
        int size3 = zvgVar.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (zvgVar.size() - size3) + " is null.";
                for (int size4 = zvgVar.size() - 1; size4 >= size3; size4--) {
                    zvgVar.remove(size4);
                }
                k530.j(str2);
                return;
            }
            zvgVar.add(obj2);
        }
    }

    public final l b() {
        boolean zH = this.c.h();
        l lVar = this.c;
        if (zH) {
            lVar.i();
            lVar = this.c;
        }
        lVar.getClass();
        if (l.g(lVar, true)) {
            return lVar;
        }
        throw new UninitializedMessageException();
    }

    public final void c() {
        if (this.c.h()) {
            return;
        }
        l lVarL = this.b.l();
        l lVar = this.c;
        pnr pnrVar = pnr.c;
        pnrVar.getClass();
        pnrVar.a(lVarL.getClass()).a(lVarL, lVar);
        this.c = lVarL;
    }

    public final Object clone() {
        khe kheVar = (khe) this.b.d(vhe.NEW_BUILDER);
        boolean zH = this.c.h();
        l lVar = this.c;
        if (zH) {
            lVar.i();
            lVar = this.c;
        }
        kheVar.c = lVar;
        return kheVar;
    }
}
