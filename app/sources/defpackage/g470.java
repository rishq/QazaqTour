package defpackage;

import android.os.Build;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g470 {
    public static final g470 A = new g470();
    public final igu a;
    public final r760 b;
    public final m170 c;
    public final u4u d;
    public final o570 e;
    public final wgw f;
    public final lp40 g;
    public final kr30 h;
    public final sb60 i;
    public final edj j;
    public final kdw k;
    public final gb40 l;
    public final ay3 m;
    public final gfz n;
    public final kdw o;
    public final euw p;
    public final d9b q;
    public final uc50 r;
    public final ypu s;
    public final usu t;
    public final wrp u;
    public final u4u v;
    public final qo40 w;
    public final mq20 x;
    public final joa y;
    public final w5u z;

    public g470() {
        igu iguVar = new igu((byte) 11);
        r760 r760Var = new r760((byte) 10);
        m170 m170Var = new m170();
        u4u u4uVar = new u4u((byte) 18);
        o570 g670Var = Build.VERSION.SDK_INT >= 30 ? new g670() : new o570();
        wgw wgwVar = new wgw(HttpConstants.CR);
        lp40 lp40Var = new lp40();
        kr30 kr30Var = new kr30();
        kr30Var.a = false;
        kr30Var.b = 1.0f;
        sb60 sb60Var = new sb60((byte) 19);
        edj edjVar = new edj();
        edjVar.b = 0L;
        kdw kdwVar = new kdw((byte) 12);
        gb40 gb40Var = new gb40();
        ay3 ay3Var = new ay3((byte) 2);
        gfz gfzVar = new gfz();
        kdw kdwVar2 = new kdw((byte) 15);
        euw euwVar = new euw((byte) 29);
        d9b d9bVar = new d9b();
        d9bVar.e = null;
        d9bVar.b = false;
        d9bVar.c = null;
        d9bVar.f = null;
        d9bVar.d = null;
        uc50 uc50Var = new uc50();
        ypu ypuVar = new ypu((byte) 11);
        usu usuVar = new usu((byte) 14);
        wrp wrpVar = new wrp((byte) 1);
        u4u u4uVar2 = new u4u((byte) 26);
        qo40 qo40Var = new qo40();
        mq20 mq20Var = new mq20();
        joa joaVar = new joa();
        w5u w5uVar = new w5u((byte) 17);
        this.a = iguVar;
        this.b = r760Var;
        this.c = m170Var;
        this.d = u4uVar;
        this.e = g670Var;
        this.f = wgwVar;
        this.g = lp40Var;
        this.h = kr30Var;
        this.i = sb60Var;
        this.j = edjVar;
        this.k = kdwVar;
        this.l = gb40Var;
        this.m = ay3Var;
        this.n = gfzVar;
        this.o = kdwVar2;
        this.p = euwVar;
        this.r = uc50Var;
        this.q = d9bVar;
        this.s = ypuVar;
        this.t = usuVar;
        this.u = wrpVar;
        this.v = u4uVar2;
        this.w = qo40Var;
        this.x = mq20Var;
        this.y = joaVar;
        this.z = w5uVar;
    }

    public static euw a() {
        return A.p;
    }

    public static qo40 b() {
        return A.w;
    }

    public static lp40 c() {
        return A.g;
    }

    public static void d() {
        m170 m170Var = A.c;
    }

    public static szi e() {
        return A.e;
    }
}
