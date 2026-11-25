package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.net.Uri;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewFragment;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r1x implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r1x(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        final byte b2 = 2;
        boolean z = false;
        final byte b3 = 1;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                qri.q((h1x) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                isi.H((l1x) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                tsi.w((i1x) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                bti.v((j1x) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 4:
                ae30 ae30Var = (ae30) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    swi.j(ae30Var.d, ae30Var.b.e, phw.e(l7lVar, 1.0f), 0.0f, wceVar, 384);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                zfj.d((lex) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                isi.h((nix) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                isi.e((mix) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 8:
                final nmx nmxVar = (nmx) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uhl uhlVarU = hvo.u(nmxVar.c.d, wceVar2, 0);
                    omx omxVar = (omx) uhlVarU.getValue();
                    boolean zJ = wceVar2.j(nmxVar);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new ylx(1, nmxVar, nmx.class, "onAction", "onAction(Lcom/alltrails/feature/subscription/mgmt/ui/SubscriptionManagementAction;)V", 0, (byte) 0);
                        wceVar2.R0(objO0);
                    }
                    swi.l(omxVar, (Function1) ((dfh) objO0), wceVar2, 0);
                    ae9 ae9Var = ((omx) uhlVarU.getValue()).c;
                    if (ae9Var == null) {
                        wceVar2.F0(702518976);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(702518977);
                        boolean zJ2 = wceVar2.j(nmxVar);
                        Object objO1 = wceVar2.o0();
                        if (zJ2 || objO1 == pk5Var) {
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            objO1 = new Function0() { // from class: xlx
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b5 = b4;
                                    nmx nmxVar2 = nmxVar;
                                    switch (b5) {
                                        case 0:
                                            nmxVar2.G6(xkx.a);
                                            break;
                                        case 1:
                                            nmxVar2.G6(ykx.a);
                                            break;
                                        default:
                                            nmxVar2.G6(dlx.a);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO1);
                        }
                        Function0 function0 = (Function0) objO1;
                        boolean zJ3 = wceVar2.j(nmxVar);
                        Object objO2 = wceVar2.o0();
                        if (zJ3 || objO2 == pk5Var) {
                            objO2 = new Function0() { // from class: xlx
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b5 = b3;
                                    nmx nmxVar2 = nmxVar;
                                    switch (b5) {
                                        case 0:
                                            nmxVar2.G6(xkx.a);
                                            break;
                                        case 1:
                                            nmxVar2.G6(ykx.a);
                                            break;
                                        default:
                                            nmxVar2.G6(dlx.a);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO2);
                        }
                        fti.A(ae9Var, function0, (Function0) objO2, wceVar2, 0);
                        wceVar2.w(false);
                    }
                    sct sctVar = ((omx) uhlVarU.getValue()).j;
                    boolean zJ4 = wceVar2.j(nmxVar);
                    Object objO3 = wceVar2.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new Function0() { // from class: xlx
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b2;
                                nmx nmxVar2 = nmxVar;
                                switch (b5) {
                                    case 0:
                                        nmxVar2.G6(xkx.a);
                                        break;
                                    case 1:
                                        nmxVar2.G6(ykx.a);
                                        break;
                                    default:
                                        nmxVar2.G6(dlx.a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO3);
                    }
                    u2j.m(sctVar, (Function0) objO3, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                q2j.y((pqx) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                l3j.g((qux) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                l2y l2yVar = (l2y) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    baj.G(l2yVar.d, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 12:
                w6y w6yVar = (w6y) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    oo3.h(cn3.o0(((v6y) w6yVar).f, wceVar4, 0), null, null, null, null, 0.0f, null, wceVar4, 56, 124);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                shj.C((pev) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                thj.w((pby) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                thj.x((mby) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                tby tbyVar = (tby) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Object objO4 = wceVar5.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new byx((byte) 6);
                        wceVar5.R0(objO4);
                    }
                    uhj.o(tbyVar, (Function1) objO4, null, wceVar5, 48);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                wce wceVar6 = (wce) ((rk5) obj);
                wceVar6.F0(950061013);
                String strValueOf = String.valueOf(((TextClassification) obj3).getLabel());
                wceVar6.w(false);
                return strValueOf;
            case 18:
                ((Integer) obj2).intValue();
                wce wceVar7 = (wce) ((rk5) obj);
                wceVar7.F0(-1376593684);
                String string = ((RemoteAction) obj3).getTitle().toString();
                wceVar7.w(false);
                return string;
            case 19:
                ((Integer) obj2).getClass();
                ((iny) obj3).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                iaj.f((b2p) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((b2z) obj3).e((rk5) obj, p45.i0(7));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                i3z.b((j89) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                r2j.o((h5z) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 24:
                TrailAddReviewFragment trailAddReviewFragment = (TrailAddReviewFragment) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var6;
                if (wceVar8.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ycd ycdVarQ = p9q.q(((aot) trailAddReviewFragment.k.getValue()).e);
                    l8i viewLifecycleOwner = trailAddReviewFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    l8i viewLifecycleOwner2 = trailAddReviewFragment.getViewLifecycleOwner();
                    viewLifecycleOwner2.getClass();
                    Float f = (Float) hvo.t(ycdVarQ, null, viewLifecycleOwner, null, vbh.B(viewLifecycleOwner2.getLifecycle()).c, wceVar8, 48, 4).getValue();
                    if (f == null) {
                        wceVar8.F0(1027353899);
                        wceVar8.w(false);
                    } else {
                        wceVar8.F0(1027353900);
                        b39.a(sao.z((Context) wceVar8.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(382563819, wceVar8, new pf9(f.floatValue(), (byte) 3)), wceVar8, 3072, 6);
                        wceVar8.w(false);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Uri uri = (Uri) obj;
                uri.getClass();
                ((String) obj2).getClass();
                ((d000) obj3).a(new ypz(uri));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                ((tzz) obj3).a(l7lVar, (rk5) obj, p45.i0(49));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((TrailGalleryFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                mcj.t((y5u) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                qri.w((ham) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ r1x(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
