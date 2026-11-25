package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class stz implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ stz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 24;
        byte b3 = 29;
        byte b4 = 3;
        Continuation continuation = null;
        TrailDetailsFragment trailDetailsFragment = this.c;
        switch (b) {
            case 0:
                wtz wtzVar = TrailDetailsFragment.A2;
                ((qn10) obj).getClass();
                Context context = trailDetailsFragment.getContext();
                if (context != null) {
                    trailDetailsFragment.k0(new mdw((Object) trailDetailsFragment, context, (byte) 26));
                }
                return Unit.a;
            case 1:
                qn10 qn10Var = (qn10) obj;
                wtz wtzVar2 = TrailDetailsFragment.A2;
                qn10Var.getClass();
                n500 n500VarY0 = trailDetailsFragment.y0();
                if (qn10Var instanceof pn10) {
                    ln1.f0(a930.G(n500VarY0), null, null, new sey(n500VarY0, continuation, b2), 3);
                } else {
                    n500VarY0.F = false;
                }
                return Unit.a;
            case 2:
                qn10 qn10Var2 = (qn10) obj;
                wtz wtzVar3 = TrailDetailsFragment.A2;
                qn10Var2.getClass();
                n500 n500VarY1 = trailDetailsFragment.y0();
                if (qn10Var2 instanceof pn10) {
                    dl20 dl20Var = n500VarY1.c;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    d300 d300Var = d300.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(d300Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, d300Var, continuation, b3), 3);
                }
                return Unit.a;
            case 3:
                qn10 qn10Var3 = (qn10) obj;
                wtz wtzVar4 = TrailDetailsFragment.A2;
                qn10Var3.getClass();
                n500 n500VarY2 = trailDetailsFragment.y0();
                if (qn10Var3 instanceof pn10) {
                    dl20 dl20Var2 = n500VarY2.c;
                    dl20Var2.getClass();
                    qxa qxaVar2 = dl20Var2.c;
                    c300 c300Var = c300.a;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(c300Var);
                    }
                    ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, c300Var, continuation, b3), 3);
                }
                return Unit.a;
            case 4:
                qn10 qn10Var4 = (qn10) obj;
                wtz wtzVar5 = TrailDetailsFragment.A2;
                qn10Var4.getClass();
                anj anjVarR0 = trailDetailsFragment.r0();
                if (qn10Var4 instanceof pn10) {
                    anjVarR0.D6();
                }
                return Unit.a;
            case 5:
                qn10 qn10Var5 = (qn10) obj;
                wtz wtzVar6 = TrailDetailsFragment.A2;
                qn10Var5.getClass();
                cm00 cm00VarZ0 = trailDetailsFragment.z0();
                if (qn10Var5 instanceof pn10) {
                    ln1.f0(a930.G(cm00VarZ0), null, null, new moq(cm00VarZ0, continuation, b2), 3);
                }
                return Unit.a;
            case 6:
                e38 e38Var = (e38) obj;
                wtz wtzVar7 = TrailDetailsFragment.A2;
                e38Var.getClass();
                om9 om9Var = (om9) trailDetailsFragment.T1.getValue();
                kx7 kx7Var = e38Var.a;
                p28 p28Var = kx7Var.b;
                ti00 ti00Var = (ti00) p28Var.r5.get();
                l38 l38Var = (l38) kx7Var.e;
                return new anj(ti00Var, l38Var.a, om9Var, (kpe) p28Var.kc.get(), (s9) p28Var.V2.get(), new xib((hz0) l38Var.e.T2.get(), (byte) 1), (dpe) p28Var.L7.get(), (io6) p28Var.M2.get());
            case 7:
                wtz wtzVar8 = TrailDetailsFragment.A2;
                ((c4o) obj).getClass();
                trailDetailsFragment.M0();
                return Unit.a;
            case 8:
                d38 d38Var = (d38) obj;
                wtz wtzVar9 = TrailDetailsFragment.A2;
                d38Var.getClass();
                sb60 sb60Var = trailDetailsFragment.V1;
                kx7 kx7Var2 = d38Var.a;
                tx7 tx7Var = (tx7) kx7Var2.d;
                cl00 cl00Var = (cl00) tx7Var.m.get();
                ftg ftgVarB = tx7Var.b();
                lmz lmzVar = (lmz) ((l38) kx7Var2.e).F.get();
                p28 p28Var2 = kx7Var2.b;
                return new ukf(sb60Var, sb60Var, cl00Var, ftgVarB, lmzVar, (s0o) p28Var2.N3.get(), p28Var2.j0(), p28Var2.B0(), (o220) p28Var2.da.get(), (s9) p28Var2.V2.get(), new sx5(), new hw5(), new vu((s9) tx7Var.c.V2.get()), (io6) p28Var2.M2.get());
            case 9:
                wtz wtzVar10 = TrailDetailsFragment.A2;
                q activity = trailDetailsFragment.getActivity();
                if (activity != null) {
                    activity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                }
                return Unit.a;
            case 10:
                h38 h38Var = (h38) obj;
                wtz wtzVar11 = TrailDetailsFragment.A2;
                h38Var.getClass();
                om9 om9Var2 = (om9) trailDetailsFragment.T1.getValue();
                kx7 kx7Var3 = h38Var.a;
                cl00 cl00Var2 = (cl00) ((tx7) kx7Var3.d).m.get();
                l38 l38Var2 = (l38) kx7Var3.e;
                spu spuVar = l38Var2.a;
                p28 p28Var3 = kx7Var3.b;
                s9 s9Var = (s9) p28Var3.V2.get();
                ybp ybpVar = (ybp) p28Var3.E7.get();
                ene eneVar = (ene) p28Var3.u4.get();
                vhi vhiVarG = p28Var3.g();
                x7s x7sVar = (x7s) p28Var3.hc.get();
                s0o s0oVar = (s0o) p28Var3.N3.get();
                yif yifVar = (yif) p28Var3.y7.get();
                p28 p28Var4 = l38Var2.e;
                return new snz(cl00Var2, spuVar, om9Var2, s9Var, ybpVar, eneVar, vhiVarG, x7sVar, s0oVar, yifVar, new euw(new ox50(p28Var4.m0(), b3), new kdw(b4), new r8f((j6b) p28Var4.r3.get(), (byte) 0), (s9) p28Var4.V2.get(), (o220) p28Var4.da.get()));
            case 11:
                g38 g38Var = (g38) obj;
                wtz wtzVar12 = TrailDetailsFragment.A2;
                g38Var.getClass();
                sb60 sb60Var2 = trailDetailsFragment.V1;
                kx7 kx7Var4 = g38Var.a;
                l38 l38Var3 = (l38) kx7Var4.e;
                spu spuVar2 = l38Var3.a;
                ecf ecfVar = new ecf(new nv5(), (s0o) l38Var3.e.N3.get());
                p28 p28Var5 = kx7Var4.b;
                xst xstVar = (xst) p28Var5.tb.get();
                jmt jmtVar = (jmt) l38Var3.R.get();
                s9 s9Var2 = (s9) p28Var5.V2.get();
                hz0 hz0Var = (hz0) p28Var5.T2.get();
                hz0Var.getClass();
                return new stt(spuVar2, sb60Var2, ecfVar, xstVar, jmtVar, s9Var2, new lbd(hz0Var, (byte) 1), (tqt) l38Var3.P.get(), (wr10) p28Var5.tc.get(), (s0o) p28Var5.N3.get(), (roe) l38Var3.T.get(), new tq1((hgc) l38Var3.e.r3.get(), (byte) 1), (bkt) p28Var5.ud.get());
            case 12:
                i38 i38Var = (i38) obj;
                wtz wtzVar13 = TrailDetailsFragment.A2;
                i38Var.getClass();
                om9 om9Var3 = (om9) trailDetailsFragment.T1.getValue();
                kx7 kx7Var5 = i38Var.a;
                cl00 cl00Var3 = (cl00) ((tx7) kx7Var5.d).m.get();
                n300 n300Var = new n300();
                p28 p28Var6 = kx7Var5.b;
                wkq wkqVar = new wkq(p28Var6.V0());
                l38 l38Var4 = (l38) kx7Var5.e;
                bye byeVar = (bye) l38Var4.C0.get();
                ymg ymgVar = new ymg((Object) p28Var6.v2(), (byte) 22);
                lmz lmzVar2 = (lmz) l38Var4.F.get();
                p28 p28Var7 = l38Var4.e;
                ast astVar = (ast) p28Var7.n6.get();
                sfk sfkVar = (sfk) p28Var7.E5.get();
                vyx vyxVar = (vyx) p28Var7.W3.get();
                astVar.getClass();
                sfkVar.getClass();
                vyxVar.getClass();
                tnt tntVar = new tnt();
                tntVar.b = astVar;
                tntVar.c = sfkVar;
                tntVar.d = vyxVar;
                io6 io6Var = (io6) p28Var6.M2.get();
                ze00 ze00Var = (ze00) p28Var6.f8.get();
                ebe ebeVar = (ebe) p28Var6.g3.get();
                yif yifVar2 = (yif) p28Var6.y7.get();
                g830 g830Var = (g830) l38Var4.b0.get();
                g4c g4cVar = (g4c) l38Var4.D0.get();
                s0o s0oVar2 = (s0o) p28Var6.N3.get();
                r53 r53Var = new r53((j6b) p28Var7.r3.get(), (byte) 1);
                dz2 dz2Var = new dz2((j6b) p28Var7.r3.get(), (byte) 0);
                qf4 qf4VarO1 = p28Var6.o1();
                rvk rvkVar = new rvk((j6b) p28Var7.r3.get(), (byte) 1);
                z8w z8wVar = (z8w) l38Var4.G.get();
                Context context2 = p28Var7.c.b;
                u1s u1sVar = (u1s) p28Var7.Z7.get();
                u1sVar.getClass();
                tab tabVar = new tab();
                tabVar.b = context2;
                tabVar.c = u1sVar;
                return new n500(cl00Var3, n300Var, wkqVar, byeVar, ymgVar, lmzVar2, tntVar, io6Var, ze00Var, ebeVar, yifVar2, g830Var, g4cVar, s0oVar2, r53Var, dz2Var, qf4VarO1, rvkVar, z8wVar, tabVar, new kx50((Object) p28Var7.h0(), (byte) 26), (zct) p28Var6.Sa.get(), new aa9((hz0) p28Var7.T2.get(), (byte) 1), new zxm((z8w) l38Var4.G.get(), (j6b) p28Var7.r3.get()), (j38) l38Var4.F0.get(), new cwz(), new hys(new qf4((hgc) p28Var6.r3.get(), (byte) 6), p28Var6.H1(), (s0o) p28Var6.N3.get()), om9Var3);
            case 13:
                Uri uri = (Uri) obj;
                wtz wtzVar14 = TrailDetailsFragment.A2;
                uri.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.addFlags(1);
                trailDetailsFragment.requireContext().startActivity(Intent.createChooser(intent, trailDetailsFragment.getString(R.string.share_via)));
                return Unit.a;
            case 14:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                wtz wtzVar15 = TrailDetailsFragment.A2;
                trailDetailsFragment.y0().k.a.b(new bmz(Boolean.valueOf(!zBooleanValue), null, trailDetailsFragment.v0()));
                return Unit.a;
            case 15:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                wtz wtzVar16 = TrailDetailsFragment.A2;
                b200 b200Var = zBooleanValue2 ? b200.f : b200.g;
                n500 n500VarY3 = trailDetailsFragment.y0();
                b200Var.getClass();
                ln1.f0(a930.G(n500VarY3), null, null, new h7x(n500VarY3, b200Var, continuation, (byte) 19), 3);
                return Unit.a;
            case 16:
                wtz wtzVar17 = TrailDetailsFragment.A2;
                q activity2 = trailDetailsFragment.getActivity();
                if (activity2 != null) {
                    activity2.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                }
                return Unit.a;
            default:
                t60 t60Var = (t60) obj;
                wtz wtzVar18 = TrailDetailsFragment.A2;
                t60Var.getClass();
                trailDetailsFragment.g = t60Var.f.b;
                trailDetailsFragment.h = 0L;
                return Unit.a;
        }
    }
}
