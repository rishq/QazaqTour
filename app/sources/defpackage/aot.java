package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aot extends bl20 {
    public final hz0 c;
    public final Long d;
    public final mgl e;
    public final mtk f;
    public final mtk g;
    public boolean h;

    public aot(hz0 hz0Var, Long l) {
        hz0Var.getClass();
        this.c = hz0Var;
        this.d = l;
        mgl mglVar = new mgl(Float.valueOf(0.0f));
        this.e = mglVar;
        final byte b = 0;
        this.f = l3j.J(mglVar, new Function1(this) { // from class: znt
            public final /* synthetic */ aot c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b2 = b;
                aot aotVar = this.c;
                switch (b2) {
                    case 0:
                        return Integer.valueOf(aotVar.B6().getRatingMeaningStringRes());
                    default:
                        return Boolean.valueOf(aotVar.B6() != kpt.NOT_SET);
                }
            }
        });
        final byte b2 = 1;
        this.g = l3j.J(mglVar, new Function1(this) { // from class: znt
            public final /* synthetic */ aot c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                aot aotVar = this.c;
                switch (b3) {
                    case 0:
                        return Integer.valueOf(aotVar.B6().getRatingMeaningStringRes());
                    default:
                        return Boolean.valueOf(aotVar.B6() != kpt.NOT_SET);
                }
            }
        });
        this.h = true;
        ln1.f0(a930.G(this), null, null, new egt(this, null, (byte) 3), 3);
    }

    public final kpt B6() {
        jpt jptVar = kpt.Companion;
        Float f = (Float) this.e.d();
        jptVar.getClass();
        kpt kptVar = kpt.ONE_STAR;
        if (Intrinsics.d(f, kptVar.getFloatValue())) {
            return kptVar;
        }
        kpt kptVar2 = kpt.TWO_STARS;
        if (Intrinsics.d(f, kptVar2.getFloatValue())) {
            return kptVar2;
        }
        kpt kptVar3 = kpt.THREE_STARS;
        if (Intrinsics.d(f, kptVar3.getFloatValue())) {
            return kptVar3;
        }
        kpt kptVar4 = kpt.FOUR_STARS;
        if (Intrinsics.d(f, kptVar4.getFloatValue())) {
            return kptVar4;
        }
        kpt kptVar5 = kpt.FIVE_STARS;
        return Intrinsics.d(f, kptVar5.getFloatValue()) ? kptVar5 : kpt.NOT_SET;
    }
}
