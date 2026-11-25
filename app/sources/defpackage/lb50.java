package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lb50 {
    protected int zza;

    public static void c(ArrayList arrayList, List list) {
        Charset charset = ex50.a;
        int size = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof ag60) {
            ag60 ag60Var = (ag60) list;
            int i = ag60Var.d + size;
            int length = ag60Var.c.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = n830.c(length, 3, 2, 1, 10);
                    }
                    ag60Var.c = Arrays.copyOf(ag60Var.c, length);
                } else {
                    ag60Var.c = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = list.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String strH = d6e.h(list.size() - size2, "Element at index ", " is null.");
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        k530.j(strH);
                        return;
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public final byte[] a() {
        try {
            ot50 ot50Var = (ot50) this;
            int iF = ot50Var.f();
            byte[] bArr = new byte[iF];
            Logger logger = yk50.e;
            yk50 yk50Var = new yk50(bArr, iF);
            zg60 zg60VarB = jf60.c.b(ot50Var.getClass());
            fe20 fe20Var = yk50Var.a;
            if (fe20Var == null) {
                fe20Var = new fe20(yk50Var);
            }
            zg60VarB.g(ot50Var, fe20Var);
            if (iF - yk50Var.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            rbc.i(d6e.B("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public abstract int b(zg60 zg60Var);
}
