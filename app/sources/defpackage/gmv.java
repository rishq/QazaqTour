package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gmv implements emv, wu3 {
    public final String a;
    public final al6 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final emv[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final emv[] k;
    public final v2y l;

    public gmv(String str, al6 al6Var, int i, List list, rn4 rn4Var) {
        list.getClass();
        this.a = str;
        this.b = al6Var;
        this.c = i;
        this.d = rn4Var.b;
        ArrayList arrayList = rn4Var.c;
        this.e = CollectionsKt.K0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f = strArr;
        this.g = yg8.q(rn4Var.e);
        this.h = (List[]) rn4Var.f.toArray(new List[0]);
        this.i = CollectionsKt.H0(rn4Var.g);
        u52 u52VarC0 = w52.c0(strArr);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, u52VarC0));
        Iterator it = u52VarC0.iterator();
        while (true) {
            s3 s3Var = (s3) it;
            if (!((Iterator) s3Var.d).hasNext()) {
                this.j = sjk.l(arrayList2);
                this.k = yg8.q(list);
                this.l = myh.b(new de1(this, (byte) 24));
                return;
            }
            IndexedValue indexedValue = (IndexedValue) s3Var.next();
            arrayList2.add(new Pair(indexedValue.b, Integer.valueOf(indexedValue.a)));
        }
    }

    @Override // defpackage.wu3
    public final Set a() {
        return this.e;
    }

    @Override // defpackage.emv
    public final al6 b() {
        return this.b;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.emv
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gmv) {
            emv emvVar = (emv) obj;
            if (this.a.equals(emvVar.i()) && Arrays.equals(this.k, ((gmv) obj).k)) {
                int iE = emvVar.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        emv[] emvVarArr = this.g;
                        if (Intrinsics.f(emvVarArr[i2].i(), emvVar.h(i2).i()) && Intrinsics.f(emvVarArr[i2].b(), emvVar.h(i2).b())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.f[i];
    }

    @Override // defpackage.emv
    public final List g(int i) {
        return this.h[i];
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        return this.d;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        return this.g[i];
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.emv
    public final String i() {
        return this.a;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        return this.i[i];
    }

    public final String toString() {
        return bb20.L0(this);
    }
}
