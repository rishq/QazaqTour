package defpackage;

import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sgk implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ String d;

    public /* synthetic */ sgk(byte b, String str, Function1 function1) {
        this.b = b;
        this.c = function1;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.c;
        String str = this.d;
        switch (b) {
            case 0:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                InteractionContext interactionContext = (InteractionContext) obj2;
                featuresetFeature.getClass();
                interactionContext.getClass();
                function1.invoke(nh60.n(featuresetFeature, interactionContext, str));
                break;
            case 1:
                FeaturesetFeature featuresetFeature2 = (FeaturesetFeature) obj;
                InteractionContext interactionContext2 = (InteractionContext) obj2;
                featuresetFeature2.getClass();
                interactionContext2.getClass();
                function1.invoke(nh60.n(featuresetFeature2, interactionContext2, str));
                break;
            case 2:
                ((Integer) obj2).getClass();
                shj.d(str, function1, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                egj.c(str, function1, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sgk(String str, Function1 function1, int i, byte b) {
        this.b = b;
        this.d = str;
        this.c = function1;
    }
}
