package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class usf extends bl20 {
    public final auf c;
    public final s9 d;
    public final dl e;
    public final xme f;
    public final e6x g;
    public final g1s h;
    public tsf i;
    public y1x j;

    public usf(auf aufVar, s9 s9Var, dl dlVar, xme xmeVar) {
        aufVar.getClass();
        s9Var.getClass();
        this.c = aufVar;
        this.d = s9Var;
        this.e = dlVar;
        this.f = xmeVar;
        e6x e6xVarO = al6.O(xsf.a);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        this.i = vsf.a;
    }

    public final ysf B6() {
        Instant instantNow = Instant.now();
        List listB0 = CollectionsKt.B0(this.i.a, new lff((byte) 2));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB0) {
            if (vsf.a((hrf) obj).isBefore(instantNow)) {
                arrayList2.add(obj);
            } else {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(D6((hrf) it.next()));
        }
        tfg tfgVarC0 = isg.c0(arrayList3);
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(D6((hrf) it2.next()));
        }
        return new ysf(tfgVarC0, isg.c0(arrayList4), this.i.c, false);
    }

    public final void C6() {
        y1x y1xVar = this.j;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.j = ln1.f0(a930.G(this), null, null, new c2f((Object) this, continuation, (byte) 14), 3);
    }

    public final rsf D6(hrf hrfVar) {
        String strZ;
        String str = hrfVar.a;
        String str2 = hrfVar.b;
        LocalDate localDate = hrfVar.e;
        LocalTime localTime = hrfVar.f;
        ZoneId zoneId = hrfVar.g;
        ctf ctfVar = hrfVar.c;
        boolean z = ctfVar instanceof btf;
        dl dlVar = this.e;
        if (z) {
            strZ = dlVar.z(((btf) ctfVar).a, heg.c);
        } else {
            if (!(ctfVar instanceof atf)) {
                k530.a();
                return null;
            }
            strZ = ((pn3) dlVar.j).b(((atf) ctfVar).a, null).b;
        }
        String str3 = strZ;
        List<euf> list = hrfVar.i;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (euf eufVar : list) {
            String strA = eufVar.a();
            String strA2 = dlVar.a(eufVar.a);
            strA2.getClass();
            arrayList.add(new uw2(strA, false, new sw2(strA2)));
        }
        return new rsf(str, str2, localDate, localTime, zoneId, str3, isg.c0(arrayList), hrfVar.j);
    }
}
