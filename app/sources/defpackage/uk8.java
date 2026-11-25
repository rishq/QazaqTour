package defpackage;

import android.graphics.Bitmap;
import com.mapbox.maps.SnapshotResultCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uk8 implements vpi, SnapshotResultCallback, uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uk8(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [y9a] */
    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        Object arrayList;
        byte b = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 2:
                Object objA = ((de00) obj).a.a(j);
                if (objA != null) {
                    ihnVar.c(objA);
                }
                ihnVar.a();
                break;
            case 3:
                ll00 ll00Var = (ll00) obj;
                ArrayList arrayListH = ll00Var.a.p.h(-1, j, null);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListH));
                Iterator it = arrayListH.iterator();
                while (it.hasNext()) {
                    arrayList2.add(ll00Var.a.k((ekk) it.next(), false));
                }
                if (!arrayList2.isEmpty()) {
                    ihnVar.c(arrayList2);
                }
                ihnVar.a();
                break;
            default:
                z420 z420Var = (z420) obj;
                wq10 wq10VarA = z420Var.y.A(j);
                if (wq10VarA != null) {
                    LinkedList linkedListY = z420Var.y.y(wq10VarA.getLocalId());
                    arrayList = new ArrayList();
                    for (Object obj2 : linkedListY) {
                        if (!((pd00) obj2).isMarkedForDeletion()) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = y9a.b;
                }
                ihnVar.c(arrayList);
                ihnVar.a();
                break;
        }
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((gz0) obj).e((fz0) this.d, this.c);
    }

    @Override // com.mapbox.maps.SnapshotResultCallback
    public void onSnapshotResult(Bitmap bitmap, String str) {
        d8n d8nVar = (d8n) ((scn) this.d).j.get(Long.valueOf(this.c));
        if (d8nVar != null) {
            d8nVar.o(bitmap);
        }
    }
}
