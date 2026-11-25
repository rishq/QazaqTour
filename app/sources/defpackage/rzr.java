package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rzr extends zad {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzr(vcw vcwVar, vcw vcwVar2) {
        super(vcwVar, vcwVar2);
        vcwVar.getClass();
        vcwVar2.getClass();
        xmh.a.b(vcwVar, vcwVar2);
    }

    public static final ArrayList m0(p69 p69Var, vmh vmhVar) throws IOException {
        List<c410> listR = vmhVar.R();
        ArrayList arrayList = new ArrayList(jz4.q(10, listR));
        for (c410 c410Var : listR) {
            c410Var.getClass();
            StringBuilder sb = new StringBuilder();
            CollectionsKt.a0(a.c(c410Var), sb, ", ", null, null, new m69(p69Var, (byte) 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static final String n0(String str, String str2) {
        if (!StringsKt.M(str, '<')) {
            return str;
        }
        return StringsKt.m0('<', str, str) + '<' + str2 + '>' + StringsKt.k0('>', str, str);
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        vcw vcwVar = this.c;
        vcwVar.getClass();
        vcw vcwVar2 = this.d;
        vcwVar2.getClass();
        return new rzr(vcwVar, vcwVar2);
    }

    @Override // defpackage.od10
    public final od10 h0(boolean z) {
        return new rzr(this.c.h0(z), this.d.h0(z));
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: i0 */
    public final od10 f0(bnh bnhVar) {
        vcw vcwVar = this.c;
        vcwVar.getClass();
        vcw vcwVar2 = this.d;
        vcwVar2.getClass();
        return new rzr(vcwVar, vcwVar2);
    }

    @Override // defpackage.od10
    public final od10 j0(t210 t210Var) {
        t210Var.getClass();
        return new rzr(this.c.j0(t210Var), this.d.j0(t210Var));
    }

    @Override // defpackage.zad
    public final vcw k0() {
        return this.c;
    }

    @Override // defpackage.zad
    public final String l0(p69 p69Var, p69 p69Var2) throws IOException {
        vcw vcwVar = this.c;
        String strQ = p69Var.Q(vcwVar);
        vcw vcwVar2 = this.d;
        String strQ2 = p69Var.Q(vcwVar2);
        if (p69Var2.a.p()) {
            return "raw (" + strQ + CallerDataConverter.DEFAULT_RANGE_DELIMITER + strQ2 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (vcwVar2.R().isEmpty()) {
            return p69Var.x(strQ, strQ2, z7j.I(this));
        }
        ArrayList arrayListM0 = m0(p69Var, vcwVar);
        ArrayList arrayListM1 = m0(p69Var, vcwVar2);
        String strB0 = CollectionsKt.b0(arrayListM0, ", ", null, null, mxn.m, 30);
        ArrayList arrayListU0 = CollectionsKt.U0(arrayListM0, arrayListM1);
        if (!arrayListU0.isEmpty()) {
            Iterator it = arrayListU0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strQ2 = n0(strQ2, strB0);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.b;
                String str2 = (String) pair.c;
                if (!Intrinsics.f(str, StringsKt.Y("out ", str2)) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strQ2 = n0(strQ2, strB0);
            break;
        }
        String strN0 = n0(strQ, strB0);
        return strN0.equals(strQ2) ? strN0 : p69Var.x(strN0, strQ2, z7j.I(this));
    }

    @Override // defpackage.zad, defpackage.vmh
    public final kuk w() {
        do4 do4VarC = c0().C();
        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar == null) {
            bwm.v(c0().C(), "Incorrect classifier: ");
            return null;
        }
        kuk kukVarR = x9lVar.R(new qzr());
        kukVarR.getClass();
        return kukVarR;
    }
}
