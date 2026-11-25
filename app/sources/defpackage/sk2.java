package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sk2 implements nvg {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public sk2(vk2 vk2Var, ofy ofyVar) {
        vk2Var.getClass();
        ofyVar.getClass();
        this.b = vk2Var;
        this.c = ofyVar;
    }

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        n6t n6tVarB;
        byte b = this.a;
        Object obj = this.c;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ofy ofyVar = (ofy) obj;
                mvgVar.getClass();
                w1s w1sVar = (w1s) mvgVar;
                n6t n6tVar = w1sVar.e;
                String str = n6tVar.a.i;
                vk2 vk2Var = (vk2) this.b;
                pee peeVarA = vk2Var.a(str);
                String strB = peeVarA != null ? vk2Var.b(peeVarA) : null;
                if (peeVarA == null || strB == null) {
                    n6tVarB = null;
                } else {
                    tfj.i(ofyVar.a(), "AuthTokenFeaturePreviewsInterceptor", "Adding auth token for feature: " + peeVarA + " token: " + strB, null, 12);
                    m6t m6tVarB = n6tVar.b();
                    m6tVarB.a("X-AT-Feature-Entitlements-Token", strB);
                    n6tVarB = m6tVarB.b();
                }
                if (n6tVarB != null) {
                    n6tVar = n6tVarB;
                }
                kbt kbtVarB = w1sVar.b(n6tVar);
                if (n6tVarB != null && kbtVarB.e == 402) {
                    tfj.i(ofyVar.a(), "AuthTokenFeaturePreviewsInterceptor", "Feature requires payment received: " + peeVarA, null, 12);
                    if (peeVarA != null) {
                        ln1.f0(vk2Var.b, null, null, new yu1((Object) vk2Var, (Object) peeVarA, continuation, (byte) 25), 3);
                    }
                }
                return kbtVarB;
            default:
                mvgVar.getClass();
                m6t m6tVarB2 = ((w1s) mvgVar).e.b();
                m6tVarB2.a("X-AT-KEY", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                gn1.V(new yu1((Object) this, (Object) m6tVarB2, continuation, (byte) 27));
                return far.a((far) obj, mvgVar, m6tVarB2.b());
        }
    }

    public sk2(e3o e3oVar, ir1 ir1Var, far farVar) {
        ir1Var.getClass();
        this.b = ir1Var;
        this.c = farVar;
    }
}
