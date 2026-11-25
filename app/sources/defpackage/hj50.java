package defpackage;

import android.content.Context;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hj50 extends zk40 {
    public final Context b;
    public final av40 c;
    public final cq50 d;
    public final ov9 e;
    public eg40 f;

    public hj50(av40 av40Var, Context context, String str) {
        cq50 cq50Var = new cq50();
        this.d = cq50Var;
        this.e = new ov9();
        this.c = av40Var;
        cq50Var.c = str;
        this.b = context;
    }

    @Override // defpackage.ul40
    public final void D2(wd40 wd40Var) {
        this.e.c = wd40Var;
    }

    @Override // defpackage.ul40
    public final void N3(ge40 ge40Var, zzr zzrVar) {
        this.e.f = ge40Var;
        this.d.b = zzrVar;
    }

    @Override // defpackage.ul40
    public final void P1(xd40 xd40Var) {
        this.e.b = xd40Var;
    }

    @Override // defpackage.ul40
    public final void P3(PublisherAdViewOptions publisherAdViewOptions) {
        cq50 cq50Var = this.d;
        cq50Var.k = publisherAdViewOptions;
        if (publisherAdViewOptions != null) {
            cq50Var.e = publisherAdViewOptions.b;
            cq50Var.l = publisherAdViewOptions.c;
        }
    }

    @Override // defpackage.ul40
    public final void R3(AdManagerAdViewOptions adManagerAdViewOptions) {
        cq50 cq50Var = this.d;
        cq50Var.j = adManagerAdViewOptions;
        if (adManagerAdViewOptions != null) {
            cq50Var.e = adManagerAdViewOptions.b;
        }
    }

    @Override // defpackage.ul40
    public final void S3(ie40 ie40Var) {
        this.e.d = ie40Var;
    }

    @Override // defpackage.ul40
    public final void V0(eg40 eg40Var) {
        this.f = eg40Var;
    }

    @Override // defpackage.ul40
    public final ak40 c() {
        ov9 ov9Var = this.e;
        ov9Var.getClass();
        h650 h650Var = new h650(ov9Var);
        ArrayList arrayList = new ArrayList();
        if (h650Var.c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (h650Var.a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (h650Var.b != null) {
            arrayList.add(Integer.toString(2));
        }
        obw obwVar = h650Var.f;
        if (!obwVar.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (h650Var.e != null) {
            arrayList.add(Integer.toString(7));
        }
        cq50 cq50Var = this.d;
        cq50Var.f = arrayList;
        ArrayList arrayList2 = new ArrayList(obwVar.d);
        for (int i = 0; i < obwVar.d; i++) {
            arrayList2.add((String) obwVar.h(i));
        }
        cq50Var.g = arrayList2;
        if (cq50Var.b == null) {
            cq50Var.b = zzr.e0();
        }
        return new ij50(this.b, this.c, this.d, h650Var, this.f);
    }

    @Override // defpackage.ul40
    public final void h1(String str, ee40 ee40Var, ce40 ce40Var) {
        ov9 ov9Var = this.e;
        ((obw) ov9Var.h).put(str, ee40Var);
        if (ce40Var != null) {
            ((obw) ov9Var.e).put(str, ce40Var);
        }
    }

    @Override // defpackage.ul40
    public final void m2(zzben zzbenVar) {
        this.d.h = zzbenVar;
    }

    @Override // defpackage.ul40
    public final void w1(ah40 ah40Var) {
        this.e.g = ah40Var;
    }

    @Override // defpackage.ul40
    public final void w3(vy40 vy40Var) {
        this.d.u = vy40Var;
    }

    @Override // defpackage.ul40
    public final void z0(zzbky zzbkyVar) {
        cq50 cq50Var = this.d;
        cq50Var.n = zzbkyVar;
        cq50Var.d = new zzfx(false, true, false);
    }
}
