package defpackage;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q05 extends unh implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ double i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q05(double d, int i) {
        super(1);
        this.h = i;
        this.i = d;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y4c y4cVar = (y4c) obj;
        y4cVar.getClass();
        int i = this.h;
        y4cVar.g((i >> 16) & 255);
        y4cVar.g((i >> 8) & 255);
        y4cVar.g(i & 255);
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        numberInstance.getClass();
        DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
        decimalFormat.applyPattern("#.########");
        String str = decimalFormat.format(this.i);
        str.getClass();
        y4cVar.f(Double.parseDouble(str));
        return Unit.a;
    }
}
