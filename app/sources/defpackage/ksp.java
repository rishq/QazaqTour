package defpackage;

import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ksp {
    public static final /* synthetic */ ksp a = new ksp();
    public static final Set b = w52.a0(new Character[]{' ', '\t', '\n', Character.valueOf(StringUtil.CARRIAGE_RETURN)});

    public static ArrayList a(isp ispVar, List list, String str) {
        boolean z;
        list.getClass();
        List<nsp> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (nsp nspVar : list2) {
            bah bahVarC = c(nspVar.b);
            if (bahVarC != null) {
                try {
                    u8h.d.a(ispVar.e(), bahVarC);
                    z = false;
                } catch (Exception unused) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z2 = z;
            String str2 = nspVar.a;
            arrayList.add(new p5b(str2, Intrinsics.f(str2, str), (String) null, bahVarC, z2, 4));
        }
        return arrayList;
    }

    public static ArrayList b(isp ispVar, List list, String str) {
        Object next;
        boolean z;
        list.getClass();
        List<xc20> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (xc20 xc20Var : list2) {
            Iterator it = ispVar.g().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((ptp) next).getKey(), xc20Var.a));
            ptp ptpVar = (ptp) next;
            fsp fspVarA = ptpVar != null ? ptpVar.a() : null;
            boolean z2 = true;
            boolean z3 = fspVarA != null;
            bah bahVar = xc20Var.d;
            if (z3 || bahVar == null) {
                z = false;
            } else {
                try {
                    u8h.d.a(ispVar.e(), bahVar);
                    z2 = false;
                } catch (Exception unused) {
                }
                z = z2;
            }
            String str2 = xc20Var.a;
            arrayList.add(new p5b(str2, Intrinsics.f(str2, str), (String) null, z3 ? null : xc20Var.d, z, 36));
        }
        return arrayList;
    }

    public static bah c(String str) {
        Object fctVar;
        str.getClass();
        try {
            ect ectVar = gct.c;
            ArrayList arrayList = new ArrayList(str.length());
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (CharsKt.c(cCharAt) && !b.contains(Character.valueOf(cCharAt))) {
                    cCharAt = ' ';
                }
                arrayList.add(Character.valueOf(cCharAt));
            }
            String strB0 = CollectionsKt.b0(arrayList, "", null, null, null, 62);
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            k9h k9hVar = (k9h) t8hVar.b(o9h.a, strB0);
            fctVar = k9hVar instanceof bah ? (bah) k9hVar : null;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        ect ectVar3 = gct.c;
        return (bah) (fctVar instanceof fct ? null : fctVar);
    }
}
