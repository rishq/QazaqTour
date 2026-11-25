package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import coil.memory.MemoryCache$Key;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pcg {
    public final Context a;
    public gq8 b;
    public Object c;
    public zdy d;
    public qcg e;
    public MemoryCache$Key f;
    public String g;
    public cyq h;
    public List i;
    public dp00 j;
    public final lb1 k;
    public final LinkedHashMap l;
    public Boolean m;
    public eu3 n;
    public eu3 o;
    public pnj p;
    public Integer q;
    public Integer r;
    public Integer s;
    public rhw t;
    public xtu u;
    public m7i v;
    public rhw w;
    public xtu x;

    public pcg(rcg rcgVar, Context context) {
        this.a = context;
        this.b = rcgVar.D;
        this.c = rcgVar.b;
        this.d = rcgVar.c;
        this.e = rcgVar.d;
        this.f = rcgVar.e;
        this.g = rcgVar.f;
        jt8 jt8Var = rcgVar.C;
        this.h = jt8Var.d;
        this.i = rcgVar.i;
        this.j = jt8Var.c;
        this.k = rcgVar.k.l();
        this.l = sjk.n(rcgVar.l.a);
        this.m = jt8Var.e;
        this.n = jt8Var.f;
        this.o = jt8Var.g;
        this.p = new pnj(rcgVar.y);
        this.q = rcgVar.z;
        this.r = rcgVar.A;
        this.s = rcgVar.B;
        this.t = jt8Var.a;
        this.u = jt8Var.b;
        if (rcgVar.a == context) {
            this.v = rcgVar.v;
            this.w = rcgVar.w;
            this.x = rcgVar.x;
        } else {
            this.v = null;
            this.w = null;
            this.x = null;
        }
    }

    public final rcg a() {
        rhw rhwVar;
        View viewA;
        Object obj = this.c;
        if (obj == null) {
            obj = ofj.u;
        }
        Object obj2 = obj;
        zdy zdyVar = this.d;
        qcg qcgVar = this.e;
        MemoryCache$Key memoryCache$Key = this.f;
        String str = this.g;
        gq8 gq8Var = this.b;
        Bitmap.Config config = gq8Var.g;
        cyq cyqVar = this.h;
        if (cyqVar == null) {
            cyqVar = gq8Var.f;
        }
        cyq cyqVar2 = cyqVar;
        List list = this.i;
        dp00 dp00Var = this.j;
        if (dp00Var == null) {
            dp00Var = gq8Var.e;
        }
        dp00 dp00Var2 = dp00Var;
        lb1 lb1Var = this.k;
        vkf vkfVarK = lb1Var != null ? lb1Var.k() : null;
        if (vkfVarK == null) {
            vkfVarK = i.c;
        } else {
            Bitmap.Config[] configArr = i.a;
        }
        vkf vkfVar = vkfVarK;
        LinkedHashMap linkedHashMap = this.l;
        f9y f9yVar = linkedHashMap != null ? new f9y(cn3.v0(linkedHashMap)) : null;
        if (f9yVar == null) {
            f9yVar = f9y.b;
        }
        f9y f9yVar2 = f9yVar;
        Boolean bool = this.m;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.b.h;
        gq8 gq8Var2 = this.b;
        boolean z = gq8Var2.i;
        eu3 eu3Var = this.n;
        if (eu3Var == null) {
            eu3Var = gq8Var2.m;
        }
        eu3 eu3Var2 = eu3Var;
        eu3 eu3Var3 = this.o;
        if (eu3Var3 == null) {
            eu3Var3 = gq8Var2.n;
        }
        eu3 eu3Var4 = eu3Var3;
        eu3 eu3Var5 = gq8Var2.o;
        io6 io6Var = gq8Var2.a;
        io6 io6Var2 = gq8Var2.b;
        io6 io6Var3 = gq8Var2.c;
        io6 io6Var4 = gq8Var2.d;
        m7i lifecycle = this.v;
        Context context = this.a;
        if (lifecycle == null) {
            Object baseContext = context;
            while (true) {
                if (baseContext instanceof l8i) {
                    lifecycle = ((l8i) baseContext).getLifecycle();
                    break;
                }
                if (!(baseContext instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = u0f.b;
            }
        }
        rhw rhwVar2 = this.t;
        m7i m7iVar = lifecycle;
        if (rhwVar2 == null) {
            rhw aj9Var = this.w;
            if (aj9Var == null) {
                aj9Var = new aj9(context);
            }
            rhwVar = aj9Var;
        } else {
            rhwVar = rhwVar2;
        }
        xtu xtuVar = this.u;
        if (xtuVar == null && (xtuVar = this.x) == null) {
            um20 um20Var = rhwVar2 instanceof um20 ? (um20) rhwVar2 : null;
            if (um20Var == null || (viewA = ((g2s) um20Var).a()) == null) {
                viewA = null;
            }
            if (viewA instanceof ImageView) {
                Bitmap.Config[] configArr2 = i.a;
                ImageView.ScaleType scaleType = ((ImageView) viewA).getScaleType();
                int i = scaleType == null ? -1 : h.a[scaleType.ordinal()];
                xtuVar = (i == 1 || i == 2 || i == 3 || i == 4) ? xtu.FIT : xtu.FILL;
            } else {
                xtuVar = xtu.FIT;
            }
        }
        pnj pnjVar = this.p;
        xtu xtuVar2 = xtuVar;
        l3p l3pVar = pnjVar != null ? new l3p(cn3.v0(pnjVar.a)) : null;
        if (l3pVar == null) {
            l3pVar = l3p.c;
        }
        return new rcg(context, obj2, zdyVar, qcgVar, memoryCache$Key, str, config, cyqVar2, list, dp00Var2, vkfVar, f9yVar2, zBooleanValue, z, eu3Var2, eu3Var4, eu3Var5, io6Var, io6Var2, io6Var3, io6Var4, m7iVar, rhwVar, xtuVar2, l3pVar, this.q, this.r, this.s, new jt8(this.t, this.u, this.j, this.h, this.m, this.n, this.o), this.b);
    }

    public final void b(boolean z) {
        int i = z ? 100 : 0;
        this.j = i > 0 ? new lz6(i) : dp00.a;
    }

    public final void c(int i) {
        this.s = Integer.valueOf(i);
    }

    public final void d(String str) {
        this.f = str != null ? new MemoryCache$Key(str) : null;
    }

    public final void e(int i, int i2) {
        this.t = aij.s(new dhw(new cg9(i), new cg9(i2)));
        this.v = null;
        this.w = null;
        this.x = null;
    }

    public pcg(Context context) {
        this.a = context;
        this.b = g.a;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = y9a.b;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
    }
}
