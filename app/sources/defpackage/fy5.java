package defpackage;

import android.net.Uri;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fy5 extends bl20 implements a6x {
    public final /* synthetic */ d0e c;
    public final /* synthetic */ b6x d;
    public final hy5 e;
    public final vx5 f;
    public final cdo g;
    public final zz5 h;
    public final ko40 i;
    public final o16 j;
    public final hm2 k;
    public final i710 l;
    public final e6x m;
    public final al5 n;
    public final ConnectionIntegrationsFragmentConfig o;

    public fy5(hy5 hy5Var, vx5 vx5Var, cdo cdoVar, zz5 zz5Var, ko40 ko40Var, o16 o16Var, s0o s0oVar, spu spuVar, hm2 hm2Var, i710 i710Var) {
        e6x e6xVar;
        Object value;
        gy5 gy5Var;
        ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig;
        cdoVar.getClass();
        zz5Var.getClass();
        b01 b01Var = zz5Var.c;
        o16Var.getClass();
        s0oVar.getClass();
        hm2Var.getClass();
        i710Var.getClass();
        this.c = new d0e(vx5Var);
        ux5 ux5Var = ux5.LOADING;
        gsv gsvVar = gsv.g;
        Continuation continuation = null;
        byte b = 0;
        b6x b6xVar = new b6x(new gy5(0, ux5Var, gsvVar, new ConnectionIntegrationsFragmentConfig.Contacts(we0.Connect, null)));
        this.d = b6xVar;
        this.e = hy5Var;
        this.f = vx5Var;
        this.g = cdoVar;
        this.h = zz5Var;
        this.i = ko40Var;
        this.j = o16Var;
        this.k = hm2Var;
        this.l = i710Var;
        this.m = al6.O(y9a.b);
        this.n = new al5();
        Object objH = spuVar.b.h("suggestions_config_key");
        if (objH == null) {
            k530.l("suggestions_config_key must not be null!");
            throw null;
        }
        ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig2 = (ConnectionIntegrationsFragmentConfig) objH;
        this.o = connectionIntegrationsFragmentConfig2;
        byte b2 = 1;
        uq50.O(new ced(oo3.U(cn1.i(s0oVar.d()), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.TRUE), new qx5(this, continuation, b2), (byte) 2), a930.G(this));
        while (true) {
            e6xVar = b6xVar.c;
            Object value2 = e6xVar.getValue();
            ((gy5) b6xVar.U4()).getClass();
            hy5 hy5Var2 = this.e;
            gy5 gy5Var2 = (gy5) this.d.d.b.getValue();
            ux5 ux5Var2 = ux5.LOADING;
            hy5Var2.getClass();
            gy5Var2.getClass();
            ux5Var2.getClass();
            gsv gsvVar2 = gsvVar;
            if (e6xVar.k(value2, gy5.c(gy5Var2, 0, ux5Var2, gsvVar2, null, 9))) {
                break;
            } else {
                gsvVar = gsvVar2;
            }
        }
        do {
            value = e6xVar.getValue();
            gy5 gy5Var3 = (gy5) b6xVar.U4();
            gy5Var3.getClass();
            hy5 hy5Var3 = this.e;
            gy5Var = (gy5) this.d.d.b.getValue();
            connectionIntegrationsFragmentConfig = gy5Var3.e;
            hy5Var3.getClass();
            gy5Var.getClass();
        } while (!e6xVar.k(value, gy5.c(gy5Var, 0, null, null, connectionIntegrationsFragmentConfig, 7)));
        boolean z = connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Contacts;
        if (z) {
            Uri uri = ((ConnectionIntegrationsFragmentConfig.Contacts) connectionIntegrationsFragmentConfig2).c;
            if (uri != null) {
                ln1.f0(a930.G(this), null, null, new ka4(this, uri, null), 3);
            } else {
                y.c("ConnectSuggestionsViewModel", "Contact picker uri must be supplied when retrieving contact suggestions!", true);
            }
        } else {
            if (!(connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
                k530.a();
                throw null;
            }
            String str = ((ConnectionIntegrationsFragmentConfig.Facebook) connectionIntegrationsFragmentConfig2).c;
            if (str != null) {
                ln1.f0(a930.G(this), null, null, new ia(this, str, continuation, (byte) 6), 3);
            } else {
                y.c("ConnectSuggestionsViewModel", "Facebook token must be supplied when retrieving facebook suggestions!", true);
            }
        }
        if (z) {
            b01Var.c("community_sync_facebook", new yz5(zz5Var, new b16(connectionIntegrationsFragmentConfig2.T0(), ((ConnectionIntegrationsFragmentConfig.Contacts) connectionIntegrationsFragmentConfig2).b), continuation, b2));
        } else if (connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Facebook) {
            b01Var.c("community_sync_facebook", new yz5(zz5Var, new b16(connectionIntegrationsFragmentConfig2.T0(), ((ConnectionIntegrationsFragmentConfig.Facebook) connectionIntegrationsFragmentConfig2).b), continuation, b));
        } else {
            k530.a();
            throw null;
        }
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.n.d();
    }

    public final void B6(ycd ycdVar, Function0 function0) {
        zks zksVar = new zks();
        zksVar.b = true;
        uq50.O(new xdd(new ced(ycdVar, new zx5((Object) this, (Object) zksVar, (Object) function0, (Continuation) null, (byte) 0), (byte) 2), new ay5(zksVar, function0, this, (Continuation) null), (byte) 1), a930.G(this));
    }

    public final void C6() {
        ln1.f0(a930.G(this), null, null, new dy5(this, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r7 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(android.net.Uri r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ey5
            if (r0 == 0) goto L13
            r0 = r9
            ey5 r0 = (defpackage.ey5) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ey5 r0 = new ey5
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L68
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L31:
            defpackage.hzg.W(r9)
            goto L4d
        L35:
            defpackage.hzg.W(r9)
            r0.j = r4
            ko40 r9 = r7.i
            java.lang.Object r2 = r9.d
            io6 r2 = (defpackage.io6) r2
            cbq r4 = new cbq
            r6 = 3
            r4.<init>(r9, r8, r5, r6)
            java.lang.Object r9 = defpackage.ln1.K0(r2, r4, r0)
            if (r9 != r1) goto L4d
            goto L67
        L4d:
            u96 r9 = (defpackage.u96) r9
            r0.j = r3
            o16 r7 = r7.j
            io6 r8 = r7.e
            le3 r2 = new le3
            r3 = 29
            r2.<init>(r7, r9, r5, r3)
            java.lang.Object r7 = defpackage.ln1.K0(r8, r2, r0)
            if (r7 != r1) goto L63
            goto L65
        L63:
            kotlin.Unit r7 = kotlin.Unit.a
        L65:
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            java.lang.String r7 = "ConnectSuggestionsViewModel"
            java.lang.String r8 = "Contacts uploaded successfully!"
            defpackage.y.a(r7, r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy5.D6(android.net.Uri, yk6):java.lang.Object");
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (gy5) this.d.U4();
    }
}
