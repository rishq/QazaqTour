package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsBenefitsCardUpsell$Type;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wmz {
    public static final wmz a = new wmz();
    public static final bpy b = new bpy(R.string.tdp_lite_benefits_card_cta_trial);
    public static final bpy c = new bpy(R.string.tdp_lite_benefits_card_cta_standard);

    public static mix a(x8g x8gVar, int i) {
        return new mix(new jix(x8gVar), new bpy(i));
    }

    public final void b(final o7l o7lVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-39229227);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            fhv fhvVarC = c6a.c(tos.a.b(TrailDetailsBenefitsCardUpsell$Type.class), wceVar);
            if (fhvVarC == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(this, o7lVar, i, b2) { // from class: pmz
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ wmz c;
                        public final /* synthetic */ o7l d;

                        {
                            this.b = b2;
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = this.b;
                            o7l o7lVar2 = this.d;
                            wmz wmzVar = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    wmzVar.b(o7lVar2, rk5Var2, p45.i0(49));
                                    break;
                                default:
                                    wmzVar.b(o7lVar2, rk5Var2, p45.i0(49));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                tmz tmzVar = (tmz) ((y5a) fhvVarC.b.getValue());
                jhv jhvVar = fhvVarC.a;
                smz smzVar = tmzVar instanceof smz ? (smz) tmzVar : null;
                if (smzVar == null) {
                    wceVar.F0(-446615911);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-446615910);
                    nix nixVar = smzVar.a;
                    boolean zJ = wceVar.j(jhvVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new qmz(jhvVar, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    isi.I(nixVar, (Function0) objO0, o7lVar, wceVar, (i2 << 6) & 896);
                    wceVar.w(false);
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(this, o7lVar, i, b3) { // from class: pmz
                public final /* synthetic */ byte b;
                public final /* synthetic */ wmz c;
                public final /* synthetic */ o7l d;

                {
                    this.b = b3;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    o7l o7lVar2 = this.d;
                    wmz wmzVar = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            wmzVar.b(o7lVar2, rk5Var2, p45.i0(49));
                            break;
                        default:
                            wmzVar.b(o7lVar2, rk5Var2, p45.i0(49));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }
}
