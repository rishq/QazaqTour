package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class skq extends bl20 {
    public final g8o c;
    public final ei20 d;
    public final j4d e;
    public final nkq f;
    public final hz0 g;
    public final SnapshotStateList h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;
    public y1x k;

    public skq(g8o g8oVar, ei20 ei20Var, j4d j4dVar, nkq nkqVar, hz0 hz0Var) {
        g8oVar.getClass();
        ei20Var.getClass();
        j4dVar.getClass();
        nkqVar.getClass();
        hz0Var.getClass();
        this.c = g8oVar;
        this.d = ei20Var;
        this.e = j4dVar;
        this.f = nkqVar;
        this.g = hz0Var;
        ArrayList arrayListF = e0t.F();
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(arrayListF);
        this.h = snapshotStateList;
        wra entries = ujq.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((ujq) it.next()).getDetailContent());
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : arrayList) {
            linkedHashMap.put(obj, this.e.b(((wjq) obj).getVideoRemoteConfigKey()));
        }
        this.i = linkedHashMap;
        this.j = new LinkedHashMap();
        Continuation continuation = null;
        uq50.O(new ced(this.f.b(), new cbq((Object) this, continuation, (byte) 6), (byte) 2), a930.G(this));
        this.k = ln1.f0(a930.G(this), null, null, new qcm(this, continuation, (byte) 29), 3);
    }

    @Override // defpackage.bl20
    public final void A6() {
        g8o g8oVar = this.c;
        ln1.f0(g8oVar.c, g8oVar.b, null, new e8o(g8oVar, null, (byte) 1), 2);
    }

    public final void B6() {
        ln1.f0(a930.G(this), null, null, new rkq(this, null, (byte) 1), 3);
    }
}
