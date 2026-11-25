package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class aa4 {
    public static final pa4 a;

    static {
        mx8 mx8Var = zfx.a;
        a = new pa4(py8.d);
    }

    public static final void a(String str, h94 h94Var, y3e y3eVar, rk5 rk5Var, int i) {
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2145875439);
        int i2 = i | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            gh5 gh5Var = u8o.b;
            bx9 bx9Var = t94.a;
            ss4.f.j(str, h94Var, null, null, na4.Md, oa4.Ghost, gh5Var, wceVar, 807075894, 412);
            obj = gh5Var;
        } else {
            wceVar.w0();
            obj = y3eVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) str, (Object) h94Var, obj, i, (byte) 17);
        }
    }

    public static final void b(String str, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1441805561);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(str, i, (byte) 0);
        }
    }

    public static final void c(x8g x8gVar, String str, rk5 rk5Var, int i) {
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1602118736);
        byte b = 4;
        int i2 = (wceVar.h(x8gVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x8gVar2 = x8gVar;
            ofj.p.o(x8gVar2, "", null, null, null, wceVar, (i2 & 14) | 48, 28);
            b(str, wceVar, 6);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(x8gVar2, str, i, b);
        }
    }
}
