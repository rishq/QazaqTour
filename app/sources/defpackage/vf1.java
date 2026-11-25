package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vf1 implements CharSequence {
    public final List b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    static {
        fzq fzqVar = itu.a;
    }

    public vf1(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.b = list;
        this.c = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                uf1 uf1Var = (uf1) list.get(i);
                Object obj = uf1Var.a;
                if (obj instanceof nvw) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(uf1Var);
                } else if (obj instanceof n2p) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(uf1Var);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.d = arrayList;
        this.e = arrayList2;
        List listB0 = arrayList2 != null ? CollectionsKt.B0(arrayList2, new gp6((byte) 14)) : null;
        List list2 = listB0;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        igl iglVarC = iug.c(((uf1) CollectionsKt.U(listB0)).c);
        int size2 = listB0.size();
        for (int i2 = 1; i2 < size2; i2++) {
            uf1 uf1Var2 = (uf1) listB0.get(i2);
            while (iglVarC.b != 0) {
                int iF = iglVarC.f();
                int i3 = uf1Var2.b;
                int i4 = uf1Var2.c;
                if (i3 < iF) {
                    if (i4 > iF) {
                        hmg.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iF);
                        break;
                    }
                    break;
                }
                iglVarC.h(iglVarC.b - 1);
            }
            iglVarC.b(uf1Var2.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final List a(int i) {
        ?? arrayList;
        List list = this.b;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = list.get(i2);
                uf1 uf1Var = (uf1) obj;
                if ((uf1Var.a instanceof idi) && wf1.b(0, i, uf1Var.b, uf1Var.c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        arrayList.getClass();
        return arrayList;
    }

    public final List b(int i, int i2) {
        List arrayList;
        List list = this.b;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                uf1 uf1Var = (uf1) obj;
                if ((uf1Var.a instanceof aq10) && wf1.b(i, i2, uf1Var.b, uf1Var.c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        arrayList.getClass();
        return arrayList;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final vf1 subSequence(int i, int i2) {
        if (!(i <= i2)) {
            hmg.a("start (" + i + ") should be less or equal to end (" + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        String str = this.c;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        vf1 vf1Var = wf1.a;
        if (i > i2) {
            hmg.a("start (" + i + ") should be less than or equal to end (" + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        List list = this.b;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                uf1 uf1Var = (uf1) list.get(i3);
                int i4 = uf1Var.b;
                int i5 = uf1Var.c;
                if (wf1.b(i, i2, i4, i5)) {
                    arrayList2.add(new uf1(Math.max(i, uf1Var.b) - i, Math.min(i2, i5) - i, uf1Var.a, uf1Var.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new vf1(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.c.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vf1)) {
            return false;
        }
        vf1 vf1Var = (vf1) obj;
        return Intrinsics.f(this.c, vf1Var.c) && Intrinsics.f(this.b, vf1Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.c.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.c;
    }

    public vf1(String str) {
        this(str, y9a.b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vf1(String str, List list) {
        List list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
