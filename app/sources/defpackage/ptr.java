package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ptr {
    public final List a;

    public ptr(InstrumentedConfig instrumentedConfig) {
        instrumentedConfig.getClass();
        List<String> sensitiveKeysDenylist = instrumentedConfig.getRedaction().getSensitiveKeysDenylist();
        this.a = sensitiveKeysDenylist != null ? CollectionsKt.F0(10000, sensitiveKeysDenylist) : null;
    }

    public boolean a(String str) {
        str.getClass();
        List list = this.a;
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (sdx.J(128, (String) it.next()).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public List b(t040 t040Var) {
        String str;
        int i;
        List listSingletonList;
        rd50 rd50Var = new rd50((byte[]) t040Var.e);
        ArrayList arrayList = this.a;
        while (rd50Var.n() > 0) {
            int iT = rd50Var.t();
            int iT2 = rd50Var.b + rd50Var.t();
            if (iT == 134) {
                arrayList = new ArrayList();
                int iT3 = rd50Var.t() & 31;
                for (int i2 = 0; i2 < iT3; i2++) {
                    String strB = rd50Var.b(3, StandardCharsets.UTF_8);
                    int iT4 = rd50Var.t();
                    boolean z = (iT4 & 128) != 0;
                    if (z) {
                        i = iT4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bT = (byte) rd50Var.t();
                    rd50Var.k(1);
                    if (z) {
                        int i3 = bT & 64;
                        byte[] bArr = i250.a;
                        listSingletonList = Collections.singletonList(i3 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    r570 r570Var = new r570();
                    r570Var.c(str);
                    r570Var.d = strB;
                    r570Var.G = i;
                    r570Var.o = listSingletonList;
                    arrayList.add(new r670(r570Var));
                }
            }
            rd50Var.j(iT2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public /* synthetic */ ptr(List list) {
        this.a = list;
    }
}
