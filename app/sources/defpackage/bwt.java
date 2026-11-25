package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bwt implements Iterator {
    public final /* synthetic */ byte b;
    public final AbstractCollection c;
    public Iterable d;

    public bwt(bh60 bh60Var) {
        this.b = (byte) 1;
        if (!(bh60Var instanceof wi60)) {
            this.c = null;
            this.d = (xg60) bh60Var;
            return;
        }
        wi60 wi60Var = (wi60) bh60Var;
        ArrayDeque arrayDeque = new ArrayDeque(wi60Var.h);
        this.c = arrayDeque;
        arrayDeque.push(wi60Var);
        bh60 bh60Var2 = wi60Var.e;
        while (bh60Var2 instanceof wi60) {
            wi60 wi60Var2 = (wi60) bh60Var2;
            ((ArrayDeque) this.c).push(wi60Var2);
            bh60Var2 = wi60Var2.e;
        }
        this.d = (xg60) bh60Var2;
    }

    public pqi a() {
        Stack stack = (Stack) this.c;
        pqi pqiVar = (pqi) this.d;
        pqi pqiVar2 = null;
        if (pqiVar == null) {
            ea20.f();
            return null;
        }
        while (!stack.isEmpty()) {
            as3 as3Var = ((dwt) stack.pop()).e;
            while (as3Var instanceof dwt) {
                dwt dwtVar = (dwt) as3Var;
                stack.push(dwtVar);
                as3Var = dwtVar.d;
            }
            pqi pqiVar3 = (pqi) as3Var;
            if (pqiVar3.c.length != 0) {
                pqiVar2 = pqiVar3;
                break;
            }
        }
        this.d = pqiVar2;
        return pqiVar;
    }

    public xg60 b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        xg60 xg60Var = (xg60) this.d;
        xg60 xg60Var2 = null;
        if (xg60Var == null) {
            ea20.f();
            return null;
        }
        while (arrayDeque != null && !arrayDeque.isEmpty()) {
            bh60 bh60Var = ((wi60) arrayDeque.pop()).f;
            while (bh60Var instanceof wi60) {
                wi60 wi60Var = (wi60) bh60Var;
                arrayDeque.push(wi60Var);
                bh60Var = wi60Var.e;
            }
            xg60 xg60Var3 = (xg60) bh60Var;
            if (xg60Var3.n() != 0) {
                xg60Var2 = xg60Var3;
                break;
            }
        }
        this.d = xg60Var2;
        return xg60Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return ((pqi) this.d) != null;
            default:
                return ((xg60) this.d) != null;
        }
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        switch (this.b) {
            case 0:
                return a();
            default:
                return b();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bwt(as3 as3Var, int i) {
        this(as3Var);
        this.b = (byte) 0;
    }

    public bwt(as3 as3Var) {
        this.b = (byte) 0;
        this.c = new Stack();
        while (as3Var instanceof dwt) {
            dwt dwtVar = (dwt) as3Var;
            ((Stack) this.c).push(dwtVar);
            as3Var = dwtVar.d;
        }
        this.d = (pqi) as3Var;
    }
}
