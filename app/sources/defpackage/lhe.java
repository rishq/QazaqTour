package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.d;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lhe implements s1l, Cloneable {
    public final d b;
    public d c;

    public lhe(d dVar) {
        this.b = dVar;
        if (dVar.o()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = dVar.r();
    }

    public static void h(List list, Iterable iterable) {
        Charset charset = dwg.a;
        iterable.getClass();
        if (iterable instanceof b2i) {
            List listE = ((b2i) iterable).e();
            b2i b2iVar = (b2i) list;
            int size = list.size();
            for (Object obj : listE) {
                if (obj == null) {
                    String str = "Element at index " + (b2iVar.size() - size) + " is null.";
                    for (int size2 = b2iVar.size() - 1; size2 >= size; size2--) {
                        b2iVar.remove(size2);
                    }
                    k530.j(str);
                    return;
                }
                if (obj instanceof xr3) {
                    b2iVar.l0((xr3) obj);
                } else {
                    b2iVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof g5r) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                k530.j(str2);
                return;
            }
            list.add(obj2);
        }
    }

    public static void n(Object obj, Object obj2) {
        rnr rnrVar = rnr.c;
        rnrVar.getClass();
        rnrVar.a(obj.getClass()).a(obj, obj2);
    }

    public final Object clone() {
        lhe lheVar = (lhe) this.b.k(whe.NEW_BUILDER);
        lheVar.c = j();
        return lheVar;
    }

    public final d i() {
        d dVarJ = j();
        dVarJ.getClass();
        if (d.n(dVarJ, true)) {
            return dVarJ;
        }
        throw new UninitializedMessageException();
    }

    public final d j() {
        boolean zO = this.c.o();
        d dVar = this.c;
        if (!zO) {
            return dVar;
        }
        dVar.getClass();
        rnr rnrVar = rnr.c;
        rnrVar.getClass();
        rnrVar.a(dVar.getClass()).b(dVar);
        dVar.p();
        return this.c;
    }

    public final void k() {
        if (this.c.o()) {
            return;
        }
        d dVarR = this.b.r();
        n(dVarR, this.c);
        this.c = dVarR;
    }

    public final void l(d dVar) {
        if (this.b.equals(dVar)) {
            return;
        }
        k();
        n(this.c, dVar);
    }

    public final void m(byte[] bArr, int i, int i2, y5c y5cVar) throws InvalidProtocolBufferException {
        k();
        try {
            rnr rnrVar = rnr.c;
            d dVar = this.c;
            rnrVar.getClass();
            rnrVar.a(dVar.getClass()).j(this.c, bArr, i, i + i2, new u42(y5cVar));
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            rbc.i("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.g();
        }
    }
}
