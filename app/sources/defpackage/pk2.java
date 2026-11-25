package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pk2 extends rjl {
    public final j6b g;
    public final sr1 h;
    public final en2 i;
    public final ba20 j;
    public final xp30 k;
    public final pl40 l;
    public final z340 m;
    public final ko40 n;
    public final s0o o;
    public final n030 p;
    public final qj2 q;
    public final io6 r;
    public final io6 s;
    public final kvf t;
    public final anc u;
    public final m4w v;
    public final m4w w;
    public boolean x;
    public boolean y;

    public pk2(j6b j6bVar, sr1 sr1Var, en2 en2Var, ba20 ba20Var, xp30 xp30Var, pl40 pl40Var, z340 z340Var, ko40 ko40Var, s0o s0oVar, n030 n030Var, qj2 qj2Var, io6 io6Var, io6 io6Var2, kvf kvfVar, anc ancVar) {
        j6bVar.getClass();
        en2Var.getClass();
        ba20Var.getClass();
        s0oVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.g = j6bVar;
        this.h = sr1Var;
        this.i = en2Var;
        this.j = ba20Var;
        this.k = xp30Var;
        this.l = pl40Var;
        this.m = z340Var;
        this.n = ko40Var;
        this.o = s0oVar;
        this.p = n030Var;
        this.q = qj2Var;
        this.r = io6Var;
        this.s = io6Var2;
        this.t = kvfVar;
        this.u = ancVar;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.v = m4wVarC;
        this.w = m4wVarC;
    }

    @Override // defpackage.rjl
    public final s63 D6() {
        return new dk2();
    }

    @Override // defpackage.rjl
    public final void F6(v13 v13Var) {
        int length;
        v13Var.getClass();
        if (v13Var instanceof hf2) {
            nm2 nm2VarA = ((hf2) v13Var).a();
            int iX = cy3.x(nm2VarA);
            if (iX == 0) {
                K6(yf2.b);
                return;
            } else if (iX == 1) {
                H6(new pl2((mm2) nm2VarA));
                return;
            } else {
                k530.a();
                return;
            }
        }
        boolean z = v13Var instanceof if2;
        zf2 zf2Var = zf2.b;
        if (z) {
            H6(new rl2(((if2) v13Var).a().equals(zf2Var)));
            return;
        }
        if (v13Var instanceof lf2) {
            K6(ag2.b);
            return;
        }
        boolean z2 = v13Var instanceof mf2;
        ne2 ne2Var = ne2.b;
        if (z2) {
            String strD = ((dk2) C6()).d();
            if (wb20.a(strD)) {
                B6(new xe2(strD));
                return;
            } else {
                B6(ne2Var);
                return;
            }
        }
        if (v13Var instanceof kf2) {
            if (wb20.a(((dk2) C6()).d())) {
                B6(new oe2(((dk2) C6()).d()));
                return;
            } else {
                B6(ne2Var);
                return;
            }
        }
        byte b = 0;
        Continuation continuation = null;
        if (v13Var instanceof xe2) {
            String strA = ((xe2) v13Var).a();
            ba20 ba20Var = this.j;
            uq50.O(new xdd(new ced(p45.G(cn1.i(d0f.N(ba20Var.t.passwordReset(strA), ba20Var.x).E(tvu.b).w(tvu.c)), this.s), new or(this, continuation, (byte) 9), (byte) 2), new kk2(this, continuation, b), (byte) 1), a930.G(this));
            return;
        }
        boolean z3 = v13Var instanceof oe2;
        byte b2 = 3;
        gf2 gf2Var = gf2.b;
        s0o s0oVar = this.o;
        if (z3) {
            oe2 oe2Var = (oe2) v13Var;
            if (s0oVar.isConnected()) {
                ln1.f0(a930.G(this), null, null, new oa0((Object) this, (Object) oe2Var, continuation, (byte) 7), 3);
                return;
            } else {
                B6(gf2Var);
                return;
            }
        }
        if (v13Var instanceof qe2) {
            int i = fk2.a[((qe2) v13Var).a().ordinal()];
            if (i == 1) {
                K6(dg2.b);
                return;
            }
            if (i == 2) {
                K6(cg2.b);
                return;
            }
            if (i == 3) {
                B6(new cf2(km2.a));
                return;
            }
            if (i == 4) {
                B6(new cf2(lm2.a));
                return;
            } else if (i == 5) {
                B6(ne2Var);
                return;
            } else {
                k530.a();
                return;
            }
        }
        if (v13Var instanceof jf2) {
            String strI = ((dk2) C6()).i();
            if (StringsKt.T(strI) || 6 > (length = strI.length()) || length >= 129) {
                B6(new af2(StringsKt.T(strI)));
                return;
            } else {
                B6(bf2.b);
                return;
            }
        }
        if (v13Var instanceof bf2) {
            K6(zf2Var);
            return;
        }
        if (v13Var instanceof re2) {
            dk2 dk2Var = (dk2) C6();
            ln1.f0(a930.G(this), null, null, new ik2(this, dk2Var.d(), dk2Var.i(), continuation, (byte) 0), 3);
            return;
        }
        if (v13Var instanceof te2) {
            H6(new tl2(((te2) v13Var).a()));
            return;
        }
        if (v13Var instanceof se2) {
            H6(new sl2(((se2) v13Var).a(), false));
            return;
        }
        if (v13Var instanceof ue2) {
            ue2 ue2Var = (ue2) v13Var;
            if (s0oVar.isConnected()) {
                ln1.f0(a930.G(this), null, null, new ia(this, ue2Var, continuation, b2), 3);
                return;
            } else {
                B6(gf2Var);
                return;
            }
        }
        if (v13Var instanceof we2) {
            H6(new tl2(((we2) v13Var).a()));
        } else if (v13Var instanceof ve2) {
            H6(new sl2(((ve2) v13Var).a(), true));
        }
    }

    @Override // defpackage.rjl
    public final s63 G6(v13 v13Var, s63 s63Var) {
        cpy bpyVar;
        String strA;
        cpy bpyVar2;
        boolean zK;
        x0 ck2Var;
        dk2 dk2Var = (dk2) s63Var;
        v13Var.getClass();
        dk2Var.getClass();
        zg2 zg2VarP = v13Var instanceof ef2 ? nat.P(((ef2) v13Var).a()) : dk2Var.f();
        String string = v13Var instanceof kf2 ? StringsKt.r0(((kf2) v13Var).a()).toString() : dk2Var.d();
        int iA = cy3.A(v13Var);
        zvz yj2Var = null;
        if (iA != 0) {
            bpyVar = iA != 1 ? dk2Var.c() : null;
        } else {
            bpyVar = new bpy(R.string.signup_invalid_email_error);
        }
        int iC = cy3.C(v13Var);
        if (iC == 0) {
            strA = ((jf2) v13Var).a();
        } else if (iC != 1) {
            strA = iC != 2 ? dk2Var.i() : "";
        } else {
            strA = ((re2) v13Var).a();
        }
        int iZ = cy3.z(v13Var);
        if (iZ == 0 || iZ == 1 || iZ == 2) {
            bpyVar2 = null;
        } else if (iZ != 3) {
            bpyVar2 = dk2Var.h();
        } else {
            bpyVar2 = ((af2) v13Var).a() ? new bpy(R.string.input_required_password) : new bpy(R.string.error_log_in_failed_wrong_password_length);
        }
        switch (cy3.D(v13Var)) {
            case 0:
            case 1:
            case 2:
            case 3:
                zK = true;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                zK = false;
                break;
            default:
                zK = dk2Var.k();
                break;
        }
        int iB = cy3.B(v13Var);
        if (iB == 0) {
            ck2Var = new ck2();
        } else if (iB == 1 || iB == 2) {
            ck2Var = new bk2();
        } else {
            ck2Var = iB != 3 ? dk2Var.b() : null;
        }
        boolean z = v13Var instanceof ue2;
        String strA2 = z ? ((ue2) v13Var).a() : dk2Var.e();
        String strB = z ? ((ue2) v13Var).b() : dk2Var.g();
        int iY = cy3.y(v13Var);
        if (iY == 0) {
            yj2Var = new yj2(((cf2) v13Var).a());
        } else if (iY == 1) {
            yj2Var = wj2.j;
        } else if (iY == 2) {
            yj2Var = new xj2(((ze2) v13Var).a());
        } else if (iY != 3 && iY != 4 && iY != 5) {
            yj2Var = dk2Var.j();
        }
        dk2 dk2VarA = dk2.a(zg2VarP, zK, string, bpyVar, strA, bpyVar2, strA2, strB, ck2Var, yj2Var);
        if (v13Var instanceof ec0) {
            this.q.b((ec0) v13Var);
        }
        return dk2VarA;
    }

    public final void H6(ul2 ul2Var) {
        ln1.f0(a930.G(this), null, null, new oa0((Object) this, (Object) ul2Var, (Continuation) null, (byte) 6), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I6(String str, String str2, yk6 yk6Var) {
        lk2 lk2Var;
        pk2 pk2Var;
        if (yk6Var instanceof lk2) {
            lk2Var = (lk2) yk6Var;
            int i = lk2Var.l;
            if ((i & Level.ALL_INT) != 0) {
                lk2Var.l = i - Level.ALL_INT;
            } else {
                lk2Var = new lk2(this, yk6Var);
            }
        } else {
            lk2Var = new lk2(this, yk6Var);
        }
        Object obj = lk2Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lk2Var.l;
        io6 io6Var = this.s;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.x) {
                pk2Var = this;
            } else {
                lk2Var.h = str;
                lk2Var.i = str2;
                lk2Var.l = 1;
                ek2 ek2Var = new ek2(this, (byte) 0);
                ek2 ek2Var2 = new ek2(this, (byte) 1);
                try {
                    pk2Var = this;
                    try {
                        ln1.f0(a930.G(this), io6Var, null, new p1((Object) pk2Var, (Object) ek2Var2, (Object) ek2Var, continuation, (byte) 12), 2);
                    } catch (Exception e) {
                        e = e;
                        ek2Var2.invoke(e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    pk2Var = this;
                }
                if (Unit.a == vo6Var) {
                    return vo6Var;
                }
            }
            ln1.f0(a930.G(pk2Var), io6Var, null, new hk2(pk2Var, str, str2, continuation, (byte) 1), 2);
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = lk2Var.i;
        str = lk2Var.h;
        hzg.W(obj);
        pk2Var = this;
        pk2Var.x = true;
        ln1.f0(a930.G(pk2Var), io6Var, null, new hk2(pk2Var, str, str2, continuation, (byte) 1), 2);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J6(String str, String str2, yk6 yk6Var) {
        mk2 mk2Var;
        String country;
        xp30 xp30Var;
        Object objS;
        if (yk6Var instanceof mk2) {
            mk2Var = (mk2) yk6Var;
            int i = mk2Var.n;
            if ((i & Level.ALL_INT) != 0) {
                mk2Var.n = i - Level.ALL_INT;
            } else {
                mk2Var = new mk2(this, yk6Var);
            }
        } else {
            mk2Var = new mk2(this, yk6Var);
        }
        Object obj = mk2Var.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mk2Var.n;
        byte b = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            country = w2l.j.T0().getCountry();
            xp30Var = this.k;
            mk2Var.h = xp30Var;
            mk2Var.i = str;
            mk2Var.j = str2;
            mk2Var.k = country;
            mk2Var.n = 1;
            objS = this.t.s(mk2Var);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = mk2Var.k;
            str2 = mk2Var.j;
            String str4 = mk2Var.i;
            xp30 xp30Var2 = mk2Var.h;
            hzg.W(obj);
            xp30Var = xp30Var2;
            objS = obj;
            country = str3;
            str = str4;
        }
        uq50.O(new xdd(new ced(p45.G(cn1.i(xp30Var.A(str, str2, new pg2(country, (String) objS), this.h.c())), this.s), new ya0((Object) this, continuation, (byte) 2), (byte) 2), new kk2(this, continuation, b), (byte) 1), a930.G(this));
        return Unit.a;
    }

    public final void K6(eg2 eg2Var) {
        H6(new ql2(eg2Var, eg2Var.equals(zf2.b)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object L6(Location location, boolean z, yk6 yk6Var) {
        ok2 ok2Var;
        String strI;
        String string;
        String string2;
        Double d;
        Double d2;
        String country;
        z340 z340Var;
        String str;
        boolean z2;
        if (yk6Var instanceof ok2) {
            ok2Var = (ok2) yk6Var;
            int i = ok2Var.s;
            if ((i & Level.ALL_INT) != 0) {
                ok2Var.s = i - Level.ALL_INT;
            } else {
                ok2Var = new ok2(this, yk6Var);
            }
        } else {
            ok2Var = new ok2(this, yk6Var);
        }
        Object obj = ok2Var.q;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ok2Var.s;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            String strD = ((dk2) C6()).d();
            strI = ((dk2) C6()).i();
            string = StringsKt.r0(((dk2) C6()).e()).toString();
            string2 = StringsKt.r0(((dk2) C6()).g()).toString();
            d = location != null ? new Double(location.getLatitude()) : null;
            d2 = location != null ? new Double(location.getLongitude()) : null;
            country = w2l.j.T0().getCountry();
            ok2Var.h = strD;
            ok2Var.i = strI;
            ok2Var.j = string;
            ok2Var.k = string2;
            ok2Var.l = d;
            ok2Var.m = d2;
            z340Var = this.m;
            ok2Var.n = z340Var;
            ok2Var.o = country;
            ok2Var.p = z;
            ok2Var.s = 1;
            Object objS = this.t.s(ok2Var);
            if (objS == vo6Var) {
                return vo6Var;
            }
            str = strD;
            obj = objS;
            z2 = z;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = ok2Var.p;
            country = ok2Var.o;
            z340Var = ok2Var.n;
            d2 = ok2Var.m;
            d = ok2Var.l;
            string2 = ok2Var.k;
            string = ok2Var.j;
            strI = ok2Var.i;
            String str2 = ok2Var.h;
            hzg.W(obj);
            str = str2;
            z2 = z3;
        }
        uq50.O(new xdd(new ced(p45.G(cn1.i(z340Var.w(new ma(str, strI, string, string2, d, d2, z2, Boolean.valueOf(this.p.k() == vok.Metric), new pg2(country, (String) obj), this.h.c()))), this.s), new fl((Object) this, continuation, (byte) 12), (byte) 2), new kk2(this, continuation, (byte) 2), (byte) 1), a930.G(this));
        return Unit.a;
    }
}
