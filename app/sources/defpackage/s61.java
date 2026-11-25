package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s61 extends v4e implements Function1 {
    public final /* synthetic */ f3i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(f3i f3iVar) {
        super(1, hzg.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.b = f3iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr = ((hmk) obj).a;
        guh guhVar = (guh) ((nqw) this.b.s).getValue();
        if (guhVar != null) {
            if (!guhVar.h()) {
                guhVar = null;
            }
            if (guhVar != null) {
                guhVar.F(fArr);
            }
        }
        return Unit.a;
    }
}
