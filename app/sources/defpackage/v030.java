package defpackage;

import android.os.Build;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.alltrails.greylock.infra.environment.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v030 {
    public final kfa a;
    public final yza b;
    public final s0o c;
    public final ene d;
    public final qvy e;
    public final s9 f;
    public final sr1 g;
    public final io6 h;
    public final tfj i;

    public v030(kfa kfaVar, yza yzaVar, s0o s0oVar, ene eneVar, qvy qvyVar, s9 s9Var, sr1 sr1Var, io6 io6Var, tfj tfjVar) {
        kfaVar.getClass();
        yzaVar.getClass();
        s0oVar.getClass();
        eneVar.getClass();
        s9Var.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        this.a = kfaVar;
        this.b = yzaVar;
        this.c = s0oVar;
        this.d = eneVar;
        this.e = qvyVar;
        this.f = s9Var;
        this.g = sr1Var;
        this.h = io6Var;
        this.i = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final d030 a(e030 e030Var) {
        String str;
        e030Var.getClass();
        ws10 ws10Var = this.f.a.k;
        ws10Var.getClass();
        String strA = ws10Var.a();
        a aVarC = ri1.a.c();
        if (Intrinsics.f(aVarC, NetworkEnvironment$AlphaAlltrails.INSTANCE) || Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
            str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
            str = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
        } else if (aVarC instanceof NetworkEnvironment$Other) {
            str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else {
            if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                k530.a();
                return null;
            }
            str = "";
        }
        boolean zB = k130.b("PAYMENT_REQUEST");
        nn3.Companion.getClass();
        a apiEnvironment = mn3.a().getApiEnvironment();
        String strB = apiEnvironment instanceof NetworkEnvironment$Production ? d6e.B("https://www.", ((NetworkEnvironment$Production) apiEnvironment).getWebsiteHost(), "/") : apiEnvironment.getWebsiteUrl();
        bqj bqjVar = new bqj();
        if (strA != null) {
        }
        bqjVar.put("x-at-client-id", str);
        bqj bqjVarB = bqjVar.b();
        vei veiVarB = kotlin.collections.a.b();
        if (strA != null) {
            veiVarB.add("access_token=" + strA + "; Path=/; Secure; HttpOnly; SameSite=Lax");
        }
        veiVarB.add("auth_client_id=" + str + "; Path=/; Secure; HttpOnly; SameSite=Lax");
        vei veiVarA = kotlin.collections.a.a(veiVarB);
        bqj bqjVar2 = new bqj();
        String strC = this.g.c();
        if (strC != null) {
        }
        bqjVar2.put("app_source", "android");
        bqjVar2.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        if (!zB) {
            bqjVar2.put("hideGooglePay", "true");
        }
        return new d030(e030Var, strB, bqjVar2.b(), bqjVarB, veiVarA, zB);
    }
}
