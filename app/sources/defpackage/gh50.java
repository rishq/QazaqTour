package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzeez;
import com.google.android.gms.internal.ads.zzfaw;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gh50 implements sg50 {
    public final /* synthetic */ byte a = 1;
    public final Context b;
    public final Object c;
    public Object d;
    public Object e;

    public gh50(Context context, VersionInfoParcel versionInfoParcel, iv40 iv40Var, pp40 pp40Var) {
        this.b = context;
        this.d = versionInfoParcel;
        this.c = iv40Var;
        this.e = pp40Var;
    }

    @Override // defpackage.sg50
    public final Object a(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) throws zzeez, zzfaw {
        View view;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (((Boolean) qb40.d.c.a(xa40.A7)).booleanValue() && fp50Var.g0) {
                    try {
                        view = (View) ngn.E3(((aj40) this.e).E3());
                        boolean zD = ((aj40) this.e).d();
                        if (view == null) {
                            throw new zzfaw(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                        }
                        if (zD) {
                            try {
                                view = (View) ha50.h(f660.c, new zt30(this, view, fp50Var, (byte) 6), qp40.f).get();
                            } catch (InterruptedException | ExecutionException e) {
                                throw new zzfaw(e);
                            }
                        }
                    } catch (RemoteException e2) {
                        throw new zzfaw(e2);
                    }
                    break;
                } else {
                    view = (View) this.d;
                }
                tnt tntVar = new tnt(zp50Var, fp50Var, qg50Var.a);
                gi40 gi40Var = new gi40(view, (gt40) null, new qvy((Object) qg50Var, (byte) 24), (gp50) fp50Var.u.get(0));
                fv40 fv40Var = (fv40) ((py40) obj);
                av40 av40Var = fv40Var.d;
                fv40 fv40Var2 = fv40Var.e;
                ev40 ev40Var = new ev40(av40Var, fv40Var2, tntVar, gi40Var);
                ((j450) ev40Var.x.g()).V1(view);
                ((jh50) qg50Var.c).c4(new qi50((w050) ev40Var.j.g(), (n450) ev40Var.p.g(), (f150) ev40Var.m.g(), (n150) ev40Var.i.g(), ev40Var.i(), (t250) fv40Var2.p0.g(), (y150) ev40Var.s.g(), (u450) ev40Var.t.g(), (p250) ev40Var.u.g(), (d150) ev40Var.v.g()));
                return ev40Var.h();
            case 1:
                hv40 hv40VarA = ((iv40) obj).a(new tnt(zp50Var, fp50Var, qg50Var.a), new m330(new ne20(this, qg50Var, (byte) 20), obj2, HttpConstants.CR));
                ((m150) hv40VarA.e.g()).O1(new tw40((oq50) qg50Var.b, (byte) 0), (pp40) this.e);
                ((jh50) qg50Var.c).c4(new ti50((w050) hv40VarA.l.g(), (n450) hv40VarA.o.g(), (f150) hv40VarA.h.g(), (n150) hv40VarA.k.g(), (p150) hv40VarA.p.g(), (t250) hv40VarA.d.i0.g(), (y150) hv40VarA.r.g(), (u450) hv40VarA.s.g(), (p250) hv40VarA.t.g(), (d150) hv40VarA.v.g()));
                return hv40VarA.h();
            default:
                if (!((dq50) zp50Var.a.c).g.contains(Integer.toString(6))) {
                    throw new zzeez(2, "Unified must be used for RTB.");
                }
                b650 b650VarN = b650.n((ej40) this.d);
                dq50 dq50Var = (dq50) zp50Var.a.c;
                byte b2 = 1;
                if (!dq50Var.g.contains(Integer.toString(b650VarN.g()))) {
                    throw new zzeez(1, "No corresponding native ad listener");
                }
                vu40 vu40Var = (vu40) obj;
                tnt tntVar2 = new tnt(zp50Var, fp50Var, qg50Var.a);
                vp40 vp40Var = new vp40((Object) b650VarN, (byte) 5);
                tnt tntVar3 = new tnt((cj40) null, (bj40) null, (ej40) this.d);
                av40 av40Var2 = vu40Var.b;
                vu40 vu40Var2 = vu40Var.c;
                lz40 lz40Var = new lz40(tntVar2, (byte) 0);
                rl60 rl60Var = vu40Var2.u;
                v540 v540Var = av40Var2.B0;
                rl60 rl60VarB = rl60.b(new bx40(rl60Var, lz40Var, b2));
                byte b3 = 4;
                rl60 rl60VarB2 = rl60.b(new b050(rl60VarB, b3));
                int i = xl60.c;
                ArrayList arrayList = new ArrayList(1);
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(vu40Var2.C);
                arrayList2.add(vu40Var2.D);
                arrayList.add(rl60VarB2);
                rl60 rl60VarB3 = rl60.b(new x050(new xl60(arrayList, arrayList2), (byte) 3));
                rl60 rl60VarB4 = rl60.b(b0f.l);
                rl60 rl60Var2 = av40Var2.c;
                rl60 rl60VarB5 = rl60.b(new kx40(rl60VarB4, rl60Var2, b3));
                lz40 lz40Var2 = new lz40(tntVar2, (byte) 3);
                lz40 lz40Var3 = new lz40(tntVar2, (byte) 2);
                iu40 iu40Var = av40Var2.g;
                rl60 rl60VarB6 = rl60.b(new ya50(iu40Var, (byte) 12));
                rl60 rl60VarB7 = rl60.b(iym.n);
                hu40 hu40Var = av40Var2.R;
                rl60 rl60Var3 = av40Var2.w0;
                rl60 rl60Var4 = av40Var2.d;
                rl60 rl60VarB8 = rl60.b(new gx40(iu40Var, av40Var2.c, rl60Var4, lz40Var2, lz40Var, vu40Var2.y, rl60.b(new zw40(av40Var2.G, av40Var2.F, lz40Var, lz40Var3, rl60.b(new zw40(iu40Var, hu40Var, rl60VarB6, rl60VarB7, rl60Var3, rl60Var4)), vu40Var2.e)), new i650((byte) 1), new v540((byte) 29), av40Var2.C, vu40Var2.z, vu40Var2.e, vu40Var2.H));
                ou40 ou40Var = new ou40(rl60VarB8, (byte) 23);
                b050 b050Var = new b050(rl60.b(new bx40(lz40Var, (wl60) av40Var2.P, (byte) 0)), (byte) 8);
                ArrayList arrayList3 = new ArrayList(4);
                ArrayList arrayList4 = new ArrayList(2);
                arrayList3.add(vu40Var2.E);
                arrayList4.add(vu40Var2.F);
                arrayList4.add(vu40Var2.G);
                arrayList3.add(rl60VarB5);
                arrayList3.add(ou40Var);
                arrayList3.add(b050Var);
                rl60 rl60VarB9 = rl60.b(new x050(new xl60(arrayList3, arrayList4), (byte) 4));
                rl60 rl60VarB10 = rl60.b(new da50(av40Var2.g, av40Var2.v0, av40Var2.x, lz40Var2, lz40Var, av40Var2.E, coj.i));
                rl60 rl60VarB11 = rl60.b(new b050(rl60VarB10, (byte) 2));
                rl60 rl60VarB12 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 3));
                rl60 rl60VarB13 = rl60.b(new b050(rl60.b(new iy40(av40Var2.r0, vu40Var2.d, (byte) 1)), (byte) 0));
                ou40 ou40Var2 = new ou40(rl60VarB8, (byte) 22);
                ArrayList arrayList5 = new ArrayList(5);
                ArrayList arrayList6 = new ArrayList(3);
                arrayList5.add(vu40Var2.I);
                arrayList5.add(vu40Var2.J);
                arrayList6.add(vu40Var2.K);
                arrayList6.add(vu40Var2.L);
                arrayList5.add(rl60VarB11);
                arrayList5.add(rl60VarB12);
                arrayList6.add(rl60VarB13);
                arrayList5.add(ou40Var2);
                rl60 rl60VarB14 = rl60.b(new x050(new xl60(arrayList5, arrayList6), (byte) 0));
                rl60 rl60VarB15 = rl60.b(new b050(rl60VarB10, (byte) 3));
                rl60 rl60VarB16 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 6));
                rl60 rl60VarB17 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 9));
                rl60 rl60VarB18 = rl60.b(doj.j);
                b050 b050Var2 = new b050(rl60VarB18, (byte) 26);
                ArrayList arrayList7 = new ArrayList(2);
                ArrayList arrayList8 = new ArrayList(1);
                arrayList8.add(vu40Var2.Q);
                arrayList7.add(rl60VarB17);
                arrayList7.add(b050Var2);
                ou40 ou40Var3 = new ou40(rl60.b(new ho40(new xl60(arrayList7, arrayList8), lz40Var, (byte) 9)), HttpConstants.CR);
                ou40 ou40Var4 = new ou40(rl60VarB8, (byte) 25);
                ArrayList arrayList9 = new ArrayList(6);
                ArrayList arrayList10 = new ArrayList(2);
                arrayList9.add(vu40Var2.M);
                arrayList9.add(vu40Var2.N);
                arrayList10.add(vu40Var2.O);
                arrayList10.add(vu40Var2.P);
                arrayList9.add(rl60VarB15);
                arrayList9.add(rl60VarB16);
                arrayList9.add(ou40Var3);
                arrayList9.add(ou40Var4);
                rl60 rl60VarB19 = rl60.b(new x050(new xl60(arrayList9, arrayList10), (byte) 2));
                ou40 ou40Var5 = new ou40(rl60VarB8, (byte) 27);
                ArrayList arrayList11 = new ArrayList(1);
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(vu40Var2.R);
                arrayList11.add(ou40Var5);
                rl60 rl60VarB20 = rl60.b(new x050(new xl60(arrayList11, arrayList12), (byte) 18));
                ou40 ou40Var6 = new ou40(rl60.b(new bx40(lz40Var, (wl60) av40Var2.G, (byte) 2)), (byte) 21);
                ArrayList arrayList13 = new ArrayList(1);
                new ArrayList(1).add(vu40Var2.S);
                arrayList13.add(ou40Var6);
                rl60 rl60VarB21 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 10));
                ArrayList arrayList14 = new ArrayList(1);
                ArrayList arrayList15 = new ArrayList(1);
                arrayList15.add(vu40Var2.T);
                arrayList14.add(rl60VarB21);
                rl60 rl60VarB22 = rl60.b(new x050(new xl60(arrayList14, arrayList15), (byte) 19));
                rl60 rl60VarB23 = rl60.b(new b050(rl60VarB, (byte) 5));
                ou40 ou40Var7 = new ou40(rl60VarB8, (byte) 26);
                ArrayList arrayList16 = new ArrayList(7);
                ArrayList arrayList17 = new ArrayList(4);
                arrayList16.add(vu40Var2.U);
                arrayList17.add(vu40Var2.V);
                arrayList16.add(vu40Var2.W);
                arrayList16.add(vu40Var2.X);
                arrayList17.add(vu40Var2.Y);
                arrayList17.add(vu40Var2.Z);
                arrayList17.add(vu40Var2.a0);
                arrayList16.add(vu40Var2.b0);
                arrayList16.add(vu40Var2.c0);
                arrayList16.add(rl60VarB23);
                arrayList16.add(ou40Var7);
                rl60 rl60VarB24 = rl60.b(new x050(new xl60(arrayList16, arrayList17), (byte) 5));
                ou40 ou40Var8 = new ou40(rl60.b(new ou40(rl60VarB9, (byte) 12)), (byte) 29);
                rl60 rl60VarB25 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 8));
                ArrayList arrayList18 = new ArrayList(2);
                ArrayList arrayList19 = new ArrayList(1);
                arrayList19.add(vu40Var2.e0);
                arrayList18.add(ou40Var8);
                arrayList18.add(rl60VarB25);
                rl60 rl60VarB26 = rl60.b(new x050(new xl60(arrayList18, arrayList19), (byte) 9));
                sf40 sf40Var = new sf40(vp40Var, HttpConstants.CR);
                ho40 ho40Var = new ho40(new t550(sf40Var, (byte) 1), rl60Var2, (byte) 14);
                ArrayList arrayList20 = new ArrayList(1);
                ArrayList arrayList21 = new ArrayList(1);
                arrayList21.add(vu40Var2.f0);
                arrayList20.add(ho40Var);
                rl60 rl60VarB27 = rl60.b(new x050(new xl60(arrayList20, arrayList21), (byte) 23));
                rl60 rl60VarB28 = rl60.b(new b050(rl60VarB10, (byte) 1));
                ArrayList arrayList22 = new ArrayList(1);
                List list = Collections.EMPTY_LIST;
                arrayList22.add(rl60VarB28);
                rl60 rl60VarB29 = rl60.b(new x050(new xl60(arrayList22, list), (byte) 12));
                rl60 rl60VarB30 = rl60.b(new kx40(rl60VarB4, rl60Var2, (byte) 5));
                ou40 ou40Var9 = new ou40(rl60VarB8, (byte) 24);
                ArrayList arrayList23 = new ArrayList(2);
                ArrayList arrayList24 = new ArrayList(1);
                arrayList24.add(vu40Var2.g0);
                arrayList23.add(rl60VarB30);
                arrayList23.add(ou40Var9);
                x050 x050Var = new x050(new xl60(arrayList23, arrayList24), (byte) 1);
                rl60 rl60VarB31 = rl60.b(new ou40(rl60VarB10, (byte) 28));
                ArrayList arrayList25 = new ArrayList(1);
                List list2 = Collections.EMPTY_LIST;
                arrayList25.add(rl60VarB31);
                rl60 rl60VarB32 = rl60.b(new bi40((sl60) x050Var, (sl60) new xl60(arrayList25, list2), (wl60) av40Var2.d, (byte) 4));
                lz40 lz40Var4 = new lz40(tntVar2, (byte) 1);
                ar40 ar40Var = new ar40((wl60) lz40Var, (wl60) lz40Var4, (wl60) vu40Var2.v, (wl60) lz40Var3, (wl60) vu40Var2.f, (byte) 3);
                ArrayList arrayList26 = new ArrayList(1);
                ArrayList arrayList27 = new ArrayList(1);
                arrayList27.add(vu40Var2.i0);
                arrayList26.add(vu40Var2.j0);
                ae40 ae40Var = new ae40(lz40Var2, lz40Var, rl60VarB3, rl60VarB24, vu40Var2.h0, ar40Var, rl60VarB4, new x050(new xl60(arrayList26, arrayList27), (byte) 6), rl60VarB20);
                b050 b050Var3 = new b050(rl60.b(new dy40(new f750(tntVar3, (byte) 0), new f750(tntVar3, (byte) 1), new f750(tntVar3, (byte) 2), rl60VarB19, rl60VarB14, rl60VarB22, vu40Var2.u, lz40Var, av40Var2.j, vu40Var2.d)), (byte) 28);
                rl60 rl60VarB33 = rl60.b(new ux40(lz40Var, (byte) 1));
                i650 i650Var = new i650((byte) 2);
                i650 i650Var2 = new i650((byte) 3);
                rl60 rl60VarB34 = rl60.b(new sf40(new t550(sf40Var, (byte) 0), (byte) 12));
                hu40 hu40Var2 = av40Var2.R;
                q050 q050Var = vu40Var2.d;
                rl60 rl60Var5 = av40Var2.c;
                o650 o650Var = new o650(hu40Var2, q050Var, rl60VarB33, sf40Var, i650Var, i650Var2, rl60Var5, rl60VarB34);
                bn50 bn50Var = new bn50();
                rl60 rl60VarB35 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 1));
                rl60 rl60VarB36 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 0));
                rl60 rl60VarB37 = rl60.b(new kb40(lz40Var4, bn50Var, sf40Var, av40Var2.x, (byte) 8));
                rl60 rl60VarB38 = rl60.b(new ho40(bn50Var, sf40Var, (byte) 16));
                iu40 iu40Var2 = av40Var2.g;
                bn50.a(bn50Var, rl60.b(new y550(ae40Var, rl60Var5, sf40Var, b050Var3, o650Var, rl60VarB33, vu40Var2.w, rl60VarB35, rl60VarB36, rl60VarB37, rl60VarB38, rl60.b(new kb40(iu40Var2, sf40Var, o650Var, bn50Var, (byte) 7)), new iy40(iu40Var2, vu40Var2.d, (byte) 3), av40Var2.C, av40Var2.j, iu40Var2, rl60VarB34, rl60VarB18, av40Var2.I0)));
                ((jh50) qg50Var.c).c4(new qi50((w050) rl60VarB14.g(), (n450) rl60VarB22.g(), (f150) rl60VarB19.g(), (n150) rl60VarB9.g(), (p150) rl60VarB24.g(), (t250) vu40Var2.d0.g(), (y150) rl60VarB26.g(), (u450) rl60VarB27.g(), (p250) rl60VarB29.g(), (d150) rl60VarB32.g()));
                return (x550) bn50Var.g();
        }
    }

    @Override // defpackage.sg50
    public final void b(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) throws zzfaw {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                try {
                    Object obj = qg50Var.b;
                    o150 o150Var = qg50Var.c;
                    String str = fp50Var.Z;
                    JSONObject jSONObject = fp50Var.v;
                    ((ck40) obj).X1(str);
                    if (((Boolean) qb40.d.c.a(xa40.A7)).booleanValue() && fp50Var.g0) {
                        ((ck40) obj).G0(fp50Var.U, jSONObject.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new fh50(this, qg50Var), (zi40) o150Var, ((dq50) zp50Var.a.c).e);
                        return;
                    } else {
                        ((ck40) obj).S0(fp50Var.U, jSONObject.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new fh50(this, qg50Var), (zi40) o150Var, ((dq50) zp50Var.a.c).e);
                        return;
                    }
                } catch (RemoteException e) {
                    throw new zzfaw(e);
                }
            case 1:
                oq50 oq50Var = (oq50) qg50Var.b;
                dq50 dq50Var = (dq50) zp50Var.a.c;
                String string = fp50Var.v.toString();
                String strL = al40.l(fp50Var.s);
                zi40 zi40Var = (zi40) qg50Var.c;
                try {
                    oq50Var.a.h2(new ngn(context), dq50Var.d, string, strL, zi40Var);
                    return;
                } catch (Throwable th) {
                    throw new zzfaw(th);
                }
            default:
                Object obj2 = qg50Var.b;
                try {
                    o150 o150Var2 = qg50Var.c;
                    String str2 = fp50Var.Z;
                    JSONObject jSONObject2 = fp50Var.v;
                    ((ck40) obj2).X1(str2);
                    if (((VersionInfoParcel) this.e).d < ((Integer) qb40.d.c.a(xa40.G1)).intValue()) {
                        ((ck40) obj2).N1(fp50Var.U, jSONObject2.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new qh50(this, qg50Var), (zi40) o150Var2);
                        return;
                    } else {
                        ((ck40) obj2).s2(fp50Var.U, jSONObject2.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new qh50(this, qg50Var), (zi40) o150Var2, ((dq50) zp50Var.a.c).i);
                        return;
                    }
                } catch (RemoteException e2) {
                    throw new zzfaw(e2);
                }
        }
    }

    public gh50(Context context, vu40 vu40Var, VersionInfoParcel versionInfoParcel) {
        this.b = context;
        this.c = vu40Var;
        this.e = versionInfoParcel;
    }

    public gh50(Context context, py40 py40Var) {
        this.b = context;
        this.c = py40Var;
    }
}
