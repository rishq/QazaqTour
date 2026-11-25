package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r7 extends o7 {
    public static r7 e;
    public static final fat f = fat.Rtl;
    public static final fat g = fat.Ltr;
    public eny c;
    public civ d;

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

    public final void F(String str, eny enyVar, civ civVar) {
        this.a = str;
        this.c = enyVar;
        this.d = civVar;
    }

    @Override // defpackage.o7
    public final int[] e(int i) {
        int iE;
        if (o().length() > 0 && i < o().length()) {
            try {
                civ civVar = this.d;
                if (civVar == null) {
                    Intrinsics.l("node");
                    throw null;
                }
                zis zisVarG = civVar.g();
                int iRound = Math.round(zisVarG.d - zisVarG.b);
                if (i <= 0) {
                    i = 0;
                }
                eny enyVar = this.c;
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD = enyVar.b.d(i);
                eny enyVar2 = this.c;
                if (enyVar2 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                float f2 = enyVar2.b.f(iD) + iRound;
                eny enyVar3 = this.c;
                if (enyVar3 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                tel telVar = enyVar3.b;
                float f3 = telVar.f(telVar.f - 1);
                eny enyVar4 = this.c;
                if (f2 < f3) {
                    if (enyVar4 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = enyVar4.b.e(f2);
                } else {
                    if (enyVar4 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = enyVar4.b.f;
                }
                return j(i, E(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.o7
    public final int[] w(int i) {
        int iE;
        if (o().length() > 0 && i > 0) {
            try {
                civ civVar = this.d;
                if (civVar == null) {
                    Intrinsics.l("node");
                    throw null;
                }
                zis zisVarG = civVar.g();
                int iRound = Math.round(zisVarG.d - zisVarG.b);
                int length = o().length();
                if (length <= i) {
                    i = length;
                }
                eny enyVar = this.c;
                if (enyVar == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD = enyVar.b.d(i);
                eny enyVar2 = this.c;
                if (enyVar2 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                float f2 = enyVar2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    eny enyVar3 = this.c;
                    if (enyVar3 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = enyVar3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == o().length() && iE < iD) {
                    iE++;
                }
                return j(E(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }
}
