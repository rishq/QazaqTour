package defpackage;

import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z9 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ z9(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 0;
        switch (this.b) {
            case 0:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Boolean.valueOf(ws10Var.t());
            case 1:
                MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
                mapCollectionResponse.getClass();
                mapCollectionResponse.getMaps().removeIf(new qe(new z9((byte) 3), b));
                return mapCollectionResponse;
            case 2:
                MapCollectionResponse mapCollectionResponse2 = (MapCollectionResponse) obj;
                mapCollectionResponse2.getClass();
                List<b40> maps = mapCollectionResponse2.getMaps();
                maps.getClass();
                List<b40> list = maps;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (b40 b40Var : list) {
                    b40Var.getClass();
                    arrayList.add(new pg6(b40Var));
                }
                return arrayList;
            case 3:
                b40 b40Var2 = (b40) obj;
                return Boolean.valueOf(b40Var2.getRemoteId() == 0 && !b40Var2.getMarkedForSync());
            case 4:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 5:
                FlyoverAnimationView flyoverAnimationView = (FlyoverAnimationView) obj;
                flyoverAnimationView.getClass();
                flyoverAnimationView.f();
                return Unit.a;
            case 6:
                Integer num2 = (Integer) obj;
                num2.intValue();
                return num2;
            case 7:
                ((jjz) obj).getClass();
                return Unit.a;
            case 8:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str.substring(1));
                return sb.toString();
            case 9:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 10:
                rn rnVar = (rn) obj;
                rnVar.getClass();
                return rnVar.getKey();
            case 11:
                ((ejz) obj).getClass();
                return Unit.a;
            case 12:
                ((f7w) obj).getClass();
                return new fp9(0.0f);
            case 13:
                ((f7w) obj).getClass();
                return new fp9(0.0f);
            case 14:
                ((f7w) obj).getClass();
                return new fp9(0.0f);
            case 15:
                qw8 qw8Var = (qw8) obj;
                qw8Var.getClass();
                return new nnl(qw8Var, c0f.a);
            case 16:
                ((miv) obj).getClass();
                return Unit.a;
            case 17:
                ((miv) obj).getClass();
                return Unit.a;
            case 18:
                ((miv) obj).getClass();
                return Unit.a;
            case 19:
                return Float.valueOf(((Float) obj).floatValue() * 0.15f);
            case 20:
                x1a x1aVar = (x1a) obj;
                x1aVar.getClass();
                return x1aVar.getSheetColor();
            case 21:
                return Unit.a;
            case 22:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 23:
                return Boolean.TRUE;
            case 24:
                return Boolean.TRUE;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Long) obj).getClass();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.f(false);
                return Unit.a;
            default:
                ((idq) obj).getClass();
                return Unit.a;
        }
    }
}
