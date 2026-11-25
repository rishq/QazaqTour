package defpackage;

import com.google.android.gms.internal.measurement.zzkb;
import com.google.android.gms.internal.measurement.zzmh;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cr60 implements Cloneable {
    public final dr60 b;
    public dr60 c;

    public cr60(dr60 dr60Var) {
        this.b = dr60Var;
        if (dr60Var.l()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = (dr60) dr60Var.c(4);
    }

    public static void b(int i, List list) {
        String strH = d6e.h(list.size() - i, "Element at index ", " is null.");
        for (int size = list.size() - 1; size >= i; size--) {
            list.remove(size);
        }
        throw new NullPointerException(strH);
    }

    public static void c(List list, Iterable iterable) {
        Charset charset = hr60.a;
        iterable.getClass();
        if (iterable instanceof ss60) {
            List listM639b = ((ss60) iterable).m639b();
            ss60 ss60Var = (ss60) list;
            int size = list.size();
            for (Object obj : listM639b) {
                if (obj == null) {
                    String strH = d6e.h(ss60Var.size() - size, "Element at index ", " is null.");
                    for (int size2 = ss60Var.size() - 1; size2 >= size; size2--) {
                        ss60Var.remove(size2);
                    }
                    k530.j(strH);
                    return;
                }
                if (obj instanceof yo60) {
                    ss60Var.m640b();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    yo60.k(bArr, 0, bArr.length);
                    ss60Var.m640b();
                } else {
                    ss60Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof hu60) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            }
            if (list instanceof ju60) {
                ju60 ju60Var = (ju60) list;
                int i = ju60Var.d + size3;
                Object[] objArr = ju60Var.c;
                if (i > objArr.length) {
                    if (objArr.length == 0) {
                        ju60Var.c = new Object[Math.max(i, 10)];
                    } else {
                        int length = objArr.length;
                        while (length < i) {
                            length = n830.c(length, 3, 2, 1, 10);
                        }
                        ju60Var.c = Arrays.copyOf(ju60Var.c, length);
                    }
                }
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    b(size4, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i2 = 0; i2 < size5; i2++) {
            Object obj3 = list2.get(i2);
            if (obj3 == null) {
                b(size4, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public final cr60 a(dr60 dr60Var) {
        dr60 dr60Var2 = this.b;
        if (dr60Var2.equals(dr60Var)) {
            return this;
        }
        if (!this.c.l()) {
            dr60 dr60Var3 = (dr60) dr60Var2.c(4);
            dr60 dr60Var4 = this.c;
            lu60 lu60Var = lu60.c;
            lu60Var.getClass();
            lu60Var.a(dr60Var3.getClass()).i(dr60Var3, dr60Var4);
            this.c = dr60Var3;
        }
        dr60 dr60Var5 = this.c;
        lu60 lu60Var2 = lu60.c;
        lu60Var2.getClass();
        lu60Var2.a(dr60Var5.getClass()).i(dr60Var5, dr60Var);
        return this;
    }

    public final Object clone() {
        cr60 cr60Var = (cr60) this.b.c(5);
        boolean zL = this.c.l();
        dr60 dr60Var = this.c;
        if (zL) {
            dr60Var.j();
            dr60Var = this.c;
        }
        cr60Var.c = dr60Var;
        return cr60Var;
    }

    public final dr60 d() {
        boolean zL = this.c.l();
        dr60 dr60Var = this.c;
        if (zL) {
            dr60Var.j();
            dr60Var = this.c;
        }
        boolean zA = true;
        byte bByteValue = ((Byte) dr60Var.c(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zA = false;
            } else {
                lu60 lu60Var = lu60.c;
                lu60Var.getClass();
                zA = lu60Var.a(dr60Var.getClass()).a(dr60Var);
                dr60Var.c(2);
            }
        }
        if (zA) {
            return dr60Var;
        }
        throw new zzmh("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void e() {
        if (this.c.l()) {
            return;
        }
        dr60 dr60Var = (dr60) this.b.c(4);
        dr60 dr60Var2 = this.c;
        lu60 lu60Var = lu60.c;
        lu60Var.getClass();
        lu60Var.a(dr60Var.getClass()).i(dr60Var, dr60Var2);
        this.c = dr60Var;
    }

    public final void f(byte[] bArr, int i, cq60 cq60Var) throws zzkb {
        if (!this.c.l()) {
            dr60 dr60Var = (dr60) this.b.c(4);
            dr60 dr60Var2 = this.c;
            lu60 lu60Var = lu60.c;
            lu60Var.getClass();
            lu60Var.a(dr60Var.getClass()).i(dr60Var, dr60Var2);
            this.c = dr60Var;
        }
        try {
            lu60 lu60Var2 = lu60.c;
            dr60 dr60Var3 = this.c;
            lu60Var2.getClass();
            qu60 qu60VarA = lu60Var2.a(dr60Var3.getClass());
            dr60 dr60Var4 = this.c;
            u42 u42Var = new u42();
            cq60Var.getClass();
            qu60VarA.e(dr60Var4, bArr, 0, i, u42Var);
        } catch (zzkb e) {
            throw e;
        } catch (IOException e2) {
            rbc.i("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzkb.d();
        }
    }
}
