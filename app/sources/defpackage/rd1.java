package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rd1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;

    public /* synthetic */ rd1(w5x w5xVar, byte b) {
        this.b = b;
        this.c = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                return Integer.valueOf(((List) w5xVar.getValue()).size());
            case 1:
                return ((Number) w5xVar.getValue()).floatValue() < 0.95f ? y7g.b : x7g.b;
            case 2:
                int i = CustomRouteEditorActivity.z;
                return (puq) w5xVar.getValue();
            case 3:
                int i2 = CustomRouteEditorActivity.z;
                return (puq) w5xVar.getValue();
            case 4:
                int i3 = CustomRouteEditorActivity.z;
                return (zel) w5xVar.getValue();
            case 5:
                return Boolean.valueOf(((nk7) w5xVar.getValue()).e.a == 1);
            case 6:
                mug mugVar = (mug) w5xVar.getValue();
                long j = mugVar.a;
                return mugVar;
            case 7:
                return Float.valueOf(((ll7) w5xVar.getValue()).b);
            case 8:
                return Float.valueOf(1.0f - ((ll7) w5xVar.getValue()).b);
            case 9:
                return Boolean.valueOf(((ll7) w5xVar.getValue()).h);
            case 10:
                return Boolean.valueOf(((ll7) w5xVar.getValue()).g);
            case 11:
                return ((mek) w5xVar.getValue()).b;
            case 12:
                return Boolean.valueOf(((ll7) w5xVar.getValue()).i);
            case 13:
                return Float.valueOf(((ll7) w5xVar.getValue()).b);
            case 14:
                return Boolean.valueOf(((ll7) w5xVar.getValue()).k);
            case 15:
                return ((nk7) w5xVar.getValue()).a;
            case 16:
                return Boolean.valueOf(((nk7) w5xVar.getValue()).b);
            case 17:
                return Integer.valueOf(((ll7) w5xVar.getValue()).d);
            case 18:
                mug mugVar2 = (mug) w5xVar.getValue();
                long j2 = mugVar2.a;
                return mugVar2;
            case 19:
                i5z i5zVar = (i5z) w5xVar.getValue();
                return Boolean.valueOf(Intrinsics.f(i5zVar != null ? i5zVar.a : null, Tooltip.Explore.HeatMap.INSTANCE));
            case 20:
                return Float.valueOf(((Number) w5xVar.getValue()).floatValue());
            case 21:
                return (puq) w5xVar.getValue();
            case 22:
                List list = (List) w5xVar.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.f(((nml) obj).c.b, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 23:
                return Boolean.valueOf(((bum) w5xVar.getValue()).b != null);
            case 24:
                fp9 fp9Var = (fp9) w5xVar.getValue();
                float f = fp9Var.b;
                return fp9Var;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((p7k) w5xVar.getValue()).d;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (kkf) w5xVar.getValue();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                z1o z1oVar = (z1o) w5xVar.getValue();
                long j3 = z1oVar.a;
                return z1oVar;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                xe1 xe1Var = ogv.a;
                z1o z1oVar2 = (z1o) w5xVar.getValue();
                long j4 = z1oVar2.a;
                return z1oVar2;
            default:
                return Integer.valueOf(((Number) w5xVar.getValue()).intValue());
        }
    }
}
