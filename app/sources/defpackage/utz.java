package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsInlineUpsell$Type;
import defpackage.d6e;
import defpackage.j740;
import defpackage.nfd;
import defpackage.szz;
import defpackage.umz;
import defpackage.v30;
import defpackage.v61;
import defpackage.vmz;
import defpackage.zoe;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class utz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ utz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        TrailDetailsFragment trailDetailsFragment = this.c;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wtz wtzVar = TrailDetailsFragment.A2;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t5a t5aVar = trailDetailsFragment.C;
                    if (t5aVar == null) {
                        Intrinsics.l("embeddedUpsellDependencies");
                        throw null;
                    }
                    TrailDetailsInlineUpsell$Type trailDetailsInlineUpsell$Type = new TrailDetailsInlineUpsell$Type(trailDetailsFragment.v0());
                    final long jV0 = trailDetailsFragment.v0();
                    EmbeddedUpsell.SelfManaged<tmz> selfManaged = new EmbeddedUpsell.SelfManaged<tmz>(jV0) { // from class: com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsBenefitsCardUpsell$Type
                        public final long a;

                        {
                            this.a = jV0;
                        }

                        @Override // com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell.SelfManaged
                        public final Object a(zoe zoeVar, Continuation continuation) {
                            vmz vmzVar = zoeVar.i;
                            return new nfd(vmzVar.c.b(0L), j740.v(vmzVar.a.a()), new umz(vmzVar, null));
                        }

                        public final boolean equals(Object obj3) {
                            if (this == obj3) {
                                return true;
                            }
                            return (obj3 instanceof TrailDetailsBenefitsCardUpsell$Type) && v30.b(this.a, ((TrailDetailsBenefitsCardUpsell$Type) obj3).a);
                        }

                        public final int hashCode() {
                            return Long.hashCode(this.a);
                        }

                        public final String toString() {
                            return d6e.B("Type(trailId=", v30.d(this.a), ")");
                        }
                    };
                    final long jV1 = trailDetailsFragment.v0();
                    c6a.a(t5aVar, iz4.j(trailDetailsInlineUpsell$Type, selfManaged, new EmbeddedUpsell.SelfManaged<rzz>(jV1) { // from class: com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsReviewsSearchUpsell$Type
                        public final long a;

                        {
                            this.a = jV1;
                        }

                        @Override // com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell.SelfManaged
                        public final Object a(zoe zoeVar, Continuation continuation) {
                            szz szzVar = zoeVar.j;
                            return j740.v(new nfd(szzVar.b.b(0L), j740.v(szzVar.a.a()), new v61(3, (Continuation) null, (byte) 24)));
                        }

                        public final boolean equals(Object obj3) {
                            if (this == obj3) {
                                return true;
                            }
                            return (obj3 instanceof TrailDetailsReviewsSearchUpsell$Type) && v30.b(this.a, ((TrailDetailsReviewsSearchUpsell$Type) obj3).a);
                        }

                        public final int hashCode() {
                            return Long.hashCode(this.a);
                        }

                        public final String toString() {
                            return d6e.B("Type(trailId=", v30.d(this.a), ")");
                        }
                    }), szr.K(-656520852, wceVar, new utz(trailDetailsFragment, b4)), wceVar, 384, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wtz wtzVar2 = TrailDetailsFragment.A2;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1462979077, wceVar2, new utz(trailDetailsFragment, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wtz wtzVar3 = TrailDetailsFragment.A2;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    trailDetailsFragment.v2 = ghj.P(new vwl[0], wceVar3);
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, szr.K(1505966128, wceVar3, new utz(trailDetailsFragment, b3)), wceVar3, 48, 1);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wtz wtzVar4 = TrailDetailsFragment.A2;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    TrailDetailsFragment trailDetailsFragment2 = this.c;
                    h000 h000Var = trailDetailsFragment2.y2;
                    if (h000Var == null) {
                        Intrinsics.l("screenViewModels");
                        throw null;
                    }
                    boolean zJ = wceVar4.j(trailDetailsFragment2);
                    Object objO0 = wceVar4.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new qtz(trailDetailsFragment2, (byte) 15);
                        wceVar4.R0(objO0);
                    }
                    z340 z340Var = new z340((Function0) objO0);
                    boolean zJ2 = wceVar4.j(trailDetailsFragment2);
                    Object objO1 = wceVar4.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        ylx ylxVar = new ylx(1, trailDetailsFragment2, TrailDetailsFragment.class, "onFeedEvent", "onFeedEvent(Lcom/qazaqtour/qazaqtour/ui/trail/compose/TrailDetailsFeedEvent;)V", 0, (byte) 19);
                        wceVar4.R0(ylxVar);
                        objO1 = ylxVar;
                    }
                    dfh dfhVar = (dfh) objO1;
                    baw bawVar = trailDetailsFragment2.B;
                    if (bawVar == null) {
                        Intrinsics.l("showUpsellUseCase");
                        throw null;
                    }
                    dol dolVar = trailDetailsFragment2.v2;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    Function1 function1 = (Function1) dfhVar;
                    boolean zJ3 = wceVar4.j(trailDetailsFragment2);
                    Object objO2 = wceVar4.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new qtz(trailDetailsFragment2, (byte) 16);
                        wceVar4.R0(objO2);
                    }
                    g000.b(h000Var, z340Var, dolVar, function1, (Function0) objO2, bawVar, null, wceVar4, h000.D);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wtz wtzVar5 = TrailDetailsFragment.A2;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    TrailDetailsFragment trailDetailsFragment3 = this.c;
                    uhl uhlVarT = hvo.t(trailDetailsFragment3.w0().t, jxm.c, null, null, null, wceVar5, 48, 14);
                    q5z q5zVar = (q5z) trailDetailsFragment3.J1.getValue();
                    boolean zJ4 = wceVar5.j(trailDetailsFragment3);
                    Object objO3 = wceVar5.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        ylx ylxVar2 = new ylx(1, trailDetailsFragment3, TrailDetailsFragment.class, "onTooltipAction", "onTooltipAction(Lcom/qazaqtour/shared/tooltips/ui/TooltipCtaAction;)V", 0, (byte) 18);
                        wceVar5.R0(ylxVar2);
                        objO3 = ylxVar2;
                    }
                    gh5 gh5VarK = szr.K(-469341283, wceVar5, new kjy(uhlVarT, trailDetailsFragment3, (byte) 7));
                    int i = q5z.q;
                    c4z.b(q5zVar, null, 0.0f, 0.0f, (Function1) ((dfh) objO3), gh5VarK, wceVar5, 196616, 14);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
        }
    }
}
