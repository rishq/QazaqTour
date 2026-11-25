package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ecr implements t17 {
    public final ArrayList a;

    public ecr(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new dcr(jSONObjectOptJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // defpackage.t17
    public boolean a(u17 u17Var, long j) {
        boolean z;
        long j2 = u17Var.b;
        ln1.w(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = u17Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((u17) arrayList.get(size)).b) {
                arrayList.add(size + 1, u17Var);
                return z;
            }
            if (((u17) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, u17Var);
        return z;
    }

    @Override // defpackage.t17
    public sfg b(long j) {
        int iF = f(j);
        if (iF == 0) {
            ofg ofgVar = sfg.c;
            return cqs.f;
        }
        u17 u17Var = (u17) this.a.get(iF - 1);
        long j2 = u17Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return u17Var.a;
        }
        ofg ofgVar2 = sfg.c;
        return cqs.f;
    }

    @Override // defpackage.t17
    public long c(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((u17) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((u17) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                u17 u17Var = (u17) arrayList.get(i - 1);
                long j3 = u17Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? u17Var.b : j3;
            }
        }
        u17 u17Var2 = (u17) si3.C(arrayList);
        long j4 = u17Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? u17Var2.b : j4;
    }

    @Override // defpackage.t17
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.t17
    public long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((u17) arrayList.get(0)).b) {
            return ((u17) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((u17) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((u17) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((u17) si3.C(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    @Override // defpackage.t17
    public void e(long j) {
        int iF = f(j);
        if (iF == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((u17) arrayList.get(iF - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iF--;
        }
        arrayList.subList(0, iF).clear();
    }

    public int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((u17) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public ecr() {
        this.a = new ArrayList();
    }
}
