package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ejw extends v4e implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pr4 c;
    public final /* synthetic */ bls d;
    public final /* synthetic */ bls e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejw(pr4 pr4Var, bls blsVar, bls blsVar2, byte b) {
        super(1, hzg.class, "scaleToOffset", "RangeSlider$lambda$4$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = pr4Var;
                this.d = blsVar;
                this.e = blsVar2;
                super(1, hzg.class, "scaleToOffset", "RangeSlider$lambda$4$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
                break;
            case 2:
                this.c = pr4Var;
                this.d = blsVar;
                this.e = blsVar2;
                super(1, hzg.class, "scaleToOffset", "Slider$lambda$3$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
                break;
            default:
                this.c = pr4Var;
                this.d = blsVar;
                this.e = blsVar2;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        bls blsVar = this.e;
        bls blsVar2 = this.d;
        pr4 pr4Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(rjw.c(pr4Var, blsVar2, blsVar, ((Number) obj).floatValue()));
            case 1:
                return Float.valueOf(rjw.c(pr4Var, blsVar2, blsVar, ((Number) obj).floatValue()));
            default:
                return Float.valueOf(rjw.k(((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue(), ((Number) obj).floatValue(), blsVar2.b, blsVar.b));
        }
    }
}
