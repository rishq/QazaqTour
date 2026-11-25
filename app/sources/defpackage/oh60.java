package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.internal.ads.zzgyz;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class oh60 implements Cloneable {
    public final rh60 b;
    public rh60 c;

    public oh60(rh60 rh60Var) {
        this.b = rh60Var;
        if (rh60Var.u()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = rh60Var.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Iterable iterable, zh60 zh60Var) {
        Charset charset = ai60.a;
        iterable.getClass();
        if (iterable instanceof ei60) {
            List listB = ((ei60) iterable).b();
            fbu.u(zh60Var);
            zh60Var.size();
            Iterator it = listB.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof bh60) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                bh60.A(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof ri60) {
            zh60Var.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (zh60Var instanceof ArrayList) {
                ((ArrayList) zh60Var).ensureCapacity(zh60Var.size() + size);
            } else if (zh60Var instanceof ti60) {
                ti60 ti60Var = (ti60) zh60Var;
                int i = ti60Var.d + size;
                int length = ti60Var.c.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = n830.c(length, 3, 2, 1, 10);
                        }
                        ti60Var.c = Arrays.copyOf(ti60Var.c, length);
                    } else {
                        ti60Var.c = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size2 = zh60Var.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    e(size2, zh60Var);
                    throw null;
                }
                zh60Var.add(obj);
            }
            return;
        }
        List list = (List) iterable;
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list.get(i2);
            if (obj2 == null) {
                e(size2, zh60Var);
                throw null;
            }
            zh60Var.add(obj2);
        }
    }

    public static void e(int i, List list) {
        String strH = d6e.h(list.size() - i, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i) {
                throw new NullPointerException(strH);
            }
            list.remove(size);
        }
    }

    public final void a(byte[] bArr, jh60 jh60Var) throws zzgwz {
        int length = bArr.length;
        d();
        try {
            si60.c.a(this.c.getClass()).i(this.c, bArr, 0, length, new u42(jh60Var));
        } catch (zzgwz e) {
            throw e;
        } catch (IOException e2) {
            rbc.i("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final rh60 c() {
        boolean zU = this.c.u();
        rh60 rh60Var = this.c;
        if (zU) {
            rh60Var.getClass();
            si60.c.a(rh60Var.getClass()).a(rh60Var);
            rh60Var.l();
            rh60Var = this.c;
        }
        rh60Var.getClass();
        if (rh60.y(rh60Var, true)) {
            return rh60Var;
        }
        throw new zzgyz();
    }

    public final Object clone() {
        oh60 oh60Var = (oh60) this.b.v(qh60.zze, null);
        boolean zU = this.c.u();
        rh60 rh60Var = this.c;
        if (zU) {
            rh60Var.getClass();
            si60.c.a(rh60Var.getClass()).a(rh60Var);
            rh60Var.l();
            rh60Var = this.c;
        }
        oh60Var.c = rh60Var;
        return oh60Var;
    }

    public final void d() {
        if (this.c.u()) {
            return;
        }
        rh60 rh60VarP = this.b.p();
        si60.c.a(rh60VarP.getClass()).b(rh60VarP, this.c);
        this.c = rh60VarP;
    }
}
