package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hc1 implements mok {
    public final qc1 a;

    public hc1(qc1 qc1Var) {
        this.a = qc1Var;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((znk) list.get(0)).M(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((znk) list.get(i2)).M(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        jdq jdqVar;
        int i;
        jdq jdqVar2;
        int i2;
        int i3;
        int size = list.size();
        jdq[] jdqVarArr = new jdq[size];
        List list2 = list;
        int size2 = list2.size();
        long j2 = 0;
        int i4 = 0;
        while (true) {
            jdqVar = null;
            i = 1;
            if (i4 >= size2) {
                break;
            }
            znk znkVar = (znk) list.get(i4);
            Object objR = znkVar.r();
            jc1 jc1Var = objR instanceof jc1 ? (jc1) objR : null;
            if (jc1Var != null && ((Boolean) ((nqw) jc1Var.b).getValue()).booleanValue()) {
                jdq jdqVarS = znkVar.S(j);
                long j3 = (((long) jdqVarS.c) & 4294967295L) | (((long) jdqVarS.b) << 32);
                Unit unit = Unit.a;
                jdqVarArr[i4] = jdqVarS;
                j2 = j3;
            }
            i4++;
        }
        int size3 = list2.size();
        for (int i5 = 0; i5 < size3; i5++) {
            znk znkVar2 = (znk) list.get(i5);
            if (jdqVarArr[i5] == null) {
                jdqVarArr[i5] = znkVar2.S(j);
            }
        }
        if (ookVar.H()) {
            i2 = (int) (j2 >> 32);
        } else {
            if (size != 0) {
                jdqVar2 = jdqVarArr[0];
                int i6 = size - 1;
                if (i6 != 0) {
                    int i7 = jdqVar2 != null ? jdqVar2.b : 0;
                    if (1 <= i6) {
                        int i8 = 1;
                        while (true) {
                            jdq jdqVar3 = jdqVarArr[i8];
                            int i9 = jdqVar3 != null ? jdqVar3.b : 0;
                            if (i7 < i9) {
                                jdqVar2 = jdqVar3;
                                i7 = i9;
                            }
                            if (i8 == i6) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
            } else {
                jdqVar2 = null;
            }
            i2 = jdqVar2 != null ? jdqVar2.b : 0;
        }
        if (ookVar.H()) {
            i3 = (int) (j2 & 4294967295L);
        } else {
            if (size != 0) {
                jdqVar = jdqVarArr[0];
                int i10 = size - 1;
                if (i10 != 0) {
                    int i11 = jdqVar != null ? jdqVar.c : 0;
                    if (1 <= i10) {
                        while (true) {
                            jdq jdqVar4 = jdqVarArr[i];
                            int i12 = jdqVar4 != null ? jdqVar4.c : 0;
                            if (i11 < i12) {
                                jdqVar = jdqVar4;
                                i11 = i12;
                            }
                            if (i == i10) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            i3 = jdqVar != null ? jdqVar.c : 0;
        }
        if (!ookVar.H()) {
            ((nqw) this.a.d).setValue(new uug((((long) i2) << 32) | (((long) i3) & 4294967295L)));
        }
        return ook.w0(ookVar, i2, i3, new gc1(jdqVarArr, this, i2, i3));
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((znk) list.get(0)).G(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((znk) list.get(i2)).G(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((znk) list.get(0)).c(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((znk) list.get(i2)).c(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((znk) list.get(0)).B(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((znk) list.get(i2)).B(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
