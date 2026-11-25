package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k4h extends oc10 {
    public j3 b;
    public Object c;
    public final /* synthetic */ byte d;
    public final Iterator e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k4h(huv huvVar) {
        this();
        this.d = (byte) 1;
        this.f = huvVar;
        this.e = huvVar.c.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        j3 j3Var = this.b;
        j3 j3Var2 = j3.FAILED;
        ln1.F(j3Var != j3Var2);
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.b = j3Var2;
            byte b = this.d;
            Object obj = null;
            Object obj2 = this.f;
            Iterator it = this.e;
            switch (b) {
                case 0:
                    while (true) {
                        if (!it.hasNext()) {
                            this.b = j3.DONE;
                            break;
                        } else {
                            next = it.next();
                            if (((oyq) obj2).apply(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    while (true) {
                        if (!it.hasNext()) {
                            this.b = j3.DONE;
                            break;
                        } else {
                            next = it.next();
                            if (((huv) obj2).d.contains(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
            }
            this.c = obj;
            if (this.b != j3.DONE) {
                this.b = j3.READY;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        this.b = j3.NOT_READY;
        Object obj = this.c;
        this.c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k4h(Iterator it, oyq oyqVar) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = oyqVar;
    }

    public k4h() {
        this.b = j3.NOT_READY;
    }
}
