package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class c79 implements zg1 {
    public static final /* synthetic */ dgh[] c = {new lkr(c79.class, "annotations", "getAnnotations()Ljava/util/List;", 0)};
    public final bcj b;

    public c79(fcj fcjVar, Function0 function0) {
        fcjVar.getClass();
        this.b = new bcj(fcjVar, function0);
    }

    @Override // defpackage.zg1
    public final /* bridge */ hg1 B0(evd evdVar) {
        return nat.J(this, evdVar);
    }

    @Override // defpackage.zg1
    public boolean isEmpty() {
        c[0].getClass();
        return ((List) this.b.invoke()).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        c[0].getClass();
        return ((List) this.b.invoke()).iterator();
    }

    @Override // defpackage.zg1
    public final /* bridge */ boolean u0(evd evdVar) {
        return nat.O(this, evdVar);
    }
}
