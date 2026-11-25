package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bh1 implements zg1 {
    public final /* synthetic */ byte b;
    public final Object c;

    public bh1(List list, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                list.getClass();
                this.c = list;
                break;
            default:
                this.c = list;
                break;
        }
    }

    @Override // defpackage.zg1
    public final hg1 B0(evd evdVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return nat.J(this, evdVar);
            case 1:
                evdVar.getClass();
                return (hg1) zlv.j(zlv.p(CollectionsKt.J((List) obj), new yk5(evdVar, (byte) 0)));
            default:
                evdVar.getClass();
                if (Intrinsics.f(evdVar, (evd) obj)) {
                    return ooa.a;
                }
                return null;
        }
    }

    @Override // defpackage.zg1
    public final boolean isEmpty() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((List) obj).isEmpty();
            case 1:
                List list = (List) obj;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((zg1) it.next()).isEmpty()) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((List) obj).iterator();
            case 1:
                return new r6d(zlv.k(CollectionsKt.J((List) obj), f6.t));
            default:
                y9a.b.getClass();
                return x9a.b;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return ((List) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zg1
    public final boolean u0(evd evdVar) {
        switch (this.b) {
            case 0:
                return nat.O(this, evdVar);
            case 1:
                evdVar.getClass();
                Iterator it = ((Iterable) CollectionsKt.J((List) this.c).b).iterator();
                while (it.hasNext()) {
                    if (((zg1) it.next()).u0(evdVar)) {
                        return true;
                    }
                }
                return false;
            default:
                return nat.O(this, evdVar);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bh1(zg1[] zg1VarArr) {
        this(w52.X(zg1VarArr), (byte) 1);
        this.b = (byte) 1;
    }

    public bh1(evd evdVar) {
        this.b = (byte) 2;
        evdVar.getClass();
        this.c = evdVar;
    }
}
