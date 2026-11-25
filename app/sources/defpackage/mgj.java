package defpackage;

import java.util.Date;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mgj implements ofy {
    public final anc b;
    public final nfy c;
    public final boolean d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final ykg g = new ykg((Object) this, (byte) 6);

    public mgj(anc ancVar, nfy nfyVar, boolean z) {
        this.b = ancVar;
        this.c = nfyVar;
        this.d = z;
    }

    public static String b(long j, long j2) {
        return StringsKt.X(j + "ms", 6, ' ') + " (" + (j - j2) + "ms)";
    }

    @Override // defpackage.ofy
    public final void c(eaz eazVar) {
        eazVar.getClass();
        long jG = g(eazVar);
        r(eazVar);
        long jG2 = g(eazVar);
        p(eazVar, "End", eazVar.asSpanRoot(), b(jG2, jG));
        q(eazVar, jG2);
        this.e.remove(eazVar);
        this.f.remove(eazVar);
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        eazVar.getClass();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        LinkedHashMap linkedHashMap = this.e;
        linkedHashMap.put(eazVar, lValueOf);
        ruw ruwVarAsSpanRoot = eazVar.asSpanRoot();
        Object obj = linkedHashMap.get(eazVar);
        Long l = (Long) linkedHashMap.get(eazVar);
        p(eazVar, "Start", ruwVarAsSpanRoot, obj + " (" + new Date(l != null ? l.longValue() : 0L) + ")");
        return new laz(this, eazVar);
    }

    public final long g(eaz eazVar) {
        Long l = (Long) this.f.get(eazVar);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // defpackage.ofy
    public final nfy h() {
        return this.c;
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        eazVar.getClass();
        p(eazVar, "", eazVar.asSpanRoot(), "Skipping connectivity attributes");
    }

    @Override // defpackage.ofy
    public final void j(eaz eazVar) {
        eazVar.getClass();
        long jG = g(eazVar);
        r(eazVar);
        long jG2 = g(eazVar);
        p(eazVar, "Cancel", eazVar.asSpanRoot(), "(Default) ".concat(b(jG2, jG)));
        q(eazVar, jG2);
        this.e.remove(eazVar);
        this.f.remove(eazVar);
    }

    @Override // defpackage.ofy
    public final void m(dvp dvpVar, eaz eazVar) {
        dvpVar.getClass();
        eazVar.getClass();
        p(eazVar, "Put attribute", eazVar.asSpanRoot(), String.valueOf(dvpVar));
    }

    @Override // defpackage.ofy
    public final vfy o() {
        return this.g;
    }

    public final void p(eaz eazVar, String str, ruw ruwVar, String str2) {
        CharSequence charSequenceSubSequence;
        String strConcat = str.concat(": ");
        if (8 <= strConcat.length()) {
            charSequenceSubSequence = strConcat.subSequence(0, strConcat.length());
        } else {
            StringBuilder sb = new StringBuilder(8);
            sb.append((CharSequence) strConcat);
            int length = 8 - strConcat.length();
            int i = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            charSequenceSubSequence = sb;
        }
        String strM = d6e.m(charSequenceSubSequence.toString(), str2);
        eazVar.getClass();
        ruwVar.getClass();
        eazVar.getClass();
        ruwVar.getClass();
        anc ancVar = this.b;
        tfj tfjVar = (tfj) ancVar.c;
        qfj qfjVar = (qfj) ancVar.d;
        String name = this.c.getName();
        if (!this.d) {
            name = "NoFile-".concat(name);
        }
        String str3 = name;
        StringBuilder sb2 = new StringBuilder("(");
        if (eazVar.getInstance() != 0) {
            sb2.append(eazVar.getInstance());
            sb2.append("-");
        }
        sb2.append(ruwVar.a());
        sb2.append(") ");
        sb2.append(strM);
        Unit unit = Unit.a;
        tfj.j(tfjVar, qfjVar, str3, sb2.toString(), null, null, null, 56);
    }

    public final void q(eaz eazVar, long j) {
        wu9 wu9VarMo13getExpectedDurationFghU774 = eazVar.mo13getExpectedDurationFghU774();
        if (wu9VarMo13getExpectedDurationFghU774 != null) {
            long jF = wu9.f(wu9VarMo13getExpectedDurationFghU774.b);
            if (jF < j) {
                tfj tfjVar = (tfj) this.b.c;
                String name = this.c.getName();
                Unit unit = Unit.a;
                tfj.h(tfjVar, name, "Trace (" + eazVar.getId() + ") took longer than expected: \nactual: " + j + " ms\nexpected: " + jF + " ms\ndiff: " + (j - jF) + " ms", null, null, null, 28);
            }
        }
    }

    public final void r(eaz eazVar) {
        Long l = (Long) this.e.get(eazVar);
        if (l != null) {
            this.f.put(eazVar, Long.valueOf(System.currentTimeMillis() - l.longValue()));
        }
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
    }
}
