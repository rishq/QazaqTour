package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e91 {
    public final /* synthetic */ byte a;
    public final va0 b;
    public final l91 c;
    public final k930 d;
    public final l91 e;
    public final ArrayList f;

    public e91(va0 va0Var, jt5 jt5Var, byte b) {
        this.a = b;
        jt5Var.getClass();
        switch (b) {
            case 1:
                this.b = va0Var;
                ArrayList arrayList = new ArrayList();
                this.f = arrayList;
                StringBuilder sb = new StringBuilder("amplitude-android-");
                String str = jt5Var.e;
                sb.append(str);
                this.c = a(jt5Var, "amplitude-disk-queue", sb.toString());
                this.e = a(jt5Var, "amplitude-identify-intercept-disk-queue", "amplitude-identify-intercept-" + str);
                File dir = jt5Var.b.getDir("amplitude-kotlin-" + str, 0);
                String str2 = jt5Var.e;
                String str3 = jt5Var.a;
                ug5 ug5Var = jt5Var.n;
                zgj zgjVarT = jt5Var.g.t(va0Var);
                String strL = rr4.l("amplitude-identity-", str);
                dir.getClass();
                nag nagVar = new nag(str2, str3, ug5Var, dir, strL, zgjVarT);
                arrayList.add(dir);
                this.d = new k930(nagVar);
                break;
            default:
                this.b = va0Var;
                ArrayList arrayList2 = new ArrayList();
                this.f = arrayList2;
                String str4 = jt5Var.a;
                this.c = a(jt5Var, "amplitude-disk-queue", "amplitude-android-".concat(str4));
                this.e = a(jt5Var, "amplitude-identify-intercept-disk-queue", "amplitude-identify-intercept-".concat(str4));
                Context context = jt5Var.b;
                StringBuilder sb2 = new StringBuilder("amplitude-kotlin-");
                String str5 = jt5Var.e;
                sb2.append(str5);
                File dir2 = context.getDir(sb2.toString(), 0);
                String str6 = jt5Var.e;
                ug5 ug5Var2 = jt5Var.n;
                zgj zgjVarT2 = jt5Var.g.t(va0Var);
                String strL2 = rr4.l("amplitude-identity-", str5);
                dir2.getClass();
                nag nagVar2 = new nag(str6, str4, ug5Var2, dir2, strL2, zgjVarT2);
                arrayList2.add(dir2);
                this.d = new k930(nagVar2);
                break;
        }
    }

    public final l91 a(jt5 jt5Var, String str, String str2) {
        byte b = this.a;
        va0 va0Var = this.b;
        ArrayList arrayList = this.f;
        switch (b) {
            case 0:
                File dir = jt5Var.b.getDir(str, 0);
                dir.getClass();
                arrayList.add(dir);
                SharedPreferences sharedPreferences = jt5Var.b.getSharedPreferences(str2, 0);
                String str3 = jt5Var.a;
                zgj zgjVarT = jt5Var.g.t(va0Var);
                sharedPreferences.getClass();
                return new l91(str3, zgjVarT, sharedPreferences, dir, va0Var.m, new pe(this, (byte) 4));
            default:
                File dir2 = jt5Var.b.getDir(str, 0);
                dir2.getClass();
                arrayList.add(dir2);
                SharedPreferences sharedPreferences2 = jt5Var.b.getSharedPreferences(str2, 0);
                String str4 = jt5Var.e;
                zgj zgjVarT2 = jt5Var.g.t(va0Var);
                sharedPreferences2.getClass();
                return new l91(str4, zgjVarT2, sharedPreferences2, dir2, va0Var.m, new pe(this, (byte) 5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (r13.e(r0) == r14) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0142, code lost:
    
        if (r13.e(r0) == r14) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e91.b(yk6):java.lang.Object");
    }
}
