package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qbc implements wk6, ifw {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qbc(Object obj, Object obj2, boolean z) {
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        Collection<Long> collection = (Collection) this.c;
        sfk sfkVar = (sfk) this.d;
        new s5d((byte) 2);
        gvp gvpVar = new gvp("MapWorker", "getMapsByLocalIds");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        String strH = rr4.h(collection.size(), " maps to retrieve");
        ((ykg) lgjVar.o()).g(gvpVar, new ruw(strH, gvpVar.asSpanRoot()), hvw.a(strH));
        v78 v78Var = (v78) sfkVar.s;
        muj mujVar = v78Var.p;
        mujVar.getClass();
        StringBuilder sb = new StringBuilder();
        for (Long l : collection) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(l.toString());
        }
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = muj.b;
        osxVar.c = d6e.B("_id IN (", sb.toString(), ")");
        osxVar.d = new String[0];
        ArrayList arrayListD = muj.d(mujVar.a.o(osxVar.a()));
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(v78Var.k((ekk) it.next(), this.b));
        }
        String str = StringsKt.T("") ? null : "";
        if (str != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
        }
        lgjVar.c(gvpVar);
        qewVar.b(arrayList);
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        return ((Integer) task.getResult()).intValue() != 402 ? task : s39.x((Context) this.c, (Intent) this.d, this.b).continueWith(new ks8((byte) 1), new dx9((byte) 18));
    }
}
