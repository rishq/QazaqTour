package defpackage;

import com.alltrails.alltrails.sync.workmanager.liveshare.LiveShareMarkSafeWorker;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ysi {
    public final wvh a;

    public ysi(wvh wvhVar) {
        wvhVar.getClass();
        this.a = wvhVar;
    }

    public final void a() {
        oh9 oh9Var = new oh9(LiveShareMarkSafeWorker.class);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.CONNECTED;
        l0nVar.getClass();
        ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        Pair[] pairArr = {new Pair("WORKER_CLASS_KEY", "LiveShareMarkSafeWorker")};
        an1 an1Var = new an1((byte) 1);
        Pair pair = pairArr[0];
        an1Var.e(pair.c, (String) pair.b);
        ((t930) oh9Var.b).e = an1Var.b();
        ((y830) this.a.get()).c("LiveShareMarkSafeWorker", v1b.REPLACE, oh9Var.b());
    }
}
