package defpackage;

import com.amplitude.core.platform.Plugin;
import com.userleap.SurveyState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ht3 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht3(Function1 function1, byte b) {
        super(1);
        this.h = b;
        this.i = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                dvh dvhVar = (dvh) obj;
                function1.invoke(dvhVar);
                dvhVar.a();
                return Unit.a;
            case 1:
                long j = ((uug) obj).a;
                int i = (int) (j >> 32);
                return new uug((((long) ((Number) function1.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue()) & 4294967295L) | (((long) i) << 32));
            case 2:
                long j2 = ((uug) obj).a;
                int i2 = (int) (j2 >> 32);
                return new uug((((long) ((Number) function1.invoke(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()) & 4294967295L) | (((long) i2) << 32));
            case 3:
                return (bl20) function1.invoke(obj);
            case 4:
                Plugin plugin = (Plugin) obj;
                plugin.getClass();
                function1.invoke(plugin);
                return Unit.a;
            case 5:
                mi30 mi30Var = (mi30) obj;
                mi30Var.getClass();
                function1.invoke(mi30Var);
                return Unit.a;
            default:
                SurveyState surveyState = (SurveyState) obj;
                surveyState.getClass();
                if (surveyState == SurveyState.READY) {
                    zk30.b.presentSurvey(null);
                }
                if (function1 != null) {
                    function1.invoke(surveyState);
                }
                return Unit.a;
        }
    }
}
