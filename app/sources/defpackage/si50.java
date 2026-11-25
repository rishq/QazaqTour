package defpackage;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzeed;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class si50 implements ng50 {
    public final /* synthetic */ byte a;
    public final pp40 b;
    public final wr50 c;
    public final Object d;
    public final Object e;

    public /* synthetic */ si50(wr50 wr50Var, pp40 pp40Var, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = wr50Var;
        this.b = pp40Var;
        this.e = obj2;
        this.d = obj;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        qg50 qg50VarA;
        switch (this.a) {
            case 0:
                Iterator it = fp50Var.t.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            qg50VarA = ((pg50) this.d).a((String) it.next(), fp50Var.v);
                        } catch (zzfaw unused) {
                        }
                    } else {
                        qg50VarA = null;
                    }
                }
                if (qg50VarA == null) {
                    return ha50.d(new zzeed(3, "Unable to instantiate mediation adapter class."));
                }
                sp40 sp40Var = new sp40();
                qg50VarA.c.d2(new wgw(qg50VarA, sp40Var));
                if (fp50Var.M) {
                    Bundle bundle = ((dq50) zp50Var.a.c).d.n;
                    Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
                    }
                    bundle2.putBoolean("render_test_ad_label", true);
                }
                wr50 wr50Var = this.c;
                ur50 ur50Var = ur50.ADAPTER_LOAD_AD_SYN;
                ri50 ri50Var = new ri50(this, zp50Var, fp50Var, qg50VarA);
                sb60 sb60Var = new sb60(wr50Var, ur50Var, (String) null, wr50.d, Collections.EMPTY_LIST, this.b.b(new im50(ri50Var, (byte) 8)));
                sb60 sb60VarA = wr50Var.a(sb60Var.C(), ur50.ADAPTER_LOAD_AD_ACK);
                li40 li40Var = new li40(sp40Var, (byte) 1);
                pp40 pp40Var = qp40.g;
                lpi lpiVar = (lpi) sb60VarA.g;
                wr50 wr50Var2 = (wr50) sb60VarA.h;
                sb60 sb60Var2 = new sb60(wr50Var2, sb60VarA.d, (String) null, (lpi) sb60VarA.e, (List) sb60VarA.f, ha50.h(lpiVar, li40Var, pp40Var));
                return wr50Var2.a(sb60Var2.C(), ur50.ADAPTER_WRAP_ADAPTER).F(new ri50(this, zp50Var, fp50Var, qg50VarA)).C();
            default:
                sp40 sp40Var2 = new sp40();
                zi50 zi50Var = new zi50();
                f2w f2wVar = new f2w((byte) 18, (Object) this, (Object) sp40Var2, (Object) zp50Var, (Object) fp50Var, (Object) zi50Var, false);
                synchronized (zi50Var) {
                    zi50Var.b = f2wVar;
                }
                ip50 ip50Var = fp50Var.s;
                db40 db40Var = new db40(zi50Var, ip50Var.b, ip50Var.a);
                ur50 ur50Var2 = ur50.CUSTOM_RENDER_SYN;
                g620 g620Var = new g620(this, db40Var, (byte) 23);
                wr50 wr50Var3 = this.c;
                sb60 sb60Var3 = new sb60(wr50Var3, ur50Var2, (String) null, wr50.d, Collections.EMPTY_LIST, this.b.b(new im50(g620Var, (byte) 8)));
                sb60 sb60VarA2 = wr50Var3.a(sb60Var3.C(), ur50.CUSTOM_RENDER_ACK);
                li40 li40Var2 = new li40(sp40Var2, (byte) 1);
                pp40 pp40Var2 = qp40.g;
                return new sb60((wr50) sb60VarA2.h, sb60VarA2.d, (String) null, (lpi) sb60VarA2.e, (List) sb60VarA2.f, ha50.h((lpi) sb60VarA2.g, li40Var2, pp40Var2)).C();
        }
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        ip50 ip50Var;
        switch (this.a) {
            case 0:
                return !fp50Var.t.isEmpty();
            default:
                return (((eb40) this.d) == null || (ip50Var = fp50Var.s) == null || ip50Var.a == null) ? false : true;
        }
    }
}
