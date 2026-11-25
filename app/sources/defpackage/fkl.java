package defpackage;

import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fkl implements dkl {
    public final kmr a;
    public final imr b;

    public fkl(kmr kmrVar, imr imrVar) {
        kmrVar.getClass();
        imrVar.getClass();
        this.a = kmrVar;
        this.b = imrVar;
    }

    @Override // defpackage.dkl
    public final boolean a(int i) {
        return ((Boolean) c(i).d).booleanValue();
    }

    @Override // defpackage.dkl
    public final String b(int i) {
        tz00 tz00VarC = c(i);
        List list = (List) tz00VarC.b;
        String strB0 = CollectionsKt.b0((List) tz00VarC.c, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strB0;
        }
        return CollectionsKt.b0(list, "/", null, null, null, 62) + '/' + strB0;
    }

    public final tz00 c(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            hmr hmrVar = (hmr) this.b.c.get(i);
            String str = (String) this.a.c.get(hmrVar.e);
            gmr gmrVar = hmrVar.f;
            gmrVar.getClass();
            int i2 = ekl.a[gmrVar.ordinal()];
            if (i2 == 1) {
                linkedList2.addFirst(str);
            } else if (i2 == 2) {
                linkedList.addFirst(str);
            } else {
                if (i2 != 3) {
                    k530.a();
                    return null;
                }
                linkedList2.addFirst(str);
                z = true;
            }
            i = hmrVar.d;
        }
        return new tz00(linkedList, linkedList2, Boolean.valueOf(z));
    }

    @Override // defpackage.dkl
    public final String getString(int i) {
        String str = (String) this.a.c.get(i);
        str.getClass();
        return str;
    }
}
