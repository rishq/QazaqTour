package defpackage;

import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcelable;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.plugin.DistanceUnits;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xb2 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ TypedArray i;
    public final /* synthetic */ float j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb2(TypedArray typedArray, float f, byte b) {
        super(1);
        this.h = b;
        this.i = typedArray;
        this.j = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        float f = this.j;
        TypedArray typedArray = this.i;
        switch (b) {
            case 0:
                ic2 ic2Var = (ic2) obj;
                ic2Var.getClass();
                ic2Var.a = typedArray.getBoolean(1, true);
                ic2Var.b = typedArray.getColor(3, Color.parseColor("#FF1E8CAB"));
                ic2Var.c = typedArray.getInt(2, 8388691);
                ic2Var.d = typedArray.getDimension(5, 92.0f * f);
                float f2 = f * 4.0f;
                ic2Var.e = typedArray.getDimension(7, f2);
                ic2Var.f = typedArray.getDimension(6, f2);
                ic2Var.g = typedArray.getDimension(4, f2);
                ic2Var.h = typedArray.getBoolean(0, true);
                break;
            case 1:
                gd5 gd5Var = (gd5) obj;
                gd5Var.getClass();
                gd5Var.a = typedArray.getBoolean(20, true);
                gd5Var.b = typedArray.getInt(22, 8388661);
                float f3 = f * 4.0f;
                gd5Var.c = typedArray.getDimension(25, f3);
                gd5Var.d = typedArray.getDimension(27, f3);
                gd5Var.e = typedArray.getDimension(26, f3);
                gd5Var.f = typedArray.getDimension(24, f3);
                gd5Var.g = typedArray.getFloat(28, 1.0f);
                gd5Var.h = typedArray.getFloat(29, 0.0f);
                gd5Var.i = typedArray.getBoolean(30, true);
                gd5Var.j = typedArray.getBoolean(21, true);
                gd5Var.k = typedArray.getBoolean(19, true);
                gd5Var.l = ImageHolder.INSTANCE.from(typedArray.getResourceId(23, -1));
                break;
            default:
                euu euuVar = (euu) obj;
                euuVar.getClass();
                euuVar.a = typedArray.getBoolean(116, true);
                euuVar.b = typedArray.getInt(117, 8388659);
                float f4 = 4.0f * f;
                euuVar.c = typedArray.getDimension(121, f4);
                euuVar.d = typedArray.getDimension(123, f4);
                euuVar.e = typedArray.getDimension(122, f4);
                euuVar.f = typedArray.getDimension(SyslogConstants.LOG_CLOCK, f4);
                euuVar.g = typedArray.getColor(131, -16777216);
                euuVar.h = typedArray.getColor(124, -16777216);
                euuVar.i = typedArray.getColor(ModuleDescriptor.MODULE_VERSION, -1);
                float f5 = 2.0f * f;
                euuVar.j = typedArray.getDimension(114, f5);
                euuVar.k = typedArray.getDimension(118, f5);
                float f6 = f * 8.0f;
                euuVar.l = typedArray.getDimension(129, f6);
                euuVar.m = typedArray.getDimension(130, f5);
                euuVar.n = typedArray.getDimension(132, f6);
                euuVar.o = typedArray.getBoolean(119, cn3.e0());
                Parcelable.Creator<DistanceUnits> creator = DistanceUnits.CREATOR;
                DistanceUnits distanceUnits = (DistanceUnits) gn1.a0().get(typedArray.getInt(115, (cn3.e0() ? DistanceUnits.d : DistanceUnits.e).getC()));
                distanceUnits.getClass();
                euuVar.t = distanceUnits;
                euuVar.p = typedArray.getInt(126, 15);
                euuVar.q = typedArray.getBoolean(128, true);
                euuVar.r = typedArray.getFloat(125, 0.5f);
                euuVar.s = typedArray.getBoolean(133, false);
                break;
        }
        return Unit.a;
    }
}
