package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q7 extends o7 {
    public static q7 d;
    public static final fat e = fat.Rtl;
    public static final fat f = fat.Ltr;
    public eny c;

    public final int E(int i, fat fatVar) {
        eny enyVar = this.c;
        if (enyVar == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        int iH = enyVar.h(i);
        eny enyVar2 = this.c;
        if (enyVar2 == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        fat fatVarI = enyVar2.i(iH);
        eny enyVar3 = this.c;
        if (fatVar != fatVarI) {
            if (enyVar3 != null) {
                return enyVar3.h(i);
            }
            Intrinsics.l("layoutResult");
            throw null;
        }
        if (enyVar3 != null) {
            return enyVar3.b.c(i, false) - 1;
        }
        Intrinsics.l("layoutResult");
        throw null;
    }

    public final void F(String str, eny enyVar) {
        this.a = str;
        this.c = enyVar;
    }

    @Override // defpackage.o7
    public final int[] e(int i) {
        int iD;
        if (o().length() > 0 && i < o().length()) {
            eny enyVar = this.c;
            fat fatVar = e;
            if (i < 0) {
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                iD = enyVar.b.d(0);
            } else {
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD2 = enyVar.b.d(i);
                iD = E(iD2, fatVar) == i ? iD2 : iD2 + 1;
            }
            eny enyVar2 = this.c;
            if (enyVar2 == null) {
                Intrinsics.l("layoutResult");
                throw null;
            }
            if (iD < enyVar2.b.f) {
                return j(E(iD, fatVar), E(iD, f) + 1);
            }
        }
        return null;
    }

    @Override // defpackage.o7
    public final int[] w(int i) {
        int iD;
        if (o().length() > 0 && i > 0) {
            int length = o().length();
            eny enyVar = this.c;
            fat fatVar = f;
            if (i > length) {
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                iD = enyVar.b.d(o().length());
            } else {
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD2 = enyVar.b.d(i);
                iD = E(iD2, fatVar) + 1 == i ? iD2 : iD2 - 1;
            }
            if (iD >= 0) {
                return j(E(iD, e), E(iD, fatVar) + 1);
            }
        }
        return null;
    }
}
