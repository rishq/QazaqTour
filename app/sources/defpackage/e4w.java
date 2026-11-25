package defpackage;

import android.app.Activity;
import androidx.compose.runtime.b;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e4w implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e4w(jhy jhyVar, Function1 function1) {
        this.b = (byte) 28;
        this.c = jhyVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        gh5 gh5Var;
        byte b = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gh5 gh5Var2 = (gh5) obj4;
                r3w r3wVar = (r3w) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var2.invoke(r3wVar.a, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                gh5 gh5Var3 = (gh5) obj4;
                s3w s3wVar = (s3w) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var3.invoke(s3wVar.a, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                ((v4w) obj4).e((z4w) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 3:
                emt emtVar = ((pmt) obj4).a;
                br20 br20Var = (br20) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.d(Boolean.FALSE, vlf.t);
                        wceVar3.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    vkt vktVar = emtVar.n;
                    ert ertVar = emtVar.c;
                    Float f = emtVar.e;
                    boolean z = ertVar.c.shouldShowStatus() && !emtVar.b;
                    boolean z2 = ertVar.b;
                    Integer num = ertVar.e;
                    Integer num2 = ertVar.d;
                    ykt yktVar = new ykt(z, new xlt(num2 != null ? new bpy(num2.intValue()) : null, num, z2), emtVar.d, Intrinsics.d(f, 0.0f) ? null : f, emtVar.f, emtVar.h, emtVar.i, emtVar.l, gfj.k0(emtVar.g), new wkt(String.valueOf(vktVar.h), null, vktVar.i, vktVar.e, vktVar.g, vktVar.l), emtVar.t == 0, emtVar.x == 0, emtVar.u == 0, emtVar.y == 0, emtVar.w == 0, isg.c0(emtVar.o), emtVar.p, emtVar.q, emtVar.r, emtVar.s, emtVar.b, emtVar.a, true, null);
                    boolean zJ = wceVar3.j(br20Var) | wceVar3.j(emtVar);
                    Object objO1 = wceVar3.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new qks(br20Var, emtVar, uhlVar, (byte) 18);
                        wceVar3.R0(objO1);
                    }
                    Function1 function1 = (Function1) objO1;
                    if (emtVar.b) {
                        wceVar3.F0(-651625155);
                        wceVar3.w(false);
                        gh5Var = null;
                    } else {
                        wceVar3.F0(-651551065);
                        gh5 gh5VarK = szr.K(907172616, wceVar3, new ggm(br20Var, emtVar, uhlVar, (byte) 28));
                        wceVar3.w(false);
                        gh5Var = gh5VarK;
                    }
                    shj.q(yktVar, function1, 0, false, gh5Var, wceVar3, 0, 12);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                qri.H((apy) obj3, (gh5) obj4, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                hrw.b((im10) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                f6j.n((ez20) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                wgj.w((k0x) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                chj.u((y0x) obj4, (Function0) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                shj.z((e1x) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                szi.q((q7x) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                u2j.u((e5x) obj4, (bpy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                zfj.c((lex) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                qri.r((nnx) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                isi.f((nix) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                isi.J((nnx) obj4, (bpy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                Activity activity = (Activity) obj4;
                ftg ftgVar = (ftg) obj3;
                UpsellTrigger upsellTrigger = (UpsellTrigger) obj;
                yj yjVar = (yj) obj2;
                upsellTrigger.getClass();
                yjVar.getClass();
                if (activity != null) {
                    ((car) ((baw) ftgVar.e)).c(activity, upsellTrigger, yjVar);
                }
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                swi.l((omx) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                b3j.a((qux) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                ((b2y) obj4).e((j2y) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                mcj.n((j4y) obj4, (ywh) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((e0t) obj4).t((y5y) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                ((e0t) obj4).g((x5y) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                shj.v((vie) obj4, (String) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                thj.v((x8g) obj4, (cpy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                fhx fhxVar = (fhx) obj;
                fhxVar.getClass();
                ((Function1) obj4).invoke(Integer.valueOf(((znk) CollectionsKt.U(fhxVar.j(Unit.a, new gh5(true, -583696343, new r1x((tby) obj3, (byte) 16))))).S(((b96) obj2).a).c));
                return ook.w0(fhxVar, 0, 0, new byx((byte) 5));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                uhj.p((sby) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                syi.y((wm10) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                jhy jhyVar = (jhy) obj4;
                Function1 function2 = (Function1) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    n6f n6fVar = ((ihy) jhyVar).b;
                    zfx.b.getClass();
                    rzi.r(n6fVar, function2, ut3.H0(ut3.J0(l7l.b, 0.0f, y29.H, 0.0f, 0.0f, 13), y29.G, 0.0f, 2), wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                t2j.G((ihy) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ e4w(apy apyVar, gh5 gh5Var, int i) {
        this.b = (byte) 4;
        this.d = apyVar;
        this.c = gh5Var;
    }

    public /* synthetic */ e4w(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ e4w(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
