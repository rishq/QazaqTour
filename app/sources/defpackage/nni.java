package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nni implements lni {
    public final jpi a;
    public final v78 b;
    public final k8r c;

    public nni(jpi jpiVar, v78 v78Var, k8r k8rVar) {
        jpiVar.getClass();
        v78Var.getClass();
        k8rVar.getClass();
        this.a = jpiVar;
        this.b = v78Var;
        this.c = k8rVar;
    }

    public final void a(long j) {
        v78 v78Var = this.b;
        fy10 fy10VarC = v78Var.m.c(j, 1000L);
        fy10 fy10VarC2 = v78Var.m.c(j, 1001L);
        fy10 fy10VarC3 = v78Var.m.c(j, 1003L);
        if (fy10VarC == null) {
            y.e("UserListUtil", "   saved does not exist, creating");
            try {
                v78Var.d(j, 1000L);
            } catch (Exception e) {
                y.b("UserListUtil", "saved list creation: ", e);
            }
        }
        if (fy10VarC2 == null) {
            y.e("UserListUtil", "   comp does not exist, creating");
            try {
                v78Var.d(j, 1001L);
            } catch (Exception e2) {
                y.b("UserListUtil", "completed list creation: ", e2);
            }
        }
        if (fy10VarC3 == null) {
            y.e("UserListUtil", "   verified completed does not exist, creating");
            try {
                v78Var.d(j, 1003L);
            } catch (Exception e3) {
                y.b("UserListUtil", "verified completed list creation: ", e3);
            }
        }
    }

    public final ne5 b(long j) {
        jpi jpiVar = this.a;
        jpiVar.getClass();
        return new de5(new toi(jpiVar, j, (byte) 11), (byte) 1).k(jpiVar.z);
    }

    public final vf3 c(long j) {
        jpi jpiVar = this.a;
        jpiVar.getClass();
        return new vf3(new toi(jpiVar, j, (byte) 5), (byte) 2);
    }

    public final void d() {
        this.a.W();
    }

    public final String e(fy10 fy10Var) {
        if (fy10Var.getPrivacyLevel() == null || Intrinsics.f(fy10Var.getPrivacyLevel(), a.d.INSTANCE)) {
            a aVar = ((s7r) gn1.U(h.b, new mni(this, fy10Var, null))).a;
            aVar.getClass();
            return l7r.a(aVar);
        }
        a privacyLevel = fy10Var.getPrivacyLevel();
        if (privacyLevel != null) {
            return l7r.a(privacyLevel);
        }
        return null;
    }
}
