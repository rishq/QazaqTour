package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yc1 implements mok {
    public final pd1 a;
    public boolean b;

    public yc1(pd1 pd1Var) {
        this.a = pd1Var;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iM = ((znk) list.get(0)).M(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iM2 = ((znk) list.get(i2)).M(i);
                if (iM2 > iM) {
                    iM = iM2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iM;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            jdq jdqVarS = ((znk) list.get(i)).S(j);
            iMax = Math.max(iMax, jdqVarS.b);
            iMax2 = Math.max(iMax2, jdqVarS.c);
            arrayList.add(jdqVarS);
        }
        boolean zH = ookVar.H();
        pd1 pd1Var = this.a;
        if (zH) {
            this.b = true;
            ((nqw) pd1Var.b).setValue(new uug((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            ((nqw) pd1Var.b).setValue(new uug((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return ook.w0(ookVar, iMax, iMax2, new y31(arrayList, (byte) 2));
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iG = ((znk) list.get(0)).G(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iG2 = ((znk) list.get(i2)).G(i);
                if (iG2 > iG) {
                    iG = iG2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iG;
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iC = ((znk) list.get(0)).c(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iC2 = ((znk) list.get(i2)).c(i);
                if (iC2 > iC) {
                    iC = iC2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iC;
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iB = ((znk) list.get(0)).B(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iB2 = ((znk) list.get(i2)).B(i);
                if (iB2 > iB) {
                    iB = iB2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iB;
    }
}
