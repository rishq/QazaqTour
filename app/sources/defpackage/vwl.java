package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vwl {
    public sml a;
    public boolean b;

    public enl a() {
        return new fd9(this);
    }

    public final sml b() {
        sml smlVar = this.a;
        if (smlVar != null) {
            return smlVar;
        }
        k530.f("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    public void d(List list, nol nolVar) {
        list.getClass();
        o1d o1dVar = new o1d(new p1d(zlv.o(new rz4(list, (byte) 0), new v5k((Object) this, (Object) nolVar, (byte) 26)), false, new ftu((byte) 14)));
        while (o1dVar.hasNext()) {
            b().g((nml) o1dVar.next());
        }
    }

    public void e(sml smlVar) {
        this.a = smlVar;
        this.b = true;
    }

    public void f(nml nmlVar) {
        enl enlVar = nmlVar.c;
        if (enlVar == null) {
            enlVar = null;
        }
        if (enlVar == null) {
            return;
        }
        c(enlVar, null, uhj.C(new t9l((byte) 29)));
        b().c(nmlVar);
    }

    public Bundle h() {
        return null;
    }

    public void i(nml nmlVar, boolean z) {
        List list = (List) b().e.b.getValue();
        if (!list.contains(nmlVar)) {
            i1f.v("popBackStack was called with ", nmlVar, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        nml nmlVar2 = null;
        while (j()) {
            nmlVar2 = (nml) listIterator.previous();
            if (Intrinsics.f(nmlVar2, nmlVar)) {
                break;
            }
        }
        if (nmlVar2 != null) {
            b().d(nmlVar2, z);
        }
    }

    public boolean j() {
        return true;
    }

    public void g(Bundle bundle) {
    }

    public enl c(enl enlVar, Bundle bundle, nol nolVar) {
        return enlVar;
    }
}
