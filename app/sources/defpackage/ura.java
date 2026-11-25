package defpackage;

import android.view.View;
import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ura implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ura(int i, String str, vra vraVar) {
        this.b = (byte) 0;
        this.c = i;
        this.d = str;
        this.e = vraVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        tff tffVar;
        byte b = this.b;
        int i = 0;
        z = false;
        boolean z = false;
        Object obj = this.e;
        int i2 = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                String str = (String) obj2;
                vra vraVar = (vra) obj;
                emv[] emvVarArr = new emv[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    emvVarArr[i3] = ut3.W(str + CoreConstants.DOT + vraVar.e[i3], aex.x, new emv[0]);
                }
                return emvVarArr;
            case 1:
                ((Function0) obj2).invoke();
                ((Function1) obj).invoke(new x9c(i2));
                return Unit.a;
            case 2:
                Function1 function1 = (Function1) obj;
                ((Function1) obj2).invoke(Integer.valueOf(i2));
                tff.Companion.getClass();
                tff[] tffVarArrValues = tff.values();
                int length = tffVarArrValues.length;
                while (true) {
                    if (i < length) {
                        tffVar = tffVarArrValues[i];
                        if (tffVar.getTextResId() != i2) {
                            i++;
                        }
                    } else {
                        tffVar = null;
                    }
                }
                if (tffVar == null) {
                    tffVar = tff.MOST_POPULAR;
                }
                function1.invoke(tffVar);
                return Unit.a;
            case 3:
                ((Function2) obj2).invoke((j7v) obj, Integer.valueOf(i2));
                return Unit.a;
            case 4:
                b1u b1uVar = (b1u) obj;
                int i4 = ((br7) obj2).b;
                if (i4 == i2 || ((b1uVar instanceof z0u) && i4 == 0)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                ((View) obj2).performHapticFeedback(0);
                ((fr9) obj).b.h(i2);
                return Unit.a;
            case 6:
                ygz.v((ygz) obj2, (y60) obj, Integer.valueOf(i2), 4);
                return Unit.a;
            default:
                ((boz) obj2).a(i2, ((p900) obj).e);
                return Unit.a;
        }
    }

    public /* synthetic */ ura(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
    }

    public /* synthetic */ ura(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }
}
